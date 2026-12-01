package com.uc.webview.internal.setup.component;

import android.webkit.ValueCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class x0 implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f49631a;

    public x0(z0 z0Var) {
        this.f49631a = z0Var;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        this.f49631a.onReceiveValue(new h1(obj));
    }
}
