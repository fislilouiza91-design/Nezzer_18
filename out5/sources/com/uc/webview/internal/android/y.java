package com.uc.webview.internal.android;

import android.webkit.WebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class y extends WebView.VisualStateCallback {
    public final /* synthetic */ com.uc.webview.export.WebView.VisualStateCallback a;

    public y(com.uc.webview.export.WebView.VisualStateCallback visualStateCallback) {
        this.a = visualStateCallback;
    }

    @Override // android.webkit.WebView.VisualStateCallback
    public final void onComplete(long j) {
        this.a.onComplete(j);
    }
}
