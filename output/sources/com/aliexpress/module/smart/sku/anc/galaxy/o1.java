package com.aliexpress.module.smart.sku.anc.galaxy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.module.product.service.interf.IProductSkuFragment;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class o1<I, O> implements h1.a<List<? extends GalaxyProductDetail.GalaxySkuProperty>, Integer> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o1 f37759a = new o1();

    @Override // h1.a
    public final Integer apply(List<? extends GalaxyProductDetail.GalaxySkuProperty> list) {
        int i12 = 0;
        List<? extends GalaxyProductDetail.GalaxySkuProperty> list2 = list;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-217880868")) {
            return (Integer) iSurgeon.surgeon$dispatch("-217880868", new Object[]{this, list2});
        }
        if (list2 == null) {
            return null;
        }
        Iterator<? extends GalaxyProductDetail.GalaxySkuProperty> it = list2.iterator();
        while (it.hasNext()) {
            if (it.next().skuPropertyId == IProductSkuFragment.KEY_SHIP_FROM) {
                return Integer.valueOf(i12);
            }
            i12++;
        }
        i12 = -1;
        return Integer.valueOf(i12);
    }
}
