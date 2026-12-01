package com.uc.webview.internal.setup.component;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class v0 {
    public static final u0 a;
    public static final u0 b;

    static {
        Class<?> cls;
        Class<?> cls2;
        String[] strArr = {"com.uc.pars.api.Pars$PackageListener", "com.uc.pars.api.Pars$ParsPackageCallback"};
        Class cls3 = i1.a;
        try {
            cls = Class.forName("com.uc.pars.api.Pars$IPackageInfo");
        } catch (Throwable unused) {
            cls = null;
        }
        u0 u0Var = null;
        u0 u0Var2 = null;
        for (int i = 0; i < 2; i++) {
            try {
                cls2 = Class.forName(strArr[i]);
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                if (u0Var == null && cls != null) {
                    try {
                        Method methodA = com.uc.webview.base.t.a(i1.a, "downloadBundle", cls, Boolean.TYPE, cls2);
                        if (methodA != null) {
                            u0Var = new u0(cls2, methodA);
                        }
                    } catch (Throwable unused3) {
                    }
                }
                if (u0Var2 == null) {
                    try {
                        Method methodA2 = com.uc.webview.base.t.a(i1.a, "downloadBundle", String.class, cls2);
                        if (methodA2 != null) {
                            u0Var2 = new u0(cls2, methodA2);
                        }
                    } catch (Throwable unused4) {
                    }
                }
                if (u0Var != null && u0Var2 != null) {
                    break;
                }
            }
        }
        a = u0Var;
        b = u0Var2;
    }

    public static void a(w0 w0Var, String str, Object obj) {
        j1 j1Var = new j1(w0Var);
        u0 u0Var = a;
        if (u0Var != null && obj != null) {
            String str2 = w0Var.a;
            com.uc.webview.base.t.a((Object) null, u0Var.b, new Object[]{obj, Boolean.FALSE, Proxy.newProxyInstance(u0Var.a.getClassLoader(), new Class[]{u0Var.a}, j1Var)});
        } else {
            String str3 = w0Var.a;
            u0 u0Var2 = b;
            com.uc.webview.base.t.a((Object) null, u0Var2.b, new Object[]{str, Proxy.newProxyInstance(u0Var2.a.getClassLoader(), new Class[]{u0Var2.a}, j1Var)});
        }
    }
}
