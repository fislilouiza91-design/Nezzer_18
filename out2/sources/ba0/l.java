package ba0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l extends a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AtomicBoolean a = new AtomicBoolean(false);

    @NotNull
    public final AtomicBoolean b;

    public l() {
        new AtomicBoolean(false);
        this.b = new AtomicBoolean(false);
    }

    @Override // ba0.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-433620900")) {
            iSurgeon.surgeon$dispatch("-433620900", new Object[]{this});
        } else {
            super.a();
            this.a.set(true);
        }
    }

    @Override // ba0.a
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "228284559")) {
            iSurgeon.surgeon$dispatch("228284559", new Object[]{this});
        } else {
            super.d();
            this.b.set(true);
        }
    }
}
