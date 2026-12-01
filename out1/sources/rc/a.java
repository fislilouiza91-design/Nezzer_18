package rc;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, String str2, String str3, String str4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958768599")) {
            iSurgeon.surgeon$dispatch("-1958768599", new Object[]{str, str2, str3, str4});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("apiName", str);
            map.put("apiVersion", str2);
            map.put("mtopApiName", str3);
            map.put("mtopApiVer", str4);
            i.u("CosmosApiMapping", map);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
