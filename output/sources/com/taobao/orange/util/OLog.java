package com.taobao.orange.util;

import android.taobao.windvane.embed.a;
import com.taobao.analysis.v3.Constants;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OLog {
    private static final String PRE_TAG = "NOrange.";
    public static volatile boolean isUseTlog = false;

    public static class Level {
        public static final int D = 1;
        public static final int E = 4;
        public static final int I = 2;
        public static final int L = 5;
        public static final int V = 0;
        public static final int W = 3;

        public static int valueOf(String str) {
            char cCharAt = str.charAt(0);
            if (cCharAt == 'D') {
                return 1;
            }
            if (cCharAt == 'E') {
                return 4;
            }
            if (cCharAt == 'I') {
                return 2;
            }
            if (cCharAt != 'V') {
                return cCharAt != 'W' ? 5 : 3;
            }
            return 0;
        }
    }

    static {
        try {
            isUseTlog = true;
        } catch (ClassNotFoundException unused) {
            isUseTlog = false;
        }
    }

    private static String buildLogMsg(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(" ");
            sb2.append(str);
        }
        if (objArr != null) {
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (i13 >= objArr.length) {
                    break;
                }
                sb2.append(" ");
                sb2.append(formatKv(objArr[i12], objArr[i13]));
                i12 += 2;
            }
            if (i12 == objArr.length - 1) {
                sb2.append(" ");
                sb2.append(objArr[i12]);
            }
        }
        return sb2.toString();
    }

    private static String buildLogTag(String str) {
        return a.c(PRE_TAG, str);
    }

    public static void d(String str, String str2, Object... objArr) {
        if (isPrintLog(1)) {
            if (isUseTlog) {
                AdapterForTLog.logd(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                buildLogTag(str);
                buildLogMsg(str2, objArr);
            }
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        if (isUseTlog) {
            AdapterForTLog.loge(buildLogTag(str), buildLogMsg(str2, objArr));
        } else {
            buildLogTag(str);
            buildLogMsg(str2, objArr);
        }
    }

    private static String formatKv(Object obj, Object obj2) {
        StringBuilder sb2 = new StringBuilder();
        if (obj == null) {
            obj = "";
        }
        sb2.append(obj);
        sb2.append(Constants.Symbol.COLON);
        if (obj2 == null) {
            obj2 = "";
        }
        sb2.append(obj2);
        return sb2.toString();
    }

    public static void i(String str, String str2, Object... objArr) {
        if (isPrintLog(2)) {
            if (isUseTlog) {
                AdapterForTLog.logi(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                buildLogTag(str);
                buildLogMsg(str2, objArr);
            }
        }
    }

    public static boolean isPrintLog(int i12) {
        return !isUseTlog || i12 >= Level.valueOf(AdapterForTLog.getLogLevel());
    }

    @Deprecated
    public static void setPrintLog(boolean z12) {
    }

    @Deprecated
    public static void setUseTlog(boolean z12) {
    }

    public static void v(String str, String str2, Object... objArr) {
        if (isPrintLog(0)) {
            if (isUseTlog) {
                AdapterForTLog.logv(buildLogTag(str), buildLogMsg(str2, objArr));
            } else {
                buildLogTag(str);
                buildLogMsg(str2, objArr);
            }
        }
    }

    public static void w(String str, String str2, Object... objArr) {
        if (isUseTlog) {
            AdapterForTLog.logw(buildLogTag(str), buildLogMsg(str2, objArr));
        } else {
            buildLogTag(str);
            buildLogMsg(str2, objArr);
        }
    }

    public static void e(String str, String str2, Throwable th2, Object... objArr) {
        if (isUseTlog) {
            AdapterForTLog.loge(buildLogTag(str), buildLogMsg(str2, objArr), th2);
        } else {
            buildLogTag(str);
            buildLogMsg(str2, objArr);
        }
    }

    public static void w(String str, String str2, Throwable th2, Object... objArr) {
        if (isUseTlog) {
            AdapterForTLog.logw(buildLogTag(str), buildLogMsg(str2, objArr), th2);
        } else {
            buildLogTag(str);
            buildLogMsg(str2, objArr);
        }
    }
}
