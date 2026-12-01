package com.aliexpress.android.aesearch.srp.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements ANCContainerView.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ItemListModule a;

    public g(ItemListModule itemListModule) {
        this.a = itemListModule;
    }

    @Override // com.aliexpress.anc.core.container.ANCContainerView.c
    public final boolean a(float f, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1830168091")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1830168091", new Object[]{this, Float.valueOf(f), Boolean.valueOf(z), Boolean.valueOf(z2)})).booleanValue();
        }
        ItemListModule itemListModule = this.a;
        ItemListModuleViewModel itemListModuleViewModel = itemListModule.d;
        if (itemListModuleViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (itemListModuleViewModel.i1() && f < CommonSearchBar.STYLE_ALPHA_TRANSPARENT && z2) {
            itemListModule.k("drag", "event_ai_panel_open_request");
        } else {
            ItemListModuleViewModel itemListModuleViewModel2 = itemListModule.d;
            if (itemListModuleViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            if (!itemListModuleViewModel2.i1() && f > CommonSearchBar.STYLE_ALPHA_TRANSPARENT && z2) {
                itemListModule.k("drag", "event_ai_panel_open_request");
            }
        }
        ItemListModuleViewModel itemListModuleViewModel3 = itemListModule.d;
        if (itemListModuleViewModel3 != null) {
            return itemListModuleViewModel3.i1();
        }
        kotlin.jvm.internal.i.o("viewModel");
        throw null;
    }
}
