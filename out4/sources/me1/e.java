package me1;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class e extends oe1.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // oe1.b
    public int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-835964040")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-835964040", new Object[]{this})).intValue();
        }
        return 0;
    }

    @Override // oe1.b
    public boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1695670097")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1695670097", new Object[]{this})).booleanValue();
        }
        return false;
    }
}
