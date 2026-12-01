package com.aliexpress.module.smart.sku.anc.galaxy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.product.service.pojo.CalculateFreightResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e2<I, O> implements h1.a<CalculateFreightResult.FreightItem, String> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e2 f37719a = new e2();

    @Override // h1.a
    public final String apply(CalculateFreightResult.FreightItem freightItem) {
        CalculateFreightResult.FreightItem freightItem2 = freightItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310983842")) {
            return (String) iSurgeon.surgeon$dispatch("1310983842", new Object[]{this, freightItem2});
        }
        if (freightItem2 != null) {
            return freightItem2.serviceName;
        }
        return null;
    }
}
