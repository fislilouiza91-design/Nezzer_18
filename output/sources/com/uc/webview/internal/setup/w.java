package com.uc.webview.internal.setup;

import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f49807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Integer f49808b;

    public w(ValueCallback valueCallback, Integer num) {
        this.f49807a = valueCallback;
        this.f49808b = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f49807a.onReceiveValue(this.f49808b);
    }
}
