package com.uc.webview.internal.setup.component;

import android.webkit.ValueCallback;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f49522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f49523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f49524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f49525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ boolean f49526e = true;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("com.uc.pars.api.Pars");
        } catch (Throwable unused) {
            cls = null;
        }
        f49522a = cls;
        try {
            cls2 = Class.forName("com.uc.pars.api.IParsObserver");
        } catch (Throwable unused2) {
        }
        f49523b = cls2;
        f49524c = 6;
        f49525d = new int[]{20, 60, 300, 600, SecExceptionCode.SEC_ERROR_UMID_VALID};
    }

    public static g1 a(String str, String str2) {
        try {
            Object objA = com.uc.webview.base.t.a(null, f49522a, "getResource", new Class[]{String.class, String.class}, new Object[]{str, str2});
            if (objA != null) {
                return new g1(objA);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static HashMap a() {
        try {
            Object objA = com.uc.webview.base.t.a(null, f49522a, "getAllLoadedBundleInfos", new Class[0], new Object[0]);
            if (objA instanceof Map) {
                Map map = (Map) objA;
                HashMap map2 = new HashMap();
                for (String str : map.keySet()) {
                    map2.put(str, new f1(map.get(str)));
                }
                return map2;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static t a(HashMap map, z0 z0Var, boolean z12, int i12) {
        x0 x0Var;
        Class cls = f49522a;
        if (cls == null) {
            return new t("ParsCls not found", Integer.toString(-1));
        }
        if (z0Var == null) {
            x0Var = null;
        } else {
            try {
                x0Var = new x0(z0Var);
            } catch (Throwable th2) {
                return new t(th2.toString(), Integer.toString(-2));
            }
        }
        ArrayList arrayListA = h.a();
        com.uc.webview.base.t.a(null, cls, "checkUpgrade", new Class[]{Map.class, List.class, ValueCallback.class}, new Object[]{map, arrayListA, x0Var});
        return new s(arrayListA, map, z12, i12);
    }

    public static void a(r1 r1Var, i0 i0Var, o1 o1Var) {
        w0 w0Var;
        if (!f49526e && (f49522a == null || f49523b == null || v0.f49613b == null)) {
            throw new AssertionError();
        }
        HashMap map = w0.f49615l;
        synchronized (map) {
            try {
                w0Var = (w0) map.get(r1Var.f49595d);
                if (w0Var == null) {
                    w0Var = new w0(r1Var, i0Var);
                    map.put(r1Var.f49595d, w0Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        com.uc.webview.base.task.i.a(w0Var.f49618c, new r0(w0Var, o1Var), null, 0L);
    }
}
