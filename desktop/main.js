// 未来暗房 桌面客户端 —— Electron 主进程
// 本质是一个只显示 futuredarkroom.com 的原生窗口；需要联网。
// 关键点：登录/支付类 window.open 弹窗要保留在 App 内完成（否则第三方登录回调不了），
//        普通外链则交给系统默认浏览器打开。
//
// 2026-11-17：站点从 xuechao.asia（广州）切到 futuredarkroom.com（香港）。
// 两个站是同一套代码、各自独立的数据库。桌面端只连其中一个，
// 所以这里必须和 appId / productName 一起保持一致，避免「装的是香港版、
// 打开却是广州站」这种对不上的情况。

const { app, BrowserWindow, shell, Menu } = require('electron');

const SITE_URL = 'https://futuredarkroom.com';
const SITE_HOST = 'futuredarkroom.com';

// 允许在 App 内以子窗口打开的登录/支付第三方域名（这些需要回调，不能丢到外部浏览器）
const IN_APP_POPUP_HOSTS = [
  'futuredarkroom.com',
  'xuechao.asia',            // 广州站：备用（部分支付回调可能落在这边）
  'accounts.google.com',
  'oauth2.googleapis.com',
  'openauth.alipay.com',
  'excashier.alipay.com',
  'mapi.alipay.com',
  'checkout.stripe.com',
  'js.stripe.com',
  'challenges.cloudflare.com',
];

function hostOf(targetUrl) {
  try {
    return new URL(targetUrl).hostname;
  } catch (e) {
    return '';
  }
}

function shouldOpenInApp(targetUrl) {
  const host = hostOf(targetUrl);
  return IN_APP_POPUP_HOSTS.some((h) => host === h || host.endsWith('.' + h));
}

let mainWindow = null;

// ---------------------------------------------------------------
// User-Agent 伪装（2026-11-17）
//
// 为什么必须改：
//   Electron 默认 UA 里带 `Electron/31.7.7` 和 `未来暗房/1.0.0` 字样。
//   Cloudflare Turnstile 会据此判定「非常规浏览器 / 自动化环境」，
//   直接返回「验证未通过」。站主实测：网页端完全正常，App 里必失败。
//
// 做法：声明成当前系统对应的普通 Chrome UA，去掉 Electron 标记。
//   同时 app.userAgentFallback 也要设 —— 否则子窗口（登录/支付弹窗）
//   仍会用回默认值。
// ---------------------------------------------------------------
function chromeUserAgent() {
  const platform = process.platform;
  if (platform === 'darwin') {
    return 'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) '
      + 'AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36';
  }
  if (platform === 'win32') {
    return 'Mozilla/5.0 (Windows NT 10.0; Win64; x64) '
      + 'AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36';
  }
  return 'Mozilla/5.0 (X11; Linux x86_64) '
    + 'AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Safari/537.36';
}

const CHROME_UA = chromeUserAgent();
app.userAgentFallback = CHROME_UA;

// ---------------------------------------------------------------
// Chromium 启动开关：让 Turnstile 的跨站 iframe 能正常工作
// （2026-11-17，必须在 app ready 之前调用）
//
// Turnstile 的挑战页在 challenges.cloudflare.com，是嵌在我们页面里的
// 跨站 iframe，需要读写自己的 Cookie/Storage。Electron 默认的隐私策略
// 比普通 Chrome 更严格，会把它拦掉 → 点验证立刻「验证未通过」。
//
// 下面两个开关只影响「第三方 Cookie 是否可读写」，不降低同源策略、
// 不开放 node 能力，安全性影响很小。
// ---------------------------------------------------------------
app.commandLine.appendSwitch('disable-features', 'ThirdPartyStoragePartitioning,IsolateOrigins');
app.commandLine.appendSwitch('enable-features', 'AllowThirdPartyCookies');

function createMainWindow() {
  mainWindow = new BrowserWindow({
    width: 1440,
    height: 900,
    minWidth: 1024,
    minHeight: 680,
    title: '未来暗房',
    backgroundColor: '#0f1115',
    webPreferences: {
      contextIsolation: true,
      nodeIntegration: false,
      // 允许弹窗（登录/支付需要 window.open）
      nativeWindowOpen: true,
      // 与网页一致的 UA，Turnstile 才不会判定为自动化环境
      userAgent: CHROME_UA,
      // Turnstile 是嵌在 iframe 里的跨站组件，依赖第三方 Cookie 与存储。
      // Electron 默认会拦第三方 Cookie，导致挑战永远无法完成。
      webSecurity: true,
      allowRunningInsecureContent: false,
    },
  });

  mainWindow.loadURL(SITE_URL);

  // window.open / target=_blank 的处理
  mainWindow.webContents.setWindowOpenHandler(({ url }) => {
    if (shouldOpenInApp(url)) {
      // 登录/支付弹窗：在 App 内新开子窗口，完成后可回调主窗口
      return {
        action: 'allow',
        overrideBrowserWindowOptions: {
          width: 520,
          height: 680,
          modal: false,
          parent: mainWindow,
          title: '未来暗房',
          backgroundColor: '#ffffff',
          webPreferences: {
            contextIsolation: true,
            nodeIntegration: false,
          },
        },
      };
    }
    // 其他外链交给系统默认浏览器
    shell.openExternal(url);
    return { action: 'deny' };
  });

  // 主窗口内的普通导航：非本站链接改用系统浏览器打开，避免走丢
  mainWindow.webContents.on('will-navigate', (event, url) => {
    const host = hostOf(url);
    const inScope = host === SITE_HOST || host.endsWith('.' + SITE_HOST) || shouldOpenInApp(url);
    if (!inScope) {
      event.preventDefault();
      shell.openExternal(url);
    }
  });

  mainWindow.on('closed', () => {
    mainWindow = null;
  });
}

function buildMenu() {
  const isMac = process.platform === 'darwin';
  const template = [
    ...(isMac
      ? [
          {
            label: '未来暗房',
            submenu: [
              { role: 'about', label: '关于 未来暗房' },
              { type: 'separator' },
              { role: 'hide', label: '隐藏' },
              { role: 'hideOthers', label: '隐藏其他' },
              { role: 'unhide', label: '全部显示' },
              { type: 'separator' },
              { role: 'quit', label: '退出' },
            ],
          },
        ]
      : []),
    {
      label: '编辑',
      submenu: [
        { role: 'undo', label: '撤销' },
        { role: 'redo', label: '重做' },
        { type: 'separator' },
        { role: 'cut', label: '剪切' },
        { role: 'copy', label: '复制' },
        { role: 'paste', label: '粘贴' },
        { role: 'selectAll', label: '全选' },
      ],
    },
    {
      label: '视图',
      submenu: [
        { role: 'reload', label: '刷新' },
        { role: 'forceReload', label: '强制刷新' },
        { type: 'separator' },
        { role: 'resetZoom', label: '实际大小' },
        { role: 'zoomIn', label: '放大' },
        { role: 'zoomOut', label: '缩小' },
        { type: 'separator' },
        { role: 'togglefullscreen', label: '全屏' },
      ],
    },
    {
      label: '窗口',
      submenu: [
        { role: 'minimize', label: '最小化' },
        { role: 'zoom', label: '缩放' },
        { role: 'close', label: '关闭窗口' },
      ],
    },
  ];
  Menu.setApplicationMenu(Menu.buildFromTemplate(template));
}

app.whenReady().then(() => {
  // -------------------------------------------------------------
  // Turnstile 兼容处理（2026-11-17）
  //
  // 问题现象：网页端验证正常，打包成 App 后点「请验证您是真人」
  // 立刻返回「验证未通过，请重试」。
  //
  // 两个原因，都已处理：
  //   1. UA 里带 Electron 标记 → 已在上方用 CHROME_UA 覆盖
  //      （app.userAgentFallback + webPreferences.userAgent 双保险）
  //   2. Turnstile 挑战界面是 challenges.cloudflare.com 的跨站 iframe，
  //      需要读写自己的 Cookie。Electron 默认更严格，会拦掉。
  //
  // 第 2 点的处理：Chromium 的第三方 Cookie 限制没有直接的 Electron API
  // 开关，但可以通过命令行开关放开（见下方 appendSwitch）。这里只放开
  // 必要的部分，不是无差别全开。
  // -------------------------------------------------------------
  buildMenu();
  createMainWindow();

  app.on('activate', () => {
    if (BrowserWindow.getAllWindows().length === 0) createMainWindow();
  });
});

app.on('window-all-closed', () => {
  if (process.platform !== 'darwin') app.quit();
});
