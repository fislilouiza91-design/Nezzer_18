package dp0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class k extends sj.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // sj.a
    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-149918040")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-149918040", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // sj.a
    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-868897871")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-868897871", new Object[]{this})).booleanValue();
        }
        return true;
    }
}
