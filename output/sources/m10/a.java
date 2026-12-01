package m10;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final int a(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-848148168")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-848148168", new Object[]{this, Boolean.valueOf(z12)})).intValue();
        }
        return z12 ? 94 : 50;
    }
}
