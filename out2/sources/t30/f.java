package t30;

import android.taobao.windvane.extra.uc.v;
import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyi.norm.ILogAdapter;
import com.aliexpress.android.globalhouyi.norm.ITrackLogAdapter;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean a = false;
    public static boolean b = false;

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
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !a) {
                return;
            }
            Iterator<ILogAdapter> it = arrayListJ.iterator();
            while (it.hasNext()) {
                it.next().Logd(str, objArr);
            }
        } catch (Throwable th) {
            b("log.error.e=" + th.toString() + th.getMessage());
            j.b("PopLayerLog_Logd_error", th);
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
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !a) {
                return;
            }
            Iterator<ILogAdapter> it = arrayListJ.iterator();
            while (it.hasNext()) {
                it.next().Loge(str, new Object[0]);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            j.b("PopLayerLog", th);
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
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !a) {
                return;
            }
            Iterator<ILogAdapter> it = arrayListJ.iterator();
            while (it.hasNext()) {
                it.next().Loge(str, objArr);
            }
        } catch (Throwable th) {
            b("log.error.e=" + th.toString() + th.getMessage());
            j.b("PopLayerLog_Loge_error", th);
        }
    }

    public static void d(String str, String str2, String str3) {
        ArrayList<ILogAdapter> arrayListJ;
        String str4;
        String str5;
        String str6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1854392116")) {
            iSurgeon.surgeon$dispatch("1854392116", new Object[]{str, str2, InitSecurityBridge.BLANK_STRING, str3});
            return;
        }
        try {
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !b) {
                return;
            }
            for (ILogAdapter iLogAdapter : arrayListJ) {
                if ((iLogAdapter instanceof ITrackLogAdapter) && b) {
                    str4 = str;
                    str5 = str2;
                    str6 = str3;
                    ((ITrackLogAdapter) iLogAdapter).Loge(true, str4, str5, InitSecurityBridge.BLANK_STRING, str6);
                } else {
                    str4 = str;
                    str5 = str2;
                    str6 = str3;
                }
                str = str4;
                str2 = str5;
                str3 = str6;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            j.b("LogeTagTrack", th);
        }
    }

    public static void e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902249120")) {
            iSurgeon.surgeon$dispatch("1902249120", new Object[]{str, InitSecurityBridge.BLANK_STRING, str2});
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
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !a) {
                return;
            }
            Iterator<ILogAdapter> it = arrayListJ.iterator();
            while (it.hasNext()) {
                it.next().Logi(str, objArr);
            }
        } catch (Throwable th) {
            b("log.error.e=" + th.toString() + th.getMessage());
            j.b("PopLayerLog_Logi_error", th);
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
            if (PopLayer.m() == null || (arrayListJ = PopLayer.m().j()) == null || arrayListJ.isEmpty() || !b) {
                return;
            }
            for (ILogAdapter iLogAdapter : arrayListJ) {
                if ((iLogAdapter instanceof ITrackLogAdapter) && b) {
                    ((ITrackLogAdapter) iLogAdapter).Logi(true, "Common", str, str2, str3, objArr);
                }
            }
        } catch (Throwable th) {
            b("log.error.e=" + th.toString() + th.getMessage());
            j.b("PopLayerLog_LogiTagTrack_error", th);
        }
    }

    public static void h(String str, Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "384085858")) {
            iSurgeon.surgeon$dispatch("384085858", new Object[]{str, th});
        } else {
            i(false, str, th);
            j.a("PopLayerLog", str, th);
        }
    }

    public static void i(boolean z, String str, Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-755396864")) {
            iSurgeon.surgeon$dispatch("-755396864", new Object[]{Boolean.valueOf(z), str, th});
            return;
        }
        if (z) {
            StringBuilder sbB = v.b(str, "\nstack:");
            sbB.append(Log.getStackTraceString(th));
            d("Exception", InitSecurityBridge.BLANK_STRING, sbB.toString());
        } else {
            StringBuilder sbB2 = v.b(str, "\nstack:");
            sbB2.append(Log.getStackTraceString(th));
            b(sbB2.toString());
        }
    }

    public static String j(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "220073344")) {
            return (String) iSurgeon.surgeon$dispatch("220073344", new Object[]{str, objArr});
        }
        StringBuilder sb = new StringBuilder("[");
        sb.append(PopLayer.l());
        sb.append(",");
        sb.append(Thread.currentThread().getName());
        sb.append("] ");
        if (objArr == null || objArr.length == 0) {
            sb.append(str);
        } else if (str == null || str.isEmpty() || !str.contains("%")) {
            sb.append(str);
            for (Object obj : objArr) {
                sb.append(" ");
                sb.append(obj);
            }
        } else {
            try {
                str = String.format(str, objArr);
            } catch (Throwable th) {
                th.printStackTrace();
                j.b("PopLayerLog_format_error", th);
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public static void k(String str, Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "297644549")) {
            iSurgeon.surgeon$dispatch("297644549", new Object[]{str, th});
            return;
        }
        try {
            if (PopLayer.v()) {
                j(str + "\nstack:" + Log.getStackTraceString(th), new Object[0]);
            }
        } catch (Throwable th2) {
            b("log.error.e=" + th2.toString() + th2.getMessage());
            j.b("PopLayerLog_printTrace_error", th);
        }
    }
}
