package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuGalaxyBottomBarVMV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class w implements bg0.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuNPANCBottomBarVHV2 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public w(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2, boolean z, String str) {
        this.a = aISkuNPANCBottomBarVHV2;
        this.b = z;
        this.c = str;
    }

    public final void onLoginCancel() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068668316")) {
            iSurgeon.surgeon$dispatch("1068668316", new Object[]{this});
        }
    }

    public final void onLoginSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "442999249")) {
            iSurgeon.surgeon$dispatch("442999249", new Object[]{this});
            return;
        }
        AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2 = this.a;
        if (aISkuNPANCBottomBarVHV2.e.isDestroyed()) {
            return;
        }
        AISkuGalaxyBottomBarVMV2 aISkuGalaxyBottomBarVMV2 = aISkuNPANCBottomBarVHV2.c;
        if (aISkuGalaxyBottomBarVMV2 != null) {
            aISkuGalaxyBottomBarVMV2.e1(this.c, this.b);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }
}
