package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final int a(@NotNull String str, @NotNull List<hx.m> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "62642907")) {
            return ((Integer) iSurgeon.surgeon$dispatch("62642907", new Object[]{this, str, list})).intValue();
        }
        kotlin.jvm.internal.i.f(str, "selectedTab");
        kotlin.jvm.internal.i.f(list, "tabs");
        int i = -1;
        if (list.isEmpty()) {
            return -1;
        }
        Iterator<hx.m> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (kotlin.jvm.internal.i.a(it.next().c(), str)) {
                i = i2;
                break;
            }
            i2++;
        }
        if (i >= 0) {
            return i;
        }
        return 0;
    }
}
