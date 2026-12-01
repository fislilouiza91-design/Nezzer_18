package com.uc.webview.internal.android;

import android.webkit.WebMessage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r extends WebMessage {
    public final com.uc.webview.export.WebMessage a;

    public r(com.uc.webview.export.WebMessage webMessage) {
        super(webMessage.getData());
        this.a = webMessage;
    }

    @Override // android.webkit.WebMessage
    public final String getData() {
        return this.a.getData();
    }
}
