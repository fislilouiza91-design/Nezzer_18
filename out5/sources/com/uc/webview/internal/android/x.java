package com.uc.webview.internal.android;

import android.webkit.WebView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x implements WebView.FindListener {
    public final /* synthetic */ com.uc.webview.export.WebView.FindListener a;

    public x(com.uc.webview.export.WebView.FindListener findListener) {
        this.a = findListener;
    }

    @Override // android.webkit.WebView.FindListener
    public final void onFindResultReceived(int i, int i2, boolean z) {
        this.a.onFindResultReceived(i, i2, z);
    }
}
