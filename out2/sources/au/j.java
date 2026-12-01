package au;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // au.c, au.a
    public final boolean a(Object obj, Object obj2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2098661897") ? ((Boolean) iSurgeon.surgeon$dispatch("-2098661897", new Object[]{this, obj, obj2})).booleanValue() : !super.a(obj, obj2);
    }

    @Override // au.c, au.a
    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-391854039") ? (String) iSurgeon.surgeon$dispatch("-391854039", new Object[]{this}) : "$ne";
    }
}
