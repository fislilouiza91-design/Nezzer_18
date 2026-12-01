package com.aliexpress.service.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile a f39297a;

    public interface a {
        void a(String str, String str2, String str3);

        void b(String str, String str2);

        void c(String str, String str2, Throwable th2, Object... objArr);

        void d(String str, String str2, Throwable th2, Object... objArr);

        void d(String str, String str2, Object... objArr);

        void e(String str, String str2, Throwable th2, Object... objArr);

        void e(String str, String str2, Object... objArr);

        void f(String str, Throwable th2, Object... objArr);

        void i(String str, String str2, Object... objArr);

        void v(String str, String str2, Object... objArr);

        void w(String str, String str2, Object... objArr);
    }

    public static void a(String str, String str2, Object... objArr) {
        if (f39297a == null) {
            return;
        }
        f39297a.d(str, str2, objArr);
    }

    public static void b(String str, String str2, Throwable th2, Object... objArr) {
        if (f39297a == null) {
            return;
        }
        f39297a.d(str, str2, th2, objArr);
    }

    public static void c(String str, String str2, Object... objArr) {
        if (f39297a == null) {
            return;
        }
        f39297a.e(str, str2, objArr);
    }

    public static void d(String str, Throwable th2, Object... objArr) {
        if (f39297a == null) {
            return;
        }
        f39297a.f(str, th2, objArr);
    }

    public static void e(String str, String str2, Object... objArr) {
        if (f39297a == null) {
            return;
        }
        f39297a.i(str, str2, objArr);
    }

    public static void f(String str, String str2, String str3) {
        if (f39297a == null) {
            return;
        }
        f39297a.a(str, str2, str3);
    }

    public static void g(String str, String str2, Throwable th2, Object... objArr) {
        if (f39297a == null) {
            return;
        }
        f39297a.e(str, str2, th2, objArr);
    }

    public static void h(String str, String str2, Object... objArr) {
        if (f39297a == null) {
            return;
        }
        f39297a.v(str, str2, objArr);
    }

    public static void i(String str, String str2, Throwable th2, Object... objArr) {
        if (f39297a == null) {
            return;
        }
        f39297a.c(str, str2, th2, objArr);
    }

    public static void j(String str, String str2, Object... objArr) {
        if (f39297a == null) {
            return;
        }
        f39297a.w(str, str2, objArr);
    }

    public static void k(String str, String str2) {
        if (f39297a == null) {
            return;
        }
        f39297a.b(str, str2);
    }
}
