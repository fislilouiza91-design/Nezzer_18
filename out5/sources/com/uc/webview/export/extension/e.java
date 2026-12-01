package com.uc.webview.export.extension;

import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e implements ValueCallback {
    public final /* synthetic */ ValueCallback a;

    public e(ValueCallback valueCallback) {
        this.a = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        if (((Integer) obj).intValue() == 16384) {
            this.a.onReceiveValue(null);
        }
    }
}
