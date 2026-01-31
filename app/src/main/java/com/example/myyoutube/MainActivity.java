package com.example.myyoutube;

import android.Manifest;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private static final String INITIAL_URL = "https://www.youtube.com";
    private String initialHost;

    private static final String MIME_TYPE_TEXT_PLAIN = "text/plain";
    private static final String ENCODING_UTF_8 = "utf-8";

    private static final int PERMISSION_REQUEST_WEBVIEW = 101;

    private WebView webView;
    private FrameLayout fullscreenContainer;
    private ProgressBar loadingProgressBar;

    private WebChromeClient.CustomViewCallback customViewCallback;
    private View customView;
    private int originalScreenOrientation;
    private WindowInsetsControllerCompat windowInsetsController;

    private PermissionRequest currentPermissionRequest;
    private AdBlocker adBlocker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        supportRequestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.activity_main);

        Uri parsedInitialUri = Uri.parse(INITIAL_URL);
        if (parsedInitialUri != null && parsedInitialUri.getHost() != null) {
            this.initialHost = parsedInitialUri.getHost();
        }

        webView = findViewById(R.id.web_view);
        fullscreenContainer = findViewById(R.id.fullscreen_container);
        loadingProgressBar = findViewById(R.id.loading_progress_bar);

        adBlocker = new AdBlocker(this);

        if (webView == null || fullscreenContainer == null || loadingProgressBar == null) {
            Log.e(TAG, "Critical View Missing. Check activity_main.xml.");
            finish();
            return;
        }

        Window currentWindow = getWindow();
        windowInsetsController = WindowCompat.getInsetsController(currentWindow, currentWindow.getDecorView());
        WindowCompat.setDecorFitsSystemWindows(currentWindow, false);

        setupWebViewSettings();
        setupWebViewClients();

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (customView != null) {
                    performHideCustomView();
                } else if (webView.canGoBack()) {
                    webView.goBack();
                } else {
                    setEnabled(false);
                    MainActivity.super.getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });

        webView.loadUrl(INITIAL_URL);
    }

    private void performHideCustomView() {
    }

    private void setupWebViewSettings() {
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);

        // Hardest Way: Use a "Clean" User Agent
        // This pretends you are a specific version of Chrome that gets fewer ad injections
        String newUA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
        webSettings.setUserAgentString(newUA);

        // Enable these for the JS injection to work
        webSettings.setDatabaseEnabled(true);
    }

    private void setupWebViewClients() {
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                // Inject the ad-killing script
                view.loadUrl(AdBlocker.getInjectionScript());
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                String url = request.getUrl().toString();
                // Block the network request if it's an ad domain
                if (adBlocker.isAd(url)) {
                    return new WebResourceResponse("text/plain", "utf-8",
                            new java.io.ByteArrayInputStream("".getBytes()));
                }
                return super.shouldInterceptRequest(view, request);
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri requestUri = request.getUrl();
                String url = requestUri.toString();
                String host = requestUri.getHost();

                // FIX: Force YouTube and Google Login to stay INSIDE the app
                if (host != null && (host.contains("youtube.com") ||
                        host.contains("youtu.be") ||
                        host.contains("google.com"))) {
                    return false; // Load inside WebView
                }

                // Handle special phone/mail/intent links
                if (url.startsWith("tel:") || url.startsWith("mailto:") || url.startsWith("intent:")) {
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW, requestUri);
                        startActivity(intent);
                        return true;
                    } catch (Exception e) {
                        return true;
                    }
                }

                // External links open in browser
                try {
                    Intent intent = new Intent(Intent.ACTION_VIEW, requestUri);
                    startActivity(intent);
                    return true;
                } catch (ActivityNotFoundException e) {
                    return false;
                }
            }
        }); // <--- THIS WAS MISSING: Closes the WebViewClient

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                // Inject script multiple times while loading to catch ads early
                if (newProgress > 40) {
                    view.loadUrl(AdBlocker.getInjectionScript());
                }
            }

            @Override
            public void onShowCustomView(View view, CustomViewCallback callback) {
                if (customView != null) {
                    callback.onCustomViewHidden();
                    return;
                }
                customView = view;
                customViewCallback = callback;
                originalScreenOrientation = getRequestedOrientation();
                fullscreenContainer.addView(customView, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
                fullscreenContainer.setVisibility(View.VISIBLE);
                webView.setVisibility(View.GONE);
                if (windowInsetsController != null) windowInsetsController.hide(WindowInsetsCompat.Type.systemBars());
                setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
            }

            @Override
            public void onHideCustomView() {
                performHideCustomView();
            }

            @Override
            public void onPermissionRequest(PermissionRequest request) {
                currentPermissionRequest = request;
                ActivityCompat.requestPermissions(MainActivity.this, new String[]{Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO}, PERMISSION_REQUEST_WEBVIEW);
            }
        });
    }
}