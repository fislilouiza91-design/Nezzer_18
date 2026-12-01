package com.aliexpress.android.aehome.page;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w implements com.aliexpress.anc.core.container.o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ NewHomeFragment a;

    public static final class a implements ac0.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // ac0.a
        public final void a(@Nullable AHESnapshotModel aHESnapshotModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2055218117")) {
                iSurgeon.surgeon$dispatch("-2055218117", new Object[]{this, aHESnapshotModel});
            }
        }
    }

    public w(NewHomeFragment newHomeFragment) {
        this.a = newHomeFragment;
    }

    @Override // com.aliexpress.anc.core.container.o
    @NotNull
    public final y4.d l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1743023962") ? (y4.d) iSurgeon.surgeon$dispatch("-1743023962", new Object[]{this}) : this.a.s;
    }

    @Override // com.aliexpress.anc.core.container.o
    @NotNull
    public final ac0.a o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1282204382") ? (ac0.a) iSurgeon.surgeon$dispatch("1282204382", new Object[]{this}) : new a();
    }

    @Override // com.aliexpress.anc.core.container.o
    public final int p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252527904")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1252527904", new Object[]{this})).intValue();
        }
        return 1;
    }

    @Override // com.aliexpress.anc.core.container.o
    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1469000267")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1469000267", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // com.aliexpress.anc.core.container.o
    public final boolean r(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1745768102")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1745768102", new Object[]{this, iAncItemModel})).booleanValue();
        }
        kotlin.jvm.internal.i.f(iAncItemModel, "model");
        return true;
    }
}
