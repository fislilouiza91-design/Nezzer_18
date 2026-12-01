package kb0;

import android.text.TextUtils;
import androidx.appcompat.widget.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static boolean a = false;
    public static boolean b = false;
    public static boolean c = true;
    public static boolean d = false;

    static {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "77839339")) {
            iSurgeon.surgeon$dispatch("77839339", new Object[0]);
        } else {
            String strN = ib0.a.c().n("affiliateParameter", InitSecurityBridge.BLANK_STRING);
            HashMap mapB = k.b("affi_params", strN);
            if (d) {
                mapB.put("affi_ug_new", "1");
            }
            HashMap map = ke.i.e;
            if (map == null) {
                map = new HashMap();
            }
            map.putAll(mapB);
            ke.i.J(map);
            b(strN);
        }
        zg0.a.c("cross_track_switch", new i.a());
    }

    public static boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-146973002") ? ((Boolean) iSurgeon.surgeon$dispatch("-146973002", new Object[0])).booleanValue() : c;
    }

    public static synchronized void b(String str) {
        String[] strArrSplit;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "534530950")) {
            iSurgeon.surgeon$dispatch("534530950", new Object[]{str});
            return;
        }
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split("\\|")) != null && strArrSplit.length >= 3) {
            if ("0".equals(strArrSplit[2])) {
                a = false;
            } else if ("1".equals(strArrSplit[2])) {
                a = true;
            }
        }
    }

    public static synchronized void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1524316431")) {
            iSurgeon.surgeon$dispatch("1524316431", new Object[0]);
        } else {
            a = b;
        }
    }

    public static synchronized void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-269369263")) {
            iSurgeon.surgeon$dispatch("-269369263", new Object[]{str});
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            ib0.a.c().A("affiliateParameter", str);
            d = true;
            if (!TextUtils.isEmpty(ib0.a.c().n("outside_original_url", InitSecurityBridge.BLANK_STRING))) {
                ib0.a.c().B("outside_original_url");
            }
            HashMap map = new HashMap();
            map.put("affi_params", str);
            if (d) {
                map.put("affi_ug_new", "1");
            }
            HashMap map2 = ke.i.e;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map2.putAll(map);
            ke.i.J(map2);
            b(str);
        }
    }

    public static void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768094419")) {
            iSurgeon.surgeon$dispatch("-1768094419", new Object[]{str, null});
        } else if (a) {
            d61.e.b().b(new d(str));
        }
    }

    public static synchronized void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "920526643")) {
            iSurgeon.surgeon$dispatch("920526643", new Object[0]);
        } else {
            b = a;
            a = false;
        }
    }
}
