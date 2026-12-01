package com.uc.webview.internal.android;

import com.uc.webview.export.WebChromeClient;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l implements WebChromeClient.CustomViewCallback {
    public final android.webkit.WebChromeClient.CustomViewCallback a;

    public l(android.webkit.WebChromeClient.CustomViewCallback customViewCallback) {
        this.a = customViewCallback;
    }

    @Override // com.uc.webview.export.WebChromeClient.CustomViewCallback
    public final void onCustomViewHidden() {
        android.webkit.WebChromeClient.CustomViewCallback customViewCallback = this.a;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
    }
}
