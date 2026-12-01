package com.uc.webview.internal.setup.component;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e1 {
    public static final Method a;
    public static final Method b;

    static {
        Class cls = i1.a;
        a = com.uc.webview.base.t.a(cls, "deleteBundleByVersions", String.class, String[].class, String[].class);
        b = com.uc.webview.base.t.a(cls, "deleteBundleInfoList", String.class);
    }
}
