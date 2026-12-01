package dm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1806192972")) {
            iSurgeon.surgeon$dispatch("-1806192972", new Object[]{str, th2});
            return;
        }
        HashMap map = new HashMap();
        if (th2 != null) {
            androidx.appcompat.view.menu.c.c(th2, new StringBuilder(), "", map, "errorMsg");
        }
        aj1.j.g(str, map);
    }
}
