package com.aliexpress.android.aesearch.recommend.module.waterfall;

import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends com.aliexpress.android.aesearch.common.floor.product.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @Nullable
    public final RcmdTabPageFragment e;

    @Nullable
    public final ez.e f;

    @NotNull
    public final RcmdTabPageFragment$registerDelegate$delegate$1 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@Nullable x0 x0Var, @NotNull String str, @NotNull String str2, @Nullable RcmdTabPageFragment rcmdTabPageFragment, @Nullable ez.e eVar, @NotNull RcmdTabPageFragment$registerDelegate$delegate$1 rcmdTabPageFragment$registerDelegate$delegate$1) {
        super(x0Var);
        kotlin.jvm.internal.i.f(str, "spmB");
        kotlin.jvm.internal.i.f(str2, "pageName");
        this.c = str;
        this.d = str2;
        this.e = rcmdTabPageFragment;
        this.f = eVar;
        this.g = rcmdTabPageFragment$registerDelegate$delegate$1;
    }

    @Override // com.aliexpress.android.aesearch.common.floor.product.b
    @NotNull
    public final ANCHolder<com.aliexpress.android.aesearch.common.floor.product.d> s(@NotNull FrameLayout frameLayout, @Nullable RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1519281196") ? (ANCHolder) iSurgeon.surgeon$dispatch("1519281196", new Object[]{this, frameLayout, recyclerView}) : new RcmdItemAHEFloorHolder(frameLayout, u(), recyclerView, t(), this.c, this.d, this.e, this.f, this.g);
    }
}
