package com.uc.webview.internal.android;

import com.uc.webview.export.JsPromptResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements JsPromptResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.webkit.JsPromptResult f49369a;

    public d(android.webkit.JsPromptResult jsPromptResult) {
        this.f49369a = jsPromptResult;
    }

    @Override // com.uc.webview.export.JsPromptResult, com.uc.webview.export.JsResult
    public final void cancel() {
        this.f49369a.cancel();
    }

    @Override // com.uc.webview.export.JsPromptResult, com.uc.webview.export.JsResult
    public final void confirm() {
        this.f49369a.confirm();
    }

    @Override // com.uc.webview.export.JsPromptResult
    public final void confirm(String str) {
        this.f49369a.confirm(str);
    }
}
