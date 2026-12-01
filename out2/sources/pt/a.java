package pt;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.snapshot.AncSnapshotManager;
import com.aliexpress.anc.core.container.vm.AbstractANCViewModel$spRepository$1;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a<T> implements g<T>, nt.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public nt.g a;

    @Override // nt.d
    @NotNull
    public final nt.g f(@NotNull String str, @NotNull AbstractANCViewModel$spRepository$1 abstractANCViewModel$spRepository$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-895237359")) {
            return (nt.g) iSurgeon.surgeon$dispatch("-895237359", new Object[]{this, str, abstractANCViewModel$spRepository$1});
        }
        i.f(str, "pageName");
        nt.g gVarA = AncSnapshotManager.a.a(str);
        this.a = gVarA;
        i.c(gVarA);
        return gVarA;
    }

    @Nullable
    public final nt.f k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "152231366")) {
            return (nt.f) iSurgeon.surgeon$dispatch("152231366", new Object[]{this});
        }
        nt.g gVar = this.a;
        if (gVar == null) {
            return null;
        }
        nt.g.a aVar = nt.g.j;
        return gVar.d();
    }

    @Nullable
    public final nt.g l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-440900346") ? (nt.g) iSurgeon.surgeon$dispatch("-440900346", new Object[]{this}) : this.a;
    }

    public final void m(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1948542121")) {
            iSurgeon.surgeon$dispatch("-1948542121", new Object[]{this, str});
            return;
        }
        nt.g gVar = this.a;
        if (gVar == null) {
            return;
        }
        gVar.j(str);
    }
}
