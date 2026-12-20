package com.futuredarkroom.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private View noNetworkView;
    private NoNetworkAnimationView animationView;
    private FrameLayout container;
    private ConnectivityManager.NetworkCallback networkCallback;
    private boolean hasNetwork = true;
    private boolean pageLoaded = false;

    private static final String URL = "https://futuredarkroom.com/";

    // ---------------------------------------------------------------
    // 标准 Chrome UA（2026-11-17）
    //
    // 为什么必须设置：Android WebView 默认 UA 里带 `Version/4.0`，
    // 这是 WebView 的标志。Cloudflare Turnstile 会把它判定为
    // 「非浏览器环境」，直接返回「验证未通过」——
    // 与桌面端 Electron 的 `Electron/xx` 是同一类问题。
    //
    // 这里还原成普通 Chrome 的 UA，去掉 Version/4.0 标记。
    // 版本号取一个当前主流值即可，不需要和 WebView 内核完全一致。
    // ---------------------------------------------------------------
    private static final String CHROME_UA =
            "Mozilla/5.0 (Linux; Android 14; K) AppleWebKit/537.36 "
            + "(KHTML, like Gecko) Chrome/126.0.0.0 Mobile Safari/537.36";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 全屏
        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN
        );

        container = new FrameLayout(this);
        setContentView(container);

        // 创建WebView
        setupWebView();

        // 创建无网络页面
        setupNoNetworkView();

        // 注册网络监听
        registerNetworkCallback();

        // 检查网络状态
        checkNetworkAndLoad();
    }

    private void setupWebView() {
        webView = new WebView(this);
        webView.setLayoutParams(new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setAllowFileAccess(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);

        // Turnstile 需要：伪装成普通 Chrome（见 CHROME_UA 注释）
        settings.setUserAgentString(CHROME_UA);

        // Turnstile 的挑战界面是第三方 iframe，要读写自己的 Cookie。
        // WebView 默认接受第三方 Cookie，这里显式确保不关掉
        // （旧版本 Android 默认允许，新版本也保留该 API）。
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        cookieManager.setAcceptThirdPartyCookies(webView, true);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String url = request.getUrl().toString();
                if (url.startsWith("http://") || url.startsWith("https://")) {
                    view.loadUrl(url);
                    return false;
                }
                return true;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                pageLoaded = true;
            }
        });

        webView.setWebChromeClient(new WebChromeClient());

        container.addView(webView);
    }

    private void setupNoNetworkView() {
        noNetworkView = getLayoutInflater().inflate(R.layout.no_network_layout, container, false);
        animationView = noNetworkView.findViewById(R.id.animationView);
        noNetworkView.setVisibility(View.GONE);
        container.addView(noNetworkView);
    }

    private void registerNetworkCallback() {
        networkCallback = new ConnectivityManager.NetworkCallback() {
            @Override
            public void onAvailable(Network network) {
                runOnUiThread(() -> checkNetworkAndLoad());
            }

            @Override
            public void onLost(Network network) {
                runOnUiThread(() -> checkNetworkAndLoad());
            }
        };
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm != null) {
            NetworkRequest request = new NetworkRequest.Builder().build();
            cm.registerNetworkCallback(request, networkCallback);
        }
    }

    private void checkNetworkAndLoad() {
        boolean connected = isNetworkAvailable();
        if (connected) {
            showWebView();
            if (!pageLoaded) {
                webView.loadUrl(URL);
            }
        } else {
            showNoNetwork();
        }
    }

    private boolean isNetworkAvailable() {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm != null) {
            NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
            return activeNetwork != null && activeNetwork.isConnected();
        }
        return false;
    }

    private void showWebView() {
        if (!hasNetwork) {
            noNetworkView.animate()
                    .alpha(0f)
                    .setDuration(300)
                    .setListener(new AnimatorListenerAdapter() {
                        @Override
                        public void onAnimationEnd(Animator animation) {
                            noNetworkView.setVisibility(View.GONE);
                            animationView.stopAnimation();
                        }
                    });
        }
        hasNetwork = true;
        webView.setVisibility(View.VISIBLE);
    }

    private void showNoNetwork() {
        hasNetwork = false;
        noNetworkView.setAlpha(1f);
        noNetworkView.setVisibility(View.VISIBLE);
        animationView.startAnimation();
        webView.setVisibility(View.VISIBLE);
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            showExitDialog();
        }
    }

    private void showExitDialog() {
        new MaterialAlertDialogBuilder(this, R.style.ExitDialogTheme)
                .setTitle("退出确认")
                .setMessage("确定退出未来暗房网校吗？")
                .setPositiveButton("确定退出", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finishAffinity();
                    }
                })
                .setNegativeButton("继续使用", null)
                .setCancelable(true)
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (networkCallback != null) {
            ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm != null) {
                cm.unregisterNetworkCallback(networkCallback);
            }
        }
        if (webView != null) {
            webView.destroy();
        }
    }
}
