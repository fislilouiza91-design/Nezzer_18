package com.aliexpress.android.aehome.modules.searchBar.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.searchBar.ui.SearchBarSnapshotController;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SearchBarSnapshotController f17889a;

    public g(@NotNull SearchBarSnapshotController searchBarSnapshotController) {
        this.f17889a = searchBarSnapshotController;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-313036699")) {
            iSurgeon.surgeon$dispatch("-313036699", new Object[]{this});
        } else {
            this.f17889a.a();
        }
    }
}
