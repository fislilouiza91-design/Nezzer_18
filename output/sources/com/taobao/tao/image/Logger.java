package com.taobao.tao.image;

import android.text.TextUtils;
import com.taobao.tlog.adapter.AdapterForTLog;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Logger {
    public static final String COMMON_TAG = "STRATEGY.ALL";
    private static Formatter sFormatter;
    private static Integer sMinLogLevel;
    private static StringBuilder sSB;
    public static final char LEVEL_V = 'V';
    public static final char LEVEL_D = 'D';
    public static final char LEVEL_I = 'I';
    public static final char LEVEL_W = 'W';
    public static final char LEVEL_E = 'E';
    public static final char LEVEL_L = 'L';
    public static final char[] sLogTypes = {LEVEL_V, LEVEL_D, LEVEL_I, LEVEL_W, LEVEL_E, LEVEL_L};
    private static boolean sTLogValid = AdapterForTLog.isValid();
    private static final Object FORMAT_LOCK = new Object();

    public static void d(String str, String str2, Object... objArr) {
        if (isLoggable(LEVEL_D)) {
            if (sTLogValid) {
                AdapterForTLog.logd(str, fastFormat(str2, objArr));
            } else {
                fastFormat(str2, objArr);
            }
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        if (isLoggable(LEVEL_E)) {
            if (sTLogValid) {
                AdapterForTLog.loge(str, fastFormat(str2, objArr));
            } else {
                fastFormat(str2, objArr);
            }
        }
    }

    private static String fastFormat(String str, Object... objArr) {
        String strSubstring;
        synchronized (FORMAT_LOCK) {
            try {
                StringBuilder sb2 = sSB;
                if (sb2 == null) {
                    sSB = new StringBuilder(250);
                } else {
                    sb2.setLength(0);
                }
                if (sFormatter == null) {
                    sFormatter = new Formatter(sSB, Locale.getDefault());
                }
                sFormatter.format(str, objArr);
                strSubstring = sSB.substring(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strSubstring;
    }

    private static int getLogTypeIndex(char c12) {
        int i12 = 0;
        while (true) {
            char[] cArr = sLogTypes;
            if (i12 >= cArr.length) {
                return -1;
            }
            if (cArr[i12] == c12) {
                return i12;
            }
            i12++;
        }
    }

    public static void i(String str, String str2, Object... objArr) {
        if (isLoggable(LEVEL_I)) {
            if (sTLogValid) {
                AdapterForTLog.logi(str, fastFormat(str2, objArr));
            } else {
                fastFormat(str2, objArr);
            }
        }
    }

    public static boolean isLoggable(char c12) {
        if (sMinLogLevel == null) {
            if (sTLogValid) {
                String logLevel = AdapterForTLog.getLogLevel();
                sMinLogLevel = Integer.valueOf(getLogTypeIndex(TextUtils.isEmpty(logLevel) ? LEVEL_L : logLevel.charAt(0)));
            } else {
                sMinLogLevel = Integer.valueOf(getLogTypeIndex(LEVEL_V));
            }
        }
        return getLogTypeIndex(c12) >= sMinLogLevel.intValue();
    }

    public static void setMinLogLevel(int i12) {
        if (i12 == 2) {
            sMinLogLevel = Integer.valueOf(getLogTypeIndex(LEVEL_V));
            return;
        }
        if (i12 == 3) {
            sMinLogLevel = Integer.valueOf(getLogTypeIndex(LEVEL_D));
            return;
        }
        if (i12 == 4) {
            sMinLogLevel = Integer.valueOf(getLogTypeIndex(LEVEL_I));
        } else if (i12 == 5) {
            sMinLogLevel = Integer.valueOf(getLogTypeIndex(LEVEL_W));
        } else {
            if (i12 != 6) {
                return;
            }
            sMinLogLevel = Integer.valueOf(getLogTypeIndex(LEVEL_E));
        }
    }

    public static void setTLogValid(boolean z12) {
        sTLogValid = z12;
    }

    public static void v(String str, String str2, Object... objArr) {
        if (isLoggable(LEVEL_V)) {
            if (sTLogValid) {
                AdapterForTLog.logv(str, fastFormat(str2, objArr));
            } else {
                fastFormat(str2, objArr);
            }
        }
    }

    public static void w(String str, String str2, Object... objArr) {
        if (isLoggable(LEVEL_W)) {
            if (sTLogValid) {
                AdapterForTLog.logw(str, fastFormat(str2, objArr));
            } else {
                fastFormat(str2, objArr);
            }
        }
    }
}
