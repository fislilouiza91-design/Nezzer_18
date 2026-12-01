package o4;

import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // o4.g
    public final Object b(@Nullable p4.c cVar, AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1053579124")) {
            return iSurgeon.surgeon$dispatch("1053579124", new Object[]{this, cVar, aHERuntimeContext});
        }
        if (aHERuntimeContext == null || aHERuntimeContext.b0() == null || aHERuntimeContext.T() == null || aHERuntimeContext.t() == null) {
            return null;
        }
        return this;
    }
}
