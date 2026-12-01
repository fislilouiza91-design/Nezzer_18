package ca;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class d extends f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public final boolean checkLogin() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2050147683")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2050147683", new Object[]{this})).booleanValue();
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, com.alibaba.aliexpress.gundam.ocean.netscene.e
    public final boolean isNeedAddMteeHeader() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1497681287") ? ((Boolean) iSurgeon.surgeon$dispatch("-1497681287", new Object[]{this})).booleanValue() : true ^ za.b.f75291a.p();
    }
}
