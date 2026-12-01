package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final int a(@NotNull String selectedTab, @NotNull List<hx.m> tabs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "62642907")) {
            return ((Integer) iSurgeon.surgeon$dispatch("62642907", new Object[]{this, selectedTab, tabs})).intValue();
        }
        kotlin.jvm.internal.i.f(selectedTab, "selectedTab");
        kotlin.jvm.internal.i.f(tabs, "tabs");
        int i12 = -1;
        if (tabs.isEmpty()) {
            return -1;
        }
        Iterator<hx.m> it = tabs.iterator();
        int i13 = 0;
        while (it.hasNext()) {
            if (kotlin.jvm.internal.i.a(it.next().c(), selectedTab)) {
                i12 = i13;
                break;
            }
            i13++;
        }
        if (i12 >= 0) {
            return i12;
        }
        return 0;
    }
}
