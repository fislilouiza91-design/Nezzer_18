package com.aliexpress.android.aesearch.srp.module.appbar.aifilter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final DeepInsightBarDelegate$callbacks$1 a;

    @NotNull
    public final DeepInsightBarDelegate$callbacks$2 b;

    @NotNull
    public final DeepInsightBarDelegate$callbacks$3 c;

    public b(@NotNull DeepInsightBarDelegate$callbacks$1 deepInsightBarDelegate$callbacks$1, @NotNull DeepInsightBarDelegate$callbacks$2 deepInsightBarDelegate$callbacks$2, @NotNull DeepInsightBarDelegate$callbacks$3 deepInsightBarDelegate$callbacks$3) {
        this.a = deepInsightBarDelegate$callbacks$1;
        this.b = deepInsightBarDelegate$callbacks$2;
        this.c = deepInsightBarDelegate$callbacks$3;
    }

    @NotNull
    public final kv1.a<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1517310724") ? (kv1.a) iSurgeon.surgeon$dispatch("1517310724", new Object[]{this}) : this.c;
    }

    @NotNull
    public final p<String, Integer, l> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2067534850") ? (p) iSurgeon.surgeon$dispatch("2067534850", new Object[]{this}) : this.a;
    }

    @NotNull
    public final kv1.a<l> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2073234740") ? (kv1.a) iSurgeon.surgeon$dispatch("2073234740", new Object[]{this}) : this.b;
    }
}
