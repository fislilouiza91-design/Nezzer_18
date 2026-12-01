package com.aliexpress.android.aesearch.common.searchbar.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h f18812a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static volatile gy.g f18813b;

    @Nullable
    public final gy.g a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-778130259") ? (gy.g) iSurgeon.surgeon$dispatch("-778130259", new Object[]{this}) : f18813b;
    }

    public final void b(@NotNull gy.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1004136524")) {
            iSurgeon.surgeon$dispatch("1004136524", new Object[]{this, gVar});
        } else {
            f18813b = gVar;
        }
    }
}
