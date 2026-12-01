package com.aliexpress.android.aesearch.recommend.common.testhost;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vm.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.anc.core.container.vm.m
    @NotNull
    public final String S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "166225896") ? (String) iSurgeon.surgeon$dispatch("166225896", new Object[]{this}) : "common_recommend_test";
    }
}
