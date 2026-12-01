package g20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "111981626")) {
            iSurgeon.surgeon$dispatch("111981626", new Object[]{"linkx", str, objArr});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.b("linkx", str, objArr);
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-510303214")) {
            iSurgeon.surgeon$dispatch("-510303214", new Object[]{str, str2, objArr});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.c(str, str2, objArr);
        }
    }
}
