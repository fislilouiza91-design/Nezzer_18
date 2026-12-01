package ha0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static a a(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1764350287")) {
            return (a) iSurgeon.surgeon$dispatch("-1764350287", new Object[]{bVar});
        }
        if (bVar instanceof ka0.d) {
            return new ka0.c();
        }
        return null;
    }
}
