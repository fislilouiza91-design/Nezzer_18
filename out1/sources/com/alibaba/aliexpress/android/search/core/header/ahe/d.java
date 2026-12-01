package com.alibaba.aliexpress.android.search.core.header.ahe;

import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/ahe/d;", "Lw9/a;", "<init>", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d extends w9.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public AHEModsBean f6980b;

    @Nullable
    public final AHEModsBean N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "811127115") ? (AHEModsBean) iSurgeon.surgeon$dispatch("811127115", new Object[]{this}) : this.f6980b;
    }

    public final boolean O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1816369498") ? ((Boolean) iSurgeon.surgeon$dispatch("-1816369498", new Object[]{this})).booleanValue() : this.f6979a;
    }

    public final void P0(@Nullable AHEModsBean aHEModsBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "371013873")) {
            iSurgeon.surgeon$dispatch("371013873", new Object[]{this, aHEModsBean});
        } else {
            this.f6980b = aHEModsBean;
        }
    }

    public final void S0(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063377022")) {
            iSurgeon.surgeon$dispatch("2063377022", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f6979a = z10;
        }
    }

    @Override // w9.a
    @Nullable
    public final BaseSearchBean getBean() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "363645353") ? (BaseSearchBean) iSurgeon.surgeon$dispatch("363645353", new Object[]{this}) : this.f6980b;
    }
}
