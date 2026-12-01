package com.uc.webview.internal.setup;

import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w implements Runnable {
    public final /* synthetic */ ValueCallback a;
    public final /* synthetic */ Integer b;

    public w(ValueCallback valueCallback, Integer num) {
        this.a = valueCallback;
        this.b = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onReceiveValue(this.b);
    }
}
