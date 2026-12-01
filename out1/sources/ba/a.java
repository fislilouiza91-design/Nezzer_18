package ba;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public ca.e f4504a;

    @Nullable
    public final b<?, ?> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1421524134") ? (b) iSurgeon.surgeon$dispatch("-1421524134", new Object[]{this}) : this.f4504a;
    }

    public final void b(@Nullable ca.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-707443424")) {
            iSurgeon.surgeon$dispatch("-707443424", new Object[]{this, eVar});
        } else {
            this.f4504a = eVar;
        }
    }
}
