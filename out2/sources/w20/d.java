package w20;

import com.alibaba.android.umbrella.link.UMLinkLogInterface;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.link.export.UMTagKey;
import com.alibaba.android.umbrella.link.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final UMLinkLogInterface a = ai.c.a();
    public static final HashMap b;

    static {
        HashMap map = new HashMap(1);
        HashMap map2 = new HashMap(1);
        b = map2;
        map.put(UMTagKey.TAG_1, "ultron_container");
        map2.put(UMDimKey.TAG_1, "ultron_container");
    }

    public static void a(t20.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-750687968")) {
            iSurgeon.surgeon$dispatch("-750687968", new Object[]{aVar});
        } else {
            if (aVar == null) {
                return;
            }
            try {
                a.logInfo(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "ultron_parse", (l) null, b, (bi.a) null);
            } catch (Throwable unused) {
            }
        }
    }
}
