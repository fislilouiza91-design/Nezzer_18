package com.uc.webview.internal.android;

import com.uc.webview.export.WebChromeClient;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l implements WebChromeClient.CustomViewCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.webkit.WebChromeClient.CustomViewCallback f49376a;

    public l(android.webkit.WebChromeClient.CustomViewCallback customViewCallback) {
        this.f49376a = customViewCallback;
    }

    @Override // com.uc.webview.export.WebChromeClient.CustomViewCallback
    public final void onCustomViewHidden() {
        android.webkit.WebChromeClient.CustomViewCallback customViewCallback = this.f49376a;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
    }
}
