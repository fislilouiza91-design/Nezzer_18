package ip1;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends a<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // ip1.a
    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "759591999")) {
            return ((Integer) iSurgeon.surgeon$dispatch("759591999", new Object[]{this})).intValue();
        }
        return 4;
    }

    @Override // ip1.a
    public final int e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1290764699")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1290764699", new Object[]{this})).intValue();
        }
        return 4;
    }

    public final void f(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040327533")) {
        } else {
            this.f56522a.put("imgUrl", str);
        }
    }

    public final b g(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1535097446")) {
            return (b) iSurgeon.surgeon$dispatch("-1535097446", new Object[]{this, str});
        }
        this.f56522a.put("txt", str);
        return this;
    }
}
