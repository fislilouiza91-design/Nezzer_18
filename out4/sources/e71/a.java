package e71;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, HashMap map) {
        HashMap map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1441680005")) {
            iSurgeon.surgeon$dispatch("1441680005", new Object[]{"event_export", str, map});
            return;
        }
        HashMap map3 = new HashMap(map);
        map3.put("isExceptionReport", "true");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-803912653")) {
            iSurgeon2.surgeon$dispatch("-803912653", new Object[]{"event_export", str, map3});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "343875126")) {
            map2 = (HashMap) iSurgeon3.surgeon$dispatch("343875126", new Object[]{map3});
        } else {
            map2 = new HashMap(map3);
            map2.put("ug_trackChannel", "ae_user_growth");
        }
        i.t("event_export", str, map2);
    }
}
