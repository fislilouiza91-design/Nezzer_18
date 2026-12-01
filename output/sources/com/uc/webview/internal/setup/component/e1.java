package com.uc.webview.internal.setup.component;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f49483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f49484b;

    static {
        Class cls = i1.f49522a;
        f49483a = com.uc.webview.base.t.a(cls, "deleteBundleByVersions", String.class, String[].class, String[].class);
        f49484b = com.uc.webview.base.t.a(cls, "deleteBundleInfoList", String.class);
    }
}
