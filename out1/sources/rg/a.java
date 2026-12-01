package rg;

import aj1.j;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903456115")) {
            iSurgeon.surgeon$dispatch("903456115", new Object[]{str, th2});
            return;
        }
        if (str != null) {
            try {
                HashMap map = new HashMap();
                map.put("info", str);
                map.put("errorInfo", th2.getMessage());
                j.f("Page_Push", "XFWException", map);
                sf.a.b("push_flow_", "reportException: " + str + ", " + th2.getMessage());
            } catch (Exception unused) {
                sf.a.a("push_flow_", "reportException self exception");
            }
        }
    }
}
