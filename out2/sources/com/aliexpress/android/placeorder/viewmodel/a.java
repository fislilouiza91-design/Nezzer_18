package com.aliexpress.android.placeorder.viewmodel;

import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.collectorder.CollectOrderData;
import kotlin.Result;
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
        if (InstrumentAPI.support(iSurgeon, "-1444372011")) {
            return (jt.b) iSurgeon.surgeon$dispatch("-1444372011", new Object[]{this, iGalaxyComponent});
        }
        if (kotlin.jvm.internal.i.a(iGalaxyComponent.getCompName(), "aeg_addon_fusion_order_std")) {
            try {
                obj = Result.constructor-impl((CollectOrderData) JSON.toJavaObject(iGalaxyComponent.getFields(), CollectOrderData.class));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            CollectOrderData collectOrderData = (CollectOrderData) obj;
            if (collectOrderData != null) {
                return new b(iGalaxyComponent, collectOrderData);
            }
        }
        return null;
    }
}
