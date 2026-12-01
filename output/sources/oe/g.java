package oe;

import android.taobao.windvane.webview.k;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f64191c;

    public g(d dVar) {
        this.f64191c = dVar;
    }

    @Override // android.taobao.windvane.webview.k, android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        consoleMessage.message();
        consoleMessage.lineNumber();
        consoleMessage.sourceId();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        d dVar = this.f64191c;
        if (dVar != null) {
            return dVar.e(webView, str, str2, jsResult);
        }
        return false;
    }

    @Override // android.taobao.windvane.webview.k, android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        d dVar = this.f64191c;
        if (dVar == null) {
            return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        if (dVar.i(webView, str, str2, str3, jsPromptResult)) {
            return true;
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i12) {
        d dVar = this.f64191c;
        if (dVar != null) {
            dVar.f(webView, i12);
        }
        super.onProgressChanged(webView, i12);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        d dVar = this.f64191c;
        if (dVar != null) {
            dVar.c(webView, str);
        }
    }
}
