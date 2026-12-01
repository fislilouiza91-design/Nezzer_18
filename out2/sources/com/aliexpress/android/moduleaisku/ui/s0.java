package com.aliexpress.android.moduleaisku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class s0 implements he0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuNPANCShippingVH a;

    public s0(AISkuNPANCShippingVH aISkuNPANCShippingVH) {
        this.a = aISkuNPANCShippingVH;
    }

    @Override // he0.a
    public final void a(@NotNull SelectedShippingInfo selectedShippingInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549531590")) {
            iSurgeon.surgeon$dispatch("549531590", new Object[]{this, selectedShippingInfo});
            return;
        }
        kotlin.jvm.internal.i.f(selectedShippingInfo, "selectedShippingInfo");
        AISkuNPANCShippingVH aISkuNPANCShippingVH = this.a;
        com.aliexpress.android.moduleaisku.util.w.c(aISkuNPANCShippingVH.S(), "BDG_SKU_Shipping_Click", null, "delivery", null, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE);
        aISkuNPANCShippingVH.V();
    }
}
