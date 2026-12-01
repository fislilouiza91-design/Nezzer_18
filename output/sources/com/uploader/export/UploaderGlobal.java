package com.uploader.export;

import android.content.Context;
import androidx.annotation.NonNull;
import hu1.a;
import hu1.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class UploaderGlobal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Context f50329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, a> f50330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, a> f50331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, a> f50332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, d> f50333e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Definition {
    }

    static {
        ConcurrentHashMap<Integer, a> concurrentHashMap = new ConcurrentHashMap<>();
        f50330b = concurrentHashMap;
        ConcurrentHashMap<Integer, a> concurrentHashMap2 = new ConcurrentHashMap<>();
        f50331c = concurrentHashMap2;
        ConcurrentHashMap<Integer, a> concurrentHashMap3 = new ConcurrentHashMap<>();
        f50332d = concurrentHashMap3;
        f50333e = new ConcurrentHashMap<>();
        concurrentHashMap.put(0, new a(0, "21646297", "arup.m.taobao.com", "106.11.53.94"));
        concurrentHashMap2.put(0, new a(1, "21646297", "pre-arup.m.taobao.com", "140.205.173.180"));
        concurrentHashMap3.put(0, new a(2, "4272", "daily.arup.m.alibaba.net", "100.69.167.214"));
    }

    public static void a(@NonNull su1.a aVar) {
        f50333e.put(Integer.valueOf(aVar.f68530a.getInstanceType()), aVar);
    }

    public static void b(int i12, String str) {
        ConcurrentHashMap<Integer, a> concurrentHashMap;
        if (i12 != 1) {
            concurrentHashMap = i12 != 2 ? f50330b : f50332d;
        } else {
            concurrentHashMap = f50331c;
        }
        ConcurrentHashMap<Integer, a> concurrentHashMap2 = concurrentHashMap;
        synchronized (concurrentHashMap2) {
            a aVar = concurrentHashMap2.get(0);
            concurrentHashMap2.put(0, new a(i12, str, 0, aVar.f55301c, aVar.f55302d));
        }
    }

    public static void c(a aVar) {
        int i12 = aVar.f55299a;
        if (i12 == 1) {
            f50331c.put(0, aVar);
        } else if (i12 != 2) {
            f50330b.put(0, aVar);
        } else {
            f50332d.put(0, aVar);
        }
    }

    public static Context d() {
        if (f50329a != null) {
            return f50329a;
        }
        synchronized (UploaderGlobal.class) {
            if (f50329a != null) {
                return f50329a;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                f50329a = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return f50329a;
        }
    }
}
