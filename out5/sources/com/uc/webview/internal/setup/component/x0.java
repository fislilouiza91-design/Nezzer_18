package com.uc.webview.internal.setup.component;

import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x0 implements ValueCallback {
    public final /* synthetic */ ValueCallback a;

    public x0(z0 z0Var) {
        this.a = z0Var;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        this.a.onReceiveValue(new h1(obj));
    }
}
