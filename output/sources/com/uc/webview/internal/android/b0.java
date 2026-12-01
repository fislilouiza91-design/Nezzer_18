package com.uc.webview.internal.android;

import com.uc.webview.export.WebResourceError;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 extends WebResourceError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.webkit.WebResourceError f49366a;

    public b0(android.webkit.WebResourceError webResourceError) {
        this.f49366a = webResourceError;
    }

    @Override // com.uc.webview.export.WebResourceError
    public final CharSequence getDescription() {
        return this.f49366a.getDescription();
    }

    @Override // com.uc.webview.export.WebResourceError
    public final int getErrorCode() {
        return this.f49366a.getErrorCode();
    }
}
