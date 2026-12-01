package kx;

import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kv1.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements AHEEngineConfig.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ l<AHEEngineConfig.c, kotlin.l> a;

    public c(l lVar) {
        this.a = lVar;
    }

    public final void a(@Nullable AHERuntimeContext aHERuntimeContext, @Nullable AHEEngineConfig.c cVar) {
        l<AHEEngineConfig.c, kotlin.l> lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-90253658")) {
            iSurgeon.surgeon$dispatch("-90253658", new Object[]{this, aHERuntimeContext, cVar});
        } else {
            if (cVar == null || (lVar = this.a) == null) {
                return;
            }
            lVar.invoke(cVar);
        }
    }

    public final void b(@Nullable AHERuntimeContext aHERuntimeContext, @Nullable AHEEngineConfig.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003577631")) {
            iSurgeon.surgeon$dispatch("1003577631", new Object[]{this, aHERuntimeContext, cVar});
        }
    }
}
