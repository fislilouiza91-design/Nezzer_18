package com.uc.webview.internal;

import com.taobao.tao.messagekit.base.network.MtopConnection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class e {
    public static final /* synthetic */ int a = 0;

    static {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            try {
                cls.getMethod(MtopConnection.REQ_MODE_GET, String.class);
            } catch (Throwable unused) {
            }
            try {
                cls.getMethod(MtopConnection.REQ_MODE_GET, String.class, String.class);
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
