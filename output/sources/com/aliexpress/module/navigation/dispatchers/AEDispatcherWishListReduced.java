package com.aliexpress.module.navigation.dispatchers;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.navigation.annotation.OuterSupport;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@OuterSupport(path = kg0.a.PREFIX_WISHLIST_REDUCED)
public class AEDispatcherWishListReduced extends AEDispatcherWishList {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.module.navigation.dispatchers.AEDispatcherWishList
    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "163506440")) {
            return ((Integer) iSurgeon.surgeon$dispatch("163506440", new Object[]{this})).intValue();
        }
        return 2;
    }
}
