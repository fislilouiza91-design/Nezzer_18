package com.uc.webview.internal.android;

import android.webkit.WebView;
import com.uc.webview.internal.interfaces.IWebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class z implements IWebView.IHitTestResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebView.HitTestResult f49389a;

    public z(WebView.HitTestResult hitTestResult) {
        this.f49389a = hitTestResult;
    }

    @Override // com.uc.webview.internal.interfaces.IWebView.IHitTestResult
    public final String getExtra() {
        return this.f49389a.getExtra();
    }

    @Override // com.uc.webview.internal.interfaces.IWebView.IHitTestResult
    public final int getType() {
        return this.f49389a.getType();
    }
}
