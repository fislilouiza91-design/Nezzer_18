package t30;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-130743769")) {
            return;
        }
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int i = 0;
        for (int i2 = 0; i2 < stackTrace.length && i < 5; i2++) {
            String className = stackTrace[i2].getClassName();
            if (!className.contains("SPWriteLogger") && !className.contains("java.lang.Thread") && !className.contains("dalvik.system.VMStack")) {
                stackTrace[i2].getClassName().substring(stackTrace[i2].getClassName().lastIndexOf(46) + 1);
                stackTrace[i2].getMethodName();
                stackTrace[i2].getLineNumber();
                i++;
            }
        }
    }

    public static void b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157785158")) {
            return;
        }
        if (str == null) {
            return;
        }
        if (str.startsWith("global_one_day_count_")) {
            str.substring(21);
            return;
        }
        if (str.startsWith("global_one_day_timestamp_")) {
            str.substring(25);
            return;
        }
        if (str.startsWith("lastPageLayerPopShowTime_")) {
            str.substring(25);
            return;
        }
        if ("per_day_uuid_list".equals(str)) {
            return;
        }
        if ((!str.endsWith("_count") || str.startsWith("global_one_day_count")) && str.endsWith("_timestamp") && !str.startsWith("global_one_day_timestamp")) {
            str.startsWith("lastPageLayer");
        }
    }

    public static boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1872413785") ? ((Boolean) iSurgeon.surgeon$dispatch("-1872413785", new Object[0])).booleanValue() : PopLayer.v();
    }

    public static void d(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58726404")) {
            iSurgeon.surgeon$dispatch("-58726404", new Object[]{str, str2});
        } else if (c()) {
            if (str2 != null && str2.length() > 200) {
                str2.substring(0, 200);
            }
            a();
        }
    }

    public static void e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1189908414")) {
            iSurgeon.surgeon$dispatch("1189908414", new Object[]{"increment_enable", Boolean.valueOf(z)});
        } else if (c()) {
            b("increment_enable");
            a();
        }
    }

    public static void f(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1558697760")) {
            iSurgeon.surgeon$dispatch("-1558697760", new Object[]{str, Long.valueOf(j)});
        } else if (c()) {
            b(str);
            a();
        }
    }

    public static void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768482075")) {
            iSurgeon.surgeon$dispatch("-1768482075", new Object[0]);
        } else if (c()) {
            a();
        }
    }

    public static void h(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1945031594")) {
            iSurgeon.surgeon$dispatch("-1945031594", new Object[]{str, Integer.valueOf(i)});
        } else if (c()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "265343082")) {
            }
            a();
        }
    }

    public static void i(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-476161509")) {
            iSurgeon.surgeon$dispatch("-476161509", new Object[]{str, str2});
        } else if (c()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1316050761")) {
            }
            a();
        }
    }

    public static void j(String str, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486352810")) {
            iSurgeon.surgeon$dispatch("-486352810", new Object[]{str, bool});
        } else if (c()) {
            a();
        }
    }

    public static void k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "216508700")) {
            iSurgeon.surgeon$dispatch("216508700", new Object[]{str});
        } else if (c()) {
            b(str);
            a();
        }
    }

    public static void l(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1521788857")) {
            iSurgeon.surgeon$dispatch("1521788857", new Object[]{str, str2});
            return;
        }
        if (c()) {
            if (str2 != null && str2.length() > 200) {
                str2.substring(0, 200);
            }
            b(str);
            a();
        }
    }

    public static void m(int i, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-753522346")) {
            iSurgeon.surgeon$dispatch("-753522346", new Object[]{str, Integer.valueOf(i)});
        } else if (c()) {
            b(str);
            a();
        }
    }
}
