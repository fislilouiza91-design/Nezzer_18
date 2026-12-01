package k8;

import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements AHEEngineConfig.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.hybridengine.AHEEngineConfig.d
    public final void a(@Nullable AHERuntimeContext aHERuntimeContext, @Nullable AHEEngineConfig.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "925914156")) {
            iSurgeon.surgeon$dispatch("925914156", new Object[]{this, aHERuntimeContext, cVar});
        }
    }

    @Override // com.ahe.android.hybridengine.AHEEngineConfig.d
    public final void b(@Nullable AHERuntimeContext aHERuntimeContext, @Nullable AHEEngineConfig.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1565544999")) {
            iSurgeon.surgeon$dispatch("-1565544999", new Object[]{this, aHERuntimeContext, cVar});
        }
    }
}
