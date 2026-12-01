package com.uc.webview.export.extension;

import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f49303a;

    public e(ValueCallback valueCallback) {
        this.f49303a = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        if (((Integer) obj).intValue() == 16384) {
            this.f49303a.onReceiveValue(null);
        }
    }
}
