package tm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(String str, Exception exc) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "647834593")) {
            iSurgeon.surgeon$dispatch("647834593", new Object[]{str, exc});
        } else {
            exc.getMessage();
        }
    }

    public static void b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1579145781")) {
            iSurgeon.surgeon$dispatch("-1579145781", new Object[]{str, str2});
        }
    }
}
