package ne1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class h extends oe1.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // oe1.b
    public int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1046120407")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1046120407", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // oe1.b
    public boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1878071218")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1878071218", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
