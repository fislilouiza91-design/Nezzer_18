package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.push.service.subscribe.NotificationStatusCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y implements NotificationStatusCallback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuNPANCBottomBarVHV2 a;

    public y(AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2) {
        this.a = aISkuNPANCBottomBarVHV2;
    }

    public final void onStatusGet(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1125451398")) {
            iSurgeon.surgeon$dispatch("-1125451398", new Object[]{this, Boolean.valueOf(z)});
        } else if (z) {
            AISkuNPANCBottomBarVHV2 aISkuNPANCBottomBarVHV2 = this.a;
            if (aISkuNPANCBottomBarVHV2.e.isDestroyed()) {
                return;
            }
            AISkuNPANCBottomBarVHV2.r0(aISkuNPANCBottomBarVHV2);
        }
    }
}
