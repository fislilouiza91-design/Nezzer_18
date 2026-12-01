package com.uc.webview.internal.android;

import android.webkit.WebView;
import com.uc.webview.internal.interfaces.IWebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z implements IWebView.IHitTestResult {
    public final WebView.HitTestResult a;

    public z(WebView.HitTestResult hitTestResult) {
        this.a = hitTestResult;
    }

    @Override // com.uc.webview.internal.interfaces.IWebView.IHitTestResult
    public final String getExtra() {
        return this.a.getExtra();
    }

    @Override // com.uc.webview.internal.interfaces.IWebView.IHitTestResult
    public final int getType() {
        return this.a.getType();
    }
}
