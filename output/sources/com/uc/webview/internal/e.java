package com.uc.webview.internal;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f49397a = 0;

    static {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            try {
                cls.getMethod("get", String.class);
            } catch (Throwable unused) {
            }
            try {
                cls.getMethod("get", String.class, String.class);
            } catch (Throwable unused2) {
            }
            try {
                cls.getMethod("getInt", String.class, Integer.TYPE);
            } catch (Throwable unused3) {
            }
            try {
                cls.getMethod("getLong", String.class, Long.TYPE);
            } catch (Throwable unused4) {
            }
            try {
                cls.getMethod("getBoolean", String.class, Boolean.TYPE);
            } catch (Throwable unused5) {
            }
            cls.getMethod("set", String.class, String.class);
        } catch (Throwable unused6) {
        }
    }
}
