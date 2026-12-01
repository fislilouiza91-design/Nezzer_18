package t30;

import android.taobao.windvane.extra.uc.v;
import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.norm.ILogAdapter;
import com.aliexpress.android.globalhouyi.norm.ITrackLogAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f68849a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f68850b = false;

    public static void a(String str, Object... objArr) {
        ArrayList<ILogAdapter> arrayListJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "111901097")) {
            iSurgeon.surgeon$dispatch("111901097", new Object[]{str, objArr});
            return;
        }
        try {
            if (PopLayer.v()) {
                j(str, objArr);
            }
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !f68849a) {
                return;
            }
            Iterator<ILogAdapter> it = arrayListJ.iterator();
            while (it.hasNext()) {
                it.next().Logd(str, objArr);
            }
        } catch (Throwable th2) {
            b("log.error.e=" + th2.toString() + th2.getMessage());
            j.b("PopLayerLog_Logd_error", th2);
        }
    }

    public static void b(String str) {
        ArrayList<ILogAdapter> arrayListJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1958063911")) {
            iSurgeon.surgeon$dispatch("1958063911", new Object[]{str});
            return;
        }
        try {
            PopLayer.v();
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !f68849a) {
                return;
            }
            Iterator<ILogAdapter> it = arrayListJ.iterator();
            while (it.hasNext()) {
                it.next().Loge(str, new Object[0]);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("PopLayerLog", th2);
        }
    }

    public static void c(String str, Object... objArr) {
        ArrayList<ILogAdapter> arrayListJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1823759190")) {
            iSurgeon.surgeon$dispatch("-1823759190", new Object[]{str, objArr});
            return;
        }
        try {
            if (PopLayer.v()) {
                j(str, objArr);
            }
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !f68849a) {
                return;
            }
            Iterator<ILogAdapter> it = arrayListJ.iterator();
            while (it.hasNext()) {
                it.next().Loge(str, objArr);
            }
        } catch (Throwable th2) {
            b("log.error.e=" + th2.toString() + th2.getMessage());
            j.b("PopLayerLog_Loge_error", th2);
        }
    }

    public static void d(String str, String str2, String str3) {
        ArrayList<ILogAdapter> arrayListJ;
        String str4;
        String str5;
        String str6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1854392116")) {
            iSurgeon.surgeon$dispatch("1854392116", new Object[]{str, str2, "", str3});
            return;
        }
        try {
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !f68850b) {
                return;
            }
            for (ILogAdapter iLogAdapter : arrayListJ) {
                if ((iLogAdapter instanceof ITrackLogAdapter) && f68850b) {
                    str4 = str;
                    str5 = str2;
                    str6 = str3;
                    ((ITrackLogAdapter) iLogAdapter).Loge(true, str4, str5, "", str6);
                } else {
                    str4 = str;
                    str5 = str2;
                    str6 = str3;
                }
                str = str4;
                str2 = str5;
                str3 = str6;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            j.b("LogeTagTrack", th2);
        }
    }

    public static void e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902249120")) {
            iSurgeon.surgeon$dispatch("1902249120", new Object[]{str, "", str2});
        } else {
            d("Common", str, str2);
        }
    }

    public static void f(String str, Object... objArr) {
        ArrayList<ILogAdapter> arrayListJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-976465746")) {
            iSurgeon.surgeon$dispatch("-976465746", new Object[]{str, objArr});
            return;
        }
        try {
            if (PopLayer.v()) {
                j(str, objArr);
            }
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !f68849a) {
                return;
            }
            Iterator<ILogAdapter> it = arrayListJ.iterator();
            while (it.hasNext()) {
                it.next().Logi(str, objArr);
            }
        } catch (Throwable th2) {
            b("log.error.e=" + th2.toString() + th2.getMessage());
            j.b("PopLayerLog_Logi_error", th2);
        }
    }

    public static void g(String str, String str2, String str3, Object... objArr) {
        ArrayList<ILogAdapter> arrayListJ;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "294726413")) {
            iSurgeon.surgeon$dispatch("294726413", new Object[]{str, str2, str3, objArr});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-786158463")) {
            iSurgeon2.surgeon$dispatch("-786158463", new Object[]{"Common", str, str2, str3, objArr});
            return;
        }
        try {
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !f68850b) {
                return;
            }
            for (ILogAdapter iLogAdapter : arrayListJ) {
                if ((iLogAdapter instanceof ITrackLogAdapter) && f68850b) {
                    ((ITrackLogAdapter) iLogAdapter).Logi(true, "Common", str, str2, str3, objArr);
                }
            }
        } catch (Throwable th2) {
            b("log.error.e=" + th2.toString() + th2.getMessage());
            j.b("PopLayerLog_LogiTagTrack_error", th2);
        }
    }

    public static void h(String str, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "384085858")) {
            iSurgeon.surgeon$dispatch("384085858", new Object[]{str, th2});
        } else {
            i(false, str, th2);
            j.a("PopLayerLog", str, th2);
        }
    }

    public static void i(boolean z12, String str, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755396864")) {
            iSurgeon.surgeon$dispatch("-755396864", new Object[]{Boolean.valueOf(z12), str, th2});
            return;
        }
        if (z12) {
            StringBuilder sbB = v.b(str, "\nstack:");
            sbB.append(Log.getStackTraceString(th2));
            d("Exception", "", sbB.toString());
        } else {
            StringBuilder sbB2 = v.b(str, "\nstack:");
            sbB2.append(Log.getStackTraceString(th2));
            b(sbB2.toString());
        }
    }

    public static String j(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220073344")) {
            return (String) iSurgeon.surgeon$dispatch("220073344", new Object[]{str, objArr});
        }
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(PopLayer.l());
        sb2.append(",");
        sb2.append(Thread.currentThread().getName());
        sb2.append("] ");
        if (objArr == null || objArr.length == 0) {
            sb2.append(str);
        } else if (str == null || str.isEmpty() || !str.contains("%")) {
            sb2.append(str);
            for (Object obj : objArr) {
                sb2.append(" ");
                sb2.append(obj);
            }
        } else {
            try {
                str = String.format(str, objArr);
            } catch (Throwable th2) {
                th2.printStackTrace();
                j.b("PopLayerLog_format_error", th2);
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    public static void k(String str, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "297644549")) {
            iSurgeon.surgeon$dispatch("297644549", new Object[]{str, th2});
            return;
        }
        try {
            if (PopLayer.v()) {
                j(str + "\nstack:" + Log.getStackTraceString(th2), new Object[0]);
            }
        } catch (Throwable th3) {
            b("log.error.e=" + th3.toString() + th3.getMessage());
            j.b("PopLayerLog_printTrace_error", th2);
        }
    }
}
