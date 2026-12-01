package b5;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ub0.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d.d f4471a;

    public static void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331942569")) {
            iSurgeon.surgeon$dispatch("1331942569", new Object[]{str});
        } else {
            c("AHE", "AHE", str);
        }
    }

    public static void b(String str, String str2) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2108833900")) {
            iSurgeon.surgeon$dispatch("-2108833900", new Object[]{str, "renderTemplate", null, null, str2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1224438408")) {
            string = (String) iSurgeon2.surgeon$dispatch("1224438408", new Object[]{str, "renderTemplate", null, null, str2});
        } else {
            StringBuilder sbA = androidx.appcompat.view.a.a("[", str, "]:renderTemplate|");
            JSONObject jSONObject = new JSONObject();
            if (str2 != null) {
                jSONObject.put("error", (Object) str2);
            }
            sbA.append(jSONObject.toJSONString());
            string = sbA.toString();
        }
        c("AHE", "AHE", string);
    }

    public static void c(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-550000323")) {
            iSurgeon.surgeon$dispatch("-550000323", new Object[]{str, str2, str3});
        }
    }

    public static void d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "317457849")) {
            iSurgeon.surgeon$dispatch("317457849", new Object[]{"AHE", "AHE", str});
        }
    }

    public static void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1769652005")) {
            iSurgeon.surgeon$dispatch("1769652005", new Object[]{str});
        } else {
            d(str);
        }
    }

    public static void f(d.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298397139")) {
            iSurgeon.surgeon$dispatch("-298397139", new Object[]{dVar});
        } else {
            f4471a = dVar;
        }
    }
}
