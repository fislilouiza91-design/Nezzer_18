package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.usecase.p001bottombar.AISkuAddToShopcartResultPdpExtend;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.module.shopcart.service.pojo.AddToShopcartResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class l2 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuPanelFragment a;
    public final /* synthetic */ AISkuAddToShopcartResultPdpExtend b;

    public l2(AISkuPanelFragment aISkuPanelFragment, AISkuAddToShopcartResultPdpExtend aISkuAddToShopcartResultPdpExtend) {
        this.a = aISkuPanelFragment;
        this.b = aISkuAddToShopcartResultPdpExtend;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1140166023")) {
            iSurgeon.surgeon$dispatch("1140166023", new Object[]{this});
            return;
        }
        AISkuPanelFragment aISkuPanelFragment = this.a;
        AISkuPanelViewModel aISkuPanelViewModel = aISkuPanelFragment.c;
        if (aISkuPanelViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (aISkuPanelViewModel.o3()) {
            AISkuPanelViewModel aISkuPanelViewModel2 = aISkuPanelFragment.c;
            if (aISkuPanelViewModel2 != null) {
                aISkuPanelViewModel2.r1(((AddToShopcartResult) this.b).fusionResult);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }
}
