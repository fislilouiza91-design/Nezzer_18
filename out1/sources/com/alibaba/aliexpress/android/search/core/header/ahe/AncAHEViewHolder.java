package com.alibaba.aliexpress.android.search.core.header.ahe;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/ahe/AncAHEViewHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AncAHEViewHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AncAHEView f6973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6974b;

    public AncAHEViewHolder(@NotNull AncAHEView ancAHEView) {
        super(ancAHEView.getView());
        this.f6973a = ancAHEView;
    }

    @NotNull
    public final c9.b<d> S() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1277818923") ? (c9.b) iSurgeon.surgeon$dispatch("-1277818923", new Object[]{this}) : this.f6973a;
    }

    public final boolean isStaggered() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "197202381") ? ((Boolean) iSurgeon.surgeon$dispatch("197202381", new Object[]{this})).booleanValue() : this.f6974b;
    }

    public final void setStaggered(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "264859359")) {
            iSurgeon.surgeon$dispatch("264859359", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f6974b = z10;
        }
    }
}
