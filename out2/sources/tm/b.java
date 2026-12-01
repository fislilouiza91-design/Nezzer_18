package tm;

import androidx.appcompat.view.menu.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386820126")) {
            iSurgeon.surgeon$dispatch("-1386820126", new Object[]{str, map});
        } else {
            b(str, map);
        }
    }

    public static void b(String str, HashMap map) {
        HashMap map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "266377624")) {
            iSurgeon.surgeon$dispatch("266377624", new Object[]{InitSecurityBridge.BLANK_STRING, str, map});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1395444239")) {
            map2 = (HashMap) iSurgeon2.surgeon$dispatch("-1395444239", new Object[]{map});
        } else {
            HashMap map3 = new HashMap(map);
            map3.put("ug_trackChannel", "ae_user_growth");
            map2 = map3;
        }
        i.t(InitSecurityBridge.BLANK_STRING, str, map2);
    }

    public static void c(String str, Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-745148934")) {
            iSurgeon.surgeon$dispatch("-745148934", new Object[]{str, th});
            return;
        }
        HashMap map = new HashMap();
        c.c(th, new StringBuilder(), InitSecurityBridge.BLANK_STRING, map, "errorMsg");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "622116608")) {
            iSurgeon2.surgeon$dispatch("622116608", new Object[]{InitSecurityBridge.BLANK_STRING, str, map});
            return;
        }
        HashMap map2 = new HashMap(map);
        map2.put("isExceptionReport", "true");
        b(str, map2);
    }
}
