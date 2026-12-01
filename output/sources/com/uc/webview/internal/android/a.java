package com.uc.webview.internal.android;

import android.webkit.DownloadListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements DownloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.uc.webview.export.DownloadListener f49363a;

    public a(com.uc.webview.export.DownloadListener downloadListener) {
        this.f49363a = downloadListener;
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j12) {
        com.uc.webview.export.DownloadListener downloadListener = this.f49363a;
        if (downloadListener != null) {
            downloadListener.onDownloadStart(str, str2, str3, str4, j12);
        }
    }
}
