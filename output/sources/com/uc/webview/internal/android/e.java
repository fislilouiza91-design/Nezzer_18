package com.uc.webview.internal.android;

import com.uc.webview.export.JsResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements JsResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.webkit.JsResult f49371a;

    public e(android.webkit.JsResult jsResult) {
        this.f49371a = jsResult;
    }

    @Override // com.uc.webview.export.JsResult
    public final void cancel() {
        this.f49371a.cancel();
    }

    @Override // com.uc.webview.export.JsResult
    public final void confirm() {
        this.f49371a.confirm();
    }
}
