package com.uc.webview.internal.android;

import android.os.Handler;
import com.uc.webview.export.WebMessage;
import com.uc.webview.export.WebMessagePort;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t extends WebMessagePort {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.webkit.WebMessagePort f49384a;

    public t(android.webkit.WebMessagePort webMessagePort) {
        this.f49384a = webMessagePort;
    }

    @Override // com.uc.webview.export.WebMessagePort
    public final void close() {
        this.f49384a.close();
    }

    @Override // com.uc.webview.export.WebMessagePort
    public final void postMessage(WebMessage webMessage) {
    }

    @Override // com.uc.webview.export.WebMessagePort
    public final void setWebMessageCallback(WebMessagePort.WebMessageCallback webMessageCallback) {
        this.f49384a.setWebMessageCallback(new s());
    }

    @Override // com.uc.webview.export.WebMessagePort
    public final void setWebMessageCallback(WebMessagePort.WebMessageCallback webMessageCallback, Handler handler) {
        this.f49384a.setWebMessageCallback(new s());
    }
}
