package com.aliexpress.android.placeorder.ui.floors.shipping;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.shipping.ShippingMethodData;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements jt.c.InterfaceC0150c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // jt.c.InterfaceC0150c
    @Nullable
    public final jt.b a(@NotNull IGalaxyComponent iGalaxyComponent) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2055946039")) {
            return (jt.b) iSurgeon.surgeon$dispatch("2055946039", new Object[]{this, iGalaxyComponent});
        }
        if (!i.a(iGalaxyComponent.getCompName(), "aeg_address_type_std")) {
            return null;
        }
        try {
            ShippingMethodData shippingMethodData = (ShippingMethodData) JSON.toJavaObject(iGalaxyComponent.getFields(), ShippingMethodData.class);
            if (shippingMethodData == null) {
                shippingMethodData = new ShippingMethodData();
            }
            obj = Result.constructor-impl(new b(iGalaxyComponent, shippingMethodData));
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        return (jt.b) (Result.isFailure-impl(obj) ? null : obj);
    }
}
