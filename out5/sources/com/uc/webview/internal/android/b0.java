package com.uc.webview.internal.android;

import com.uc.webview.export.WebResourceError;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class b0 extends WebResourceError {
    public final android.webkit.WebResourceError a;

    public b0(android.webkit.WebResourceError webResourceError) {
        this.a = webResourceError;
    }

    @Override // com.uc.webview.export.WebResourceError
    public final CharSequence getDescription() {
        return this.a.getDescription();
    }

    @Override // com.uc.webview.export.WebResourceError
    public final int getErrorCode() {
        return com.google.android.material.internal.j.a(this.a);
    }
}
