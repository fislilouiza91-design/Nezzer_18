package er;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends dr.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // dr.d
    @NotNull
    public final String getRenderType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1828350246") ? (String) iSurgeon.surgeon$dispatch("-1828350246", new Object[]{this}) : "csr";
    }
}
