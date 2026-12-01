package com.aliexpress.android.aehome.modules.searchBar.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final gw.a f17878a;

    public b(@NotNull gw.a aVar) {
        this.f17878a = aVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "937584249")) {
            iSurgeon.surgeon$dispatch("937584249", new Object[]{this, "searchbar_fallback"});
        } else {
            this.f17878a.a("searchbar_fallback", i0.e());
        }
    }
}
