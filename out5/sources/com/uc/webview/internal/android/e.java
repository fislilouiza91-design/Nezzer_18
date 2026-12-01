package com.uc.webview.internal.android;

import com.uc.webview.export.JsResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements JsResult {
    public final android.webkit.JsResult a;

    public e(android.webkit.JsResult jsResult) {
        this.a = jsResult;
    }

    @Override // com.uc.webview.export.JsResult
    public final void cancel() {
        this.a.cancel();
    }

    @Override // com.uc.webview.export.JsResult
    public final void confirm() {
        this.a.confirm();
    }
}
