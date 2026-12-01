package p4;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1661656076")) {
            iSurgeon.surgeon$dispatch("1661656076", new Object[]{this, str});
        }
    }
}
