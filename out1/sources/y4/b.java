package y4;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AHESnapshotModel f17075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17076b;

    public b(@NotNull AHESnapshotModel aHESnapshotModel) {
        this.f17075a = aHESnapshotModel;
    }

    @NotNull
    public final AHESnapshotModel a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "170445551") ? (AHESnapshotModel) iSurgeon.surgeon$dispatch("170445551", new Object[]{this}) : this.f17075a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-525274874") ? ((Boolean) iSurgeon.surgeon$dispatch("-525274874", new Object[]{this})).booleanValue() : this.f17076b;
    }

    public final void c(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346301666")) {
            iSurgeon.surgeon$dispatch("-1346301666", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f17076b = z10;
        }
    }
}
