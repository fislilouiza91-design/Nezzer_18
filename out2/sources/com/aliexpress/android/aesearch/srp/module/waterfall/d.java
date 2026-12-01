package com.aliexpress.android.aesearch.srp.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements ed0.b.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ItemListModule a;

    public d(ItemListModule itemListModule) {
        this.a = itemListModule;
    }

    @Override // ed0.b.a
    public final void s2(long j, long j2, long j3, long j4) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1663025541")) {
            iSurgeon.surgeon$dispatch("1663025541", new Object[]{this, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4)});
            return;
        }
        ItemListModule itemListModule = this.a;
        ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
        if (itemListModuleViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        itemListModuleViewModel.x1();
        itemListModule.k(null, "event_apm_interactive");
        ItemListModule.u(itemListModule);
    }
}
