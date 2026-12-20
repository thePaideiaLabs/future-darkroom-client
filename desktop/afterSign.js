/**
 * macOS ad-hoc 深度签名（2026-11-17）
 *
 * 为什么需要：
 *   electron-builder 用 identity:"-" 只给主二进制做 ad-hoc 签名，
 *   嵌套的 Helper.app / Electron Framework 没一起签，结果：
 *     code has no resources but signature indicates they must be present
 *   Gatekeeper 直接判定「包含恶意软件」拒绝打开。
 *
 *   这里在打包后对 .app 做一次 --deep --force 重签，
 *   保证所有嵌套二进制都有有效签名，本机可以双击打开。
 *
 * 注意：ad-hoc 签名不等于 Apple 公证。发给别人的机器，
 * 对方第一次打开仍需右键 → 打开（或系统设置里允许）。
 * 要做到「任何人双击就开」，需要 $99/年 的 Developer ID + 公证。
 */
const { execFileSync } = require('child_process');

exports.default = async function afterSign(context) {
  if (context.electronPlatformName !== 'darwin') return;

  const appPath = `${context.appOutDir}/${context.packager.appInfo.productFilename}.app`;
  console.log(`==> ad-hoc 深度签名: ${appPath}`);

  try {
    execFileSync('codesign', ['--force', '--deep', '--sign', '-', appPath], {
      stdio: 'inherit',
    });
    execFileSync('codesign', ['--verify', '--deep', appPath], { stdio: 'inherit' });
    console.log('==> 签名完成');
  } catch (e) {
    console.error('==> 签名失败:', e.message);
    throw e;
  }
};
