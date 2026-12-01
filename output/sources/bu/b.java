package bu;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "707872013") ? (String) iSurgeon.surgeon$dispatch("707872013", new Object[]{str}) : "UTABTest.".concat(str);
    }

    public static boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "756984083")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("756984083", new Object[0])).booleanValue();
        }
        return false;
    }

    public static void c(String str, String str2, String str3, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977461024")) {
            iSurgeon.surgeon$dispatch("977461024", new Object[]{str, str2, str3, th2});
            return;
        }
        if (TextUtils.equals(str, "V")) {
            if (b()) {
                a(str2);
                return;
            } else {
                if (AdapterForTLog.isValid()) {
                    AdapterForTLog.logv(a(str2), str3);
                    return;
                }
                return;
            }
        }
        if (TextUtils.equals(str, "D")) {
            if (b()) {
                a(str2);
                return;
            } else {
                if (AdapterForTLog.isValid()) {
                    AdapterForTLog.logd(a(str2), str3);
                    return;
                }
                return;
            }
        }
        if (TextUtils.equals(str, "I")) {
            if (b()) {
                a(str2);
                return;
            } else {
                if (AdapterForTLog.isValid()) {
                    AdapterForTLog.logi(a(str2), str3);
                    return;
                }
                return;
            }
        }
        if (TextUtils.equals(str, "W")) {
            if (b()) {
                a(str2);
                return;
            } else {
                if (AdapterForTLog.isValid()) {
                    AdapterForTLog.logw(a(str2), str3, th2);
                    return;
                }
                return;
            }
        }
        if (TextUtils.equals(str, "E")) {
            if (b()) {
                a(str2);
            } else if (AdapterForTLog.isValid()) {
                AdapterForTLog.loge(a(str2), str3, th2);
            }
        }
    }

    public static void d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1265393827")) {
            iSurgeon.surgeon$dispatch("1265393827", new Object[]{str, str2});
        } else {
            c("D", str, str2, null);
        }
    }

    public static void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1884429180")) {
            iSurgeon.surgeon$dispatch("-1884429180", new Object[]{"TrackMtopMonitor", str});
        } else {
            c("D", "TrackMtopMonitor", str, null);
        }
    }

    public static void f(String str, String str2, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333248589")) {
            iSurgeon.surgeon$dispatch("-333248589", new Object[]{str, str2, th2});
        } else {
            c("E", str, str2, th2);
        }
    }

    public static void g(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1029357264")) {
            iSurgeon.surgeon$dispatch("-1029357264", new Object[]{str, str2});
        } else {
            c("W", str, str2, null);
        }
    }

    public static void h(String str, String str2, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "141054149")) {
            iSurgeon.surgeon$dispatch("141054149", new Object[]{str, str2, th2});
        } else {
            c("W", str, str2, th2);
        }
    }

    public static void i(String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1296304706")) {
            iSurgeon.surgeon$dispatch("-1296304706", new Object[]{"DefaultVariation", str, exc});
        } else {
            c("W", "DefaultVariation", str, exc);
        }
    }
}
