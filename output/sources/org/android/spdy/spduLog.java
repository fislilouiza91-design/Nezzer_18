package org.android.spdy;

import anet.channel.util.ALog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class spduLog {
    private static int defaultLogLevel = 0;
    private static volatile boolean isValid = false;

    public static class Level {
        public static final int D = 1;
        public static final int E = 4;
        public static final int F = 5;
        public static final int I = 2;
        public static final int V = 0;
        public static final int W = 3;
    }

    static {
        try {
            isValid = true;
        } catch (ClassNotFoundException unused) {
            isValid = false;
        }
        defaultLogLevel = 4;
    }

    public static void Logd(String str, String str2) {
        if (!SpdyAgent.enableDebug || str == null || str2 == null) {
            return;
        }
        Thread.currentThread().getId();
    }

    public static void Loge(String str, String str2) {
        if (!SpdyAgent.enableDebug || str == null || str2 == null) {
            return;
        }
        Thread.currentThread().getId();
    }

    public static void Logi(String str, String str2) {
        if (!SpdyAgent.enableDebug || str == null || str2 == null) {
            return;
        }
        Thread.currentThread().getId();
    }

    public static void Tloge(String str, String str2, String str3, Object... objArr) {
        logAdapter(4, str, str2, str3, objArr);
    }

    private static void d(String str, String str2, String str3, Object... objArr) {
        try {
            if (isValid) {
                ALog.c(str, str2, str3, objArr);
            }
        } catch (Throwable unused) {
        }
    }

    private static void e(String str, String str2, String str3, Object... objArr) {
        try {
            if (isValid) {
                ALog.e(str, str2, str3, objArr);
            }
        } catch (Throwable unused) {
        }
    }

    private static void i(String str, String str2, String str3, Object... objArr) {
        try {
            if (isValid) {
                ALog.f(str, str2, str3, objArr);
            }
        } catch (Throwable unused) {
        }
    }

    public static void logAdapter(int i12, String str, String str2, String str3, Object... objArr) {
        if (!iz1.e.f56737c || i12 < defaultLogLevel) {
            return;
        }
        if (i12 == 1) {
            d(str, android.taobao.windvane.jsbridge.api.d.b(str3, "|"), str2, objArr);
        } else if (i12 == 2) {
            i(str, android.taobao.windvane.jsbridge.api.d.b(str3, "|"), str2, objArr);
        } else {
            if (i12 != 4) {
                return;
            }
            e(str, android.taobao.windvane.jsbridge.api.d.b(str3, "|"), str2, objArr);
        }
    }

    public static void Logd(String str, String str2, Object obj) {
        if (SpdyAgent.enableDebug) {
            StringBuilder sbA = m0.b.a(str2);
            sbA.append(String.valueOf(obj));
            Logd(str, sbA.toString());
        }
    }

    public static void Loge(String str, String str2, Object obj) {
        if (SpdyAgent.enableDebug) {
            Loge(str, str2 + obj);
        }
    }

    public static void Logi(String str, String str2, long j12) {
        if (SpdyAgent.enableDebug) {
            StringBuilder sbA = m0.b.a(str2);
            sbA.append(String.valueOf(j12));
            Logi(str, sbA.toString());
        }
    }

    public static void Logi(String str, String str2, Object obj) {
        if (SpdyAgent.enableDebug) {
            Logi(str, str2 + obj);
        }
    }
}
