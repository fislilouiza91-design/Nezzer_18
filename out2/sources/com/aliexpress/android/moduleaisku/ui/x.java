package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuGalaxyBottomBarVMV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class x implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuNPANCBottomBarVHV2 a;

    public x(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2) {
        this.a = aISkuNPANCBottomBarVHV2;
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2046128307")) {
            iSurgeon.surgeon$dispatch("-2046128307", new Object[]{this});
        }
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1626415552")) {
            iSurgeon.surgeon$dispatch("-1626415552", new Object[]{this});
            return;
        }
        AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2 = this.a;
        if (aISkuNPANCBottomBarVHV2.e.isDestroyed()) {
            return;
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 != null) {
            aISkuGalaxyBottomBarVMV2.L1();
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }
}
