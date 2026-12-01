package com.aliexpress.android.aesearch.srp.share;

import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends com.aliexpress.android.aesearch.srp.module.waterfall.product.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    @NotNull
    public final SearchListCoordinator$buildItemDelegate$delegate$1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@Nullable x0 x0Var, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull SearchListCoordinator$buildItemDelegate$delegate$1 searchListCoordinator$buildItemDelegate$delegate$1) {
        super(x0Var);
        kotlin.jvm.internal.i.f(str, "spmB");
        kotlin.jvm.internal.i.f(str2, "pageName");
        kotlin.jvm.internal.i.f(str3, "scene");
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = searchListCoordinator$buildItemDelegate$delegate$1;
    }

    @Override // com.aliexpress.android.aesearch.srp.module.waterfall.product.b, com.aliexpress.android.aesearch.common.floor.product.b
    @NotNull
    public final ANCHolder<com.aliexpress.android.aesearch.common.floor.product.d> s(@NotNull FrameLayout frameLayout, @Nullable RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "660729332") ? (ANCHolder) iSurgeon.surgeon$dispatch("660729332", new Object[]{this, frameLayout, recyclerView}) : new SearchListItemHolder(frameLayout, u(), recyclerView, t(), this.c, this.d, this.e, this.f);
    }
}
