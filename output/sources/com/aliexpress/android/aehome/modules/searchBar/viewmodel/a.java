package com.aliexpress.android.aehome.modules.searchBar.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.android.aehome.modules.searchBar.ui.f f17877a;

    public a(@NotNull com.aliexpress.android.aehome.modules.searchBar.ui.f fVar) {
        this.f17877a = fVar;
    }

    public final void a(@NotNull Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363623753")) {
            iSurgeon.surgeon$dispatch("1363623753", new Object[]{this, th2});
        } else {
            this.f17877a.a(th2);
        }
    }
}
