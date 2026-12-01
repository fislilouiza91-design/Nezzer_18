package w20;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1398903224")) {
            iSurgeon.surgeon$dispatch("-1398903224", new Object[0]);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1474044158")) {
            iSurgeon2.surgeon$dispatch("-1474044158", new Object[]{InitSecurityBridge.BLANK_STRING, Boolean.TRUE});
        }
    }

    public static void b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1848666606")) {
            iSurgeon.surgeon$dispatch("-1848666606", new Object[]{str});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1474044158")) {
            iSurgeon2.surgeon$dispatch("-1474044158", new Object[]{str, Boolean.FALSE});
        }
    }

    public static void c(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "799359938")) {
            iSurgeon.surgeon$dispatch("799359938", new Object[]{obj});
        }
    }
}
