package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static k1 f47297a;

    public static synchronized k1 a() {
        try {
            if (f47297a == null) {
                f47297a = p1.c().b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f47297a;
    }

    public static void b(int i12, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (a() == null || !x0.b().a()) {
            return;
        }
        if (i12 == 1 || i12 == 0) {
            f47297a.b(i12, str, linkedHashMap);
            return;
        }
        z.d("hmsSdk", "Data type no longer collects range.type: " + i12);
    }

    public static void c() {
        if (a() == null || !x0.b().a()) {
            return;
        }
        f47297a.a(-1);
    }

    public static void a(int i12, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (a() == null || !x0.b().a()) {
            return;
        }
        if (i12 == 1 || i12 == 0) {
            f47297a.a(i12, str, linkedHashMap);
            return;
        }
        z.d("hmsSdk", "Data type no longer collects range.type: " + i12);
    }

    public static boolean b() {
        return p1.c().a();
    }

    @Deprecated
    public static void a(Context context, String str, String str2) {
        if (a() != null) {
            f47297a.a(context, str, str2);
        }
    }
}
