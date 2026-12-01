package mtopsdk.common.util;

import com.taobao.tlog.adapter.AdapterForTLog;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class TBSdkLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f62161a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f62162b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static LogEnable f62163c = LogEnable.DebugEnable;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f62164d = new HashMap(5);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile com.aidc.immortal.b f62165e = null;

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
            f62164d.put(logEnable.getLogEnable(), logEnable);
        }
    }

    public static String a(String str, String... strArr) {
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            ah0.a.a("[seq:", str, "]|", sb2);
        }
        for (int i12 = 0; i12 < strArr.length; i12++) {
            sb2.append(strArr[i12]);
            if (i12 < strArr.length - 1) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    public static void b(String str, String str2, String str3) {
        if (h(LogEnable.DebugEnable)) {
            if (f62162b) {
                if (f62165e != null) {
                    AdapterForTLog.logd(str, a(str2, str3));
                }
            } else if (f62161a) {
                a(str2, str3);
            }
        }
    }

    public static void c(String str) {
        d("mtopsdk.RemoteConfig", null, str);
    }

    public static void d(String str, String str2, String str3) {
        if (h(LogEnable.ErrorEnable)) {
            if (!f62162b) {
                if (f62161a) {
                    a(str2, str3);
                }
            } else {
                com.aidc.immortal.b bVar = f62165e;
                if (bVar != null) {
                    bVar.c(16, str, a(str2, str3), null);
                }
            }
        }
    }

    public static void e(String str, String str2, String str3, Throwable th2) {
        if (h(LogEnable.ErrorEnable)) {
            if (!f62162b) {
                if (f62161a) {
                    a(str2, str3);
                }
            } else {
                com.aidc.immortal.b bVar = f62165e;
                if (bVar != null) {
                    bVar.c(16, str, a(str2, str3), th2);
                }
            }
        }
    }

    public static void f(String str) {
        g("mtopsdk.RemoteConfig", null, str);
    }

    public static void g(String str, String str2, String str3) {
        if (h(LogEnable.InfoEnable)) {
            if (f62162b) {
                if (f62165e != null) {
                    AdapterForTLog.logi(str, a(str2, str3));
                }
            } else if (f62161a) {
                a(str2, str3);
            }
        }
    }

    public static boolean h(LogEnable logEnable) {
        LogEnable logEnable2;
        if (f62162b && f62165e != null && (logEnable2 = (LogEnable) f62164d.get(AdapterForTLog.getLogLevel())) != null && f62163c.ordinal() != logEnable2.ordinal()) {
            f62163c = logEnable2;
            logEnable2.toString();
        }
        int iOrdinal = f62163c.ordinal();
        LogEnable logEnable3 = LogEnable.InfoEnable;
        if (iOrdinal < logEnable3.ordinal()) {
            logEnable3 = f62163c;
        }
        return logEnable.ordinal() >= logEnable3.ordinal();
    }

    public static void i(String str, String str2, String str3) {
        if (h(LogEnable.WarnEnable)) {
            if (!f62162b) {
                if (f62161a) {
                    a(str2, str3);
                }
            } else {
                com.aidc.immortal.b bVar = f62165e;
                if (bVar != null) {
                    bVar.c(8, str, a(str2, str3), null);
                }
            }
        }
    }

    public static void j(String str, String str2, String str3, Throwable th2) {
        if (h(LogEnable.WarnEnable)) {
            if (!f62162b) {
                if (f62161a) {
                    a(str2, str3);
                }
            } else {
                com.aidc.immortal.b bVar = f62165e;
                if (bVar != null) {
                    bVar.c(8, str, a(str2, str3), th2);
                }
            }
        }
    }
}
