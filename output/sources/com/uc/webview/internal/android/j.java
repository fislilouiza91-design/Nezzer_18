package com.uc.webview.internal.android;

import android.net.Uri;
import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f49373a;

    public j(ValueCallback valueCallback) {
        this.f49373a = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        Uri[] uriArr = (Uri[]) obj;
        this.f49373a.onReceiveValue(uriArr == null ? null : uriArr[0]);
    }
}
