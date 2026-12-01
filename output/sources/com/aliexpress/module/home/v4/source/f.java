package com.aliexpress.module.home.v4.source;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f31854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final List<IAncItemModel> f31855b;

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull String str, @Nullable List<? extends IAncItemModel> list) {
        this.f31854a = str;
        this.f31855b = list;
    }

    @NotNull
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "685028852") ? (String) iSurgeon.surgeon$dispatch("685028852", new Object[]{this}) : this.f31854a;
    }

    @Nullable
    public final List<IAncItemModel> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1879143902") ? (List) iSurgeon.surgeon$dispatch("1879143902", new Object[]{this}) : this.f31855b;
    }
}
