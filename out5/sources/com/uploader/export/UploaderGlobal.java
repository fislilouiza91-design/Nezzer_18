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
    public static volatile Context a;
    public static final ConcurrentHashMap<Integer, a> b;
    public static final ConcurrentHashMap<Integer, a> c;
    public static final ConcurrentHashMap<Integer, a> d;
    public static final ConcurrentHashMap<Integer, d> e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Definition {
    }

    static {
        ConcurrentHashMap<Integer, a> concurrentHashMap = new ConcurrentHashMap<>();
        b = concurrentHashMap;
        ConcurrentHashMap<Integer, a> concurrentHashMap2 = new ConcurrentHashMap<>();
        c = concurrentHashMap2;
        ConcurrentHashMap<Integer, a> concurrentHashMap3 = new ConcurrentHashMap<>();
        d = concurrentHashMap3;
        e = new ConcurrentHashMap<>();
        concurrentHashMap.put(0, new a(0, "21646297", "arup.m.taobao.com", "106.11.53.94"));
        concurrentHashMap2.put(0, new a(1, "21646297", "pre-arup.m.taobao.com", "140.205.173.180"));
        concurrentHashMap3.put(0, new a(2, "4272", "daily.arup.m.alibaba.net", "100.69.167.214"));
    }

    public static void a(@NonNull su1.a aVar) {
        e.put(Integer.valueOf(aVar.a.getInstanceType()), aVar);
    }

    public static void b(int i, String str) {
        ConcurrentHashMap<Integer, a> concurrentHashMap;
        if (i != 1) {
            concurrentHashMap = i != 2 ? b : d;
        } else {
            concurrentHashMap = c;
        }
        ConcurrentHashMap<Integer, a> concurrentHashMap2 = concurrentHashMap;
        synchronized (concurrentHashMap2) {
            a aVar = concurrentHashMap2.get(0);
            concurrentHashMap2.put(0, new a(i, str, 0, aVar.c, aVar.d));
        }
    }

    public static void c(a aVar) {
        int i = aVar.a;
        if (i == 1) {
            c.put(0, aVar);
        } else if (i != 2) {
            b.put(0, aVar);
        } else {
            d.put(0, aVar);
        }
    }

    public static Context d() {
        if (a != null) {
            return a;
        }
        synchronized (UploaderGlobal.class) {
            if (a != null) {
                return a;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                a = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return a;
        }
    }
}
