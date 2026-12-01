package com.uc.webview.internal.android;

import android.webkit.WebMessage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r extends WebMessage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.uc.webview.export.WebMessage f49383a;

    public r(com.uc.webview.export.WebMessage webMessage) {
        super(webMessage.getData());
        this.f49383a = webMessage;
    }

    @Override // android.webkit.WebMessage
    public final String getData() {
        return this.f49383a.getData();
    }
}
