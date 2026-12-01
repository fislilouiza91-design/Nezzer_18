package sn0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class l implements a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // sn0.a
    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1293540961")) {
            iSurgeon.surgeon$dispatch("-1293540961", new Object[]{this, str});
        }
    }
}
