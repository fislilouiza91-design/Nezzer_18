package com.uc.webview.internal.android;

import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import com.uc.webview.export.WebChromeClient;
import com.uc.webview.export.WebView;
import com.uc.webview.export.WebView.WebViewTransport;
import com.uc.webview.internal.interfaces.IOpenFileChooser;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class o extends q implements IOpenFileChooser {
    public WeakHashMap c;

    public o(WebView webView, WebChromeClient webChromeClient) {
        this.a = webView;
        this.b = webChromeClient;
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return this.b.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        return this.b.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public final void getVisitedHistory(ValueCallback valueCallback) {
        this.b.getVisitedHistory(valueCallback);
    }

    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(android.webkit.WebView webView) {
        this.b.onCloseWindow(this.a);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return this.b.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(android.webkit.WebView webView, boolean z, boolean z2, Message message) {
        android.webkit.WebView.WebViewTransport webViewTransport = (android.webkit.WebView.WebViewTransport) message.obj;
        WebView webView2 = this.a;
        Objects.requireNonNull(webView2);
        WebView.WebViewTransport webViewTransport2 = webView2.new WebViewTransport();
        Message messageObtain = Message.obtain(new i(Looper.getMainLooper()));
        messageObtain.obj = webViewTransport2;
        com.uc.webview.internal.h.a = true;
        boolean zOnCreateWindow = this.b.onCreateWindow(this.a, z, z2, messageObtain);
        com.uc.webview.internal.h.a = false;
        if (webViewTransport2.getWebView() == null) {
            webViewTransport.setWebView(null);
        } else {
            webViewTransport.setWebView((android.webkit.WebView) webViewTransport2.getWebView().getCoreView());
        }
        if (webViewTransport.getWebView() != null) {
            message.sendToTarget();
        }
        return zOnCreateWindow;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        this.b.onGeolocationPermissionsHidePrompt();
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        this.b.onGeolocationPermissionsShowPrompt(str, new m(callback));
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        this.b.onHideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
        return this.b.onJsAlert(this.a, str, str2, new e(jsResult));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
        return this.b.onJsBeforeUnload(this.a, str, str2, new e(jsResult));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
        return this.b.onJsConfirm(this.a, str, str2, new e(jsResult));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(android.webkit.WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return this.b.onJsPrompt(this.a, str, str2, str3, new d(jsPromptResult));
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        if (this.b == null) {
            permissionRequest.deny();
            return;
        }
        if (this.c == null) {
            this.c = new WeakHashMap();
        }
        n nVar = new n(permissionRequest);
        this.c.put(permissionRequest, new WeakReference(nVar));
        this.b.onPermissionRequest(nVar);
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        WeakHashMap weakHashMap;
        WeakReference weakReference;
        n nVar;
        if (this.b == null || (weakHashMap = this.c) == null || (weakReference = (WeakReference) weakHashMap.get(permissionRequest)) == null || (nVar = (n) weakReference.get()) == null) {
            return;
        }
        this.b.onPermissionRequestCanceled(nVar);
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(android.webkit.WebView webView, int i) {
        this.b.onProgressChanged(this.a, i);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(android.webkit.WebView webView, Bitmap bitmap) {
        this.b.onReceivedIcon(this.a, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(android.webkit.WebView webView, String str) {
        this.b.onReceivedTitle(this.a, str);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTouchIconUrl(android.webkit.WebView webView, String str, boolean z) {
        this.b.onReceivedTouchIconUrl(this.a, str, z);
    }

    @Override // android.webkit.WebChromeClient
    public final void onRequestFocus(android.webkit.WebView webView) {
        this.b.onRequestFocus(this.a);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, android.webkit.WebChromeClient.CustomViewCallback customViewCallback) {
        this.b.onShowCustomView(view, new l(customViewCallback));
    }

    @Override // com.uc.webview.internal.interfaces.IOpenFileChooser
    public final void openFileChooser(ValueCallback valueCallback) {
        if (this.b.onShowFileChooser(this.a, new j(valueCallback), new k(null, null))) {
            return;
        }
        this.b.openFileChooser(valueCallback);
    }

    @Override // com.uc.webview.internal.interfaces.IOpenFileChooser
    public final void openFileChooser(ValueCallback valueCallback, String str) {
        if (this.b.onShowFileChooser(this.a, new j(valueCallback), new k(str, null))) {
            return;
        }
        this.b.openFileChooser(valueCallback);
    }

    @Override // com.uc.webview.internal.interfaces.IOpenFileChooser
    public final void openFileChooser(ValueCallback valueCallback, String str, String str2) {
        if (this.b.onShowFileChooser(this.a, new j(valueCallback), new k(str, str2))) {
            return;
        }
        this.b.openFileChooser(valueCallback);
    }
}
