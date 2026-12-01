package com.uc.webview.internal.setup.component;

import android.webkit.ValueCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class i1 {
    public static final Class a;
    public static final Class b;
    public static final int c;
    public static final int[] d;
    public static final /* synthetic */ boolean e = true;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("com.uc.pars.api.Pars");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.uc.pars.api.IParsObserver");
        } catch (Throwable unused2) {
        }
        b = cls2;
        c = 6;
        d = new int[]{20, 60, 300, 600, 900};
    }

    public static g1 a(String str, String str2) {
        try {
            Object objA = com.uc.webview.base.t.a(null, a, "getResource", new Class[]{String.class, String.class}, new Object[]{str, str2});
            if (objA != null) {
                return new g1(objA);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static HashMap a() {
        try {
            Object objA = com.uc.webview.base.t.a(null, a, "getAllLoadedBundleInfos", new Class[0], new Object[0]);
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

    public static t a(HashMap map, z0 z0Var, boolean z, int i) {
        x0 x0Var;
        Class cls = a;
        if (cls == null) {
            return new t("ParsCls not found", Integer.toString(-1));
        }
        if (z0Var == null) {
            x0Var = null;
        } else {
            try {
                x0Var = new x0(z0Var);
            } catch (Throwable th) {
                return new t(th.toString(), Integer.toString(-2));
            }
        }
        ArrayList arrayListA = h.a();
        com.uc.webview.base.t.a(null, cls, "checkUpgrade", new Class[]{Map.class, List.class, ValueCallback.class}, new Object[]{map, arrayListA, x0Var});
        return new s(arrayListA, map, z, i);
    }

    public static void a(r1 r1Var, i0 i0Var, o1 o1Var) {
        w0 w0Var;
        if (!e && (a == null || b == null || v0.b == null)) {
            throw new AssertionError();
        }
        HashMap map = w0.l;
        synchronized (map) {
            try {
                w0Var = (w0) map.get(r1Var.d);
                if (w0Var == null) {
                    w0Var = new w0(r1Var, i0Var);
                    map.put(r1Var.d, w0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.uc.webview.base.task.i.a(w0Var.c, new r0(w0Var, o1Var), null, 0L);
    }
}
