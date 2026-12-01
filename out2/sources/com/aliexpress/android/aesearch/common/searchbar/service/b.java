package com.aliexpress.android.aesearch.common.searchbar.service;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.d;
import com.aliexpress.android.aesearch.common.searchbar.viewmodel.CommonSearchBarViewModel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final CommonSearchBarViewModel a;

    public b(@NotNull CommonSearchBarViewModel commonSearchBarViewModel) {
        this.a = commonSearchBarViewModel;
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.ui.d
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611575931")) {
            iSurgeon.surgeon$dispatch("1611575931", new Object[]{this});
        } else {
            this.a.h();
        }
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.ui.d
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-550937299")) {
            iSurgeon.surgeon$dispatch("-550937299", new Object[]{this});
        } else {
            this.a.k();
        }
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.ui.d
    public final void c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2020573370")) {
            iSurgeon.surgeon$dispatch("-2020573370", new Object[]{this, str});
        } else {
            this.a.m();
        }
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.ui.d
    public final void d(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1428306200")) {
            iSurgeon.surgeon$dispatch("-1428306200", new Object[]{this, str});
        } else {
            this.a.j();
        }
    }

    @Override // com.aliexpress.android.aesearch.common.searchbar.ui.d
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868715769")) {
            iSurgeon.surgeon$dispatch("868715769", new Object[]{this});
        } else {
            this.a.i();
        }
    }
}
