package com.uc.webview.internal.android;

import android.net.Uri;
import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements ValueCallback {
    public final /* synthetic */ ValueCallback a;

    public j(ValueCallback valueCallback) {
        this.a = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Uri[] uriArr = (Uri[]) obj;
        this.a.onReceiveValue(uriArr == null ? null : uriArr[0]);
    }
}
