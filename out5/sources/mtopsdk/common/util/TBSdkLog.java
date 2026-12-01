package mtopsdk.common.util;

import com.taobao.tlog.adapter.AdapterForTLog;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class TBSdkLog {
    public static boolean a = true;
    public static boolean b = true;
    public static LogEnable c = LogEnable.DebugEnable;
    public static final HashMap d = new HashMap(5);
    public static volatile com.aidc.immortal.b e = null;

    public enum LogEnable {
        VerboseEnable("V"),
        DebugEnable("D"),
        InfoEnable("I"),
        WarnEnable("W"),
        ErrorEnable("E"),
        NoneEnable("L");

        private String logEnable;

        LogEnable(String str) {
            this.logEnable = str;
        }

        public String getLogEnable() {
            return this.logEnable;
        }
    }

    static {
        for (LogEnable logEnable : LogEnable.values()) {
            d.put(logEnable.getLogEnable(), logEnable);
        }
    }

    public static String a(String str, String... strArr) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            ah0.a.a("[seq:", str, "]|", sb);
        }
        for (int i = 0; i < strArr.length; i++) {
            sb.append(strArr[i]);
            if (i < strArr.length - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    public static void b(String str, String str2, String str3) {
        if (h(LogEnable.DebugEnable)) {
            if (b) {
                if (e != null) {
                    AdapterForTLog.logd(str, a(str2, str3));
                }
            } else if (a) {
                a(str2, str3);
            }
        }
    }

    public static void c(String str) {
        d("mtopsdk.RemoteConfig", null, str);
    }

    public static void d(String str, String str2, String str3) {
        if (h(LogEnable.ErrorEnable)) {
            if (!b) {
                if (a) {
                    a(str2, str3);
                }
            } else {
                com.aidc.immortal.b bVar = e;
                if (bVar != null) {
                    bVar.c(16, str, a(str2, str3), (Throwable) null);
                }
            }
        }
    }

    public static void e(String str, String str2, String str3, Throwable th) {
        if (h(LogEnable.ErrorEnable)) {
            if (!b) {
                if (a) {
                    a(str2, str3);
                }
            } else {
                com.aidc.immortal.b bVar = e;
                if (bVar != null) {
                    bVar.c(16, str, a(str2, str3), th);
                }
            }
        }
    }

    public static void f(String str) {
        g("mtopsdk.RemoteConfig", null, str);
    }

    public static void g(String str, String str2, String str3) {
        if (h(LogEnable.InfoEnable)) {
            if (b) {
                if (e != null) {
                    AdapterForTLog.logi(str, a(str2, str3));
                }
            } else if (a) {
                a(str2, str3);
            }
        }
    }

    public static boolean h(LogEnable logEnable) {
        LogEnable logEnable2;
        if (b && e != null && (logEnable2 = (LogEnable) d.get(AdapterForTLog.getLogLevel())) != null && c.ordinal() != logEnable2.ordinal()) {
            c = logEnable2;
            logEnable2.toString();
        }
        int iOrdinal = c.ordinal();
        LogEnable logEnable3 = LogEnable.InfoEnable;
        if (iOrdinal < logEnable3.ordinal()) {
            logEnable3 = c;
        }
        return logEnable.ordinal() >= logEnable3.ordinal();
    }

    public static void i(String str, String str2, String str3) {
        if (h(LogEnable.WarnEnable)) {
            if (!b) {
                if (a) {
                    a(str2, str3);
                }
            } else {
                com.aidc.immortal.b bVar = e;
                if (bVar != null) {
                    bVar.c(8, str, a(str2, str3), (Throwable) null);
                }
            }
        }
    }

    public static void j(String str, String str2, String str3, Throwable th) {
        if (h(LogEnable.WarnEnable)) {
            if (!b) {
                if (a) {
                    a(str2, str3);
                }
            } else {
                com.aidc.immortal.b bVar = e;
                if (bVar != null) {
                    bVar.c(8, str, a(str2, str3), th);
                }
            }
        }
    }
}
