package com.aliexpress.android.aesearch.srp.module.waterfall;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final void a(@NotNull List list) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1562647196")) {
            ((Integer) iSurgeon.surgeon$dispatch("-1562647196", new Object[]{list, 6})).getClass();
            return;
        }
        kotlin.jvm.internal.i.f(list, "cells");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wx.a aVar = (wx.a) it.next();
            if (i >= 6) {
                return;
            }
            if (aVar instanceof com.aliexpress.android.aesearch.common.floor.product.d) {
                ((com.aliexpress.android.aesearch.common.floor.product.d) aVar).m1().put("playPriceAnim", "true");
                i++;
            }
        }
    }
}
