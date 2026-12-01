package com.aliexpress.android.aesearch.recommend.module.waterfall;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.o;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ RcmdTabPageFragment a;

    public static final class a implements ac0.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // ac0.a
        public final void a(@Nullable AHESnapshotModel aHESnapshotModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "890758940")) {
                iSurgeon.surgeon$dispatch("890758940", new Object[]{this, aHESnapshotModel});
            }
        }
    }

    public e(RcmdTabPageFragment rcmdTabPageFragment) {
        this.a = rcmdTabPageFragment;
    }

    @Override // com.aliexpress.anc.core.container.o
    @NotNull
    public final y4.d l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-539613787") ? (y4.d) iSurgeon.surgeon$dispatch("-539613787", new Object[]{this}) : this.a.i;
    }

    @Override // com.aliexpress.anc.core.container.o
    @NotNull
    public final ac0.a o() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-95495523") ? (ac0.a) iSurgeon.surgeon$dispatch("-95495523", new Object[]{this}) : new a();
    }

    @Override // com.aliexpress.anc.core.container.o
    public final int p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1792746079")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1792746079", new Object[]{this})).intValue();
        }
        return 1;
    }

    @Override // com.aliexpress.anc.core.container.o
    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-205497612") ? ((Boolean) iSurgeon.surgeon$dispatch("-205497612", new Object[]{this})).booleanValue() : this.a.g();
    }

    @Override // com.aliexpress.anc.core.container.o
    public final boolean r(@NotNull IAncItemModel iAncItemModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765694567")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-765694567", new Object[]{this, iAncItemModel})).booleanValue();
        }
        kotlin.jvm.internal.i.f(iAncItemModel, "model");
        return this.a.Q1(iAncItemModel);
    }
}
