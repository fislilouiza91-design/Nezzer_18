package com.aliexpress.android.aesearch.category.module.content;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends com.aliexpress.anc.core.container.vm.j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.anc.core.container.vm.m
    @NotNull
    public final String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-352422077") ? (String) iSurgeon.surgeon$dispatch("-352422077", new Object[]{this}) : "Page_Category_MainPage";
    }
}
