package com.aliexpress.module.myae.profile;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final lt.c f32648a;

    public e(@NotNull lt.c ultron) {
        i.f(ultron, "ultron");
        this.f32648a = ultron;
    }

    @NotNull
    public final lt.c a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-704559592") ? (lt.c) iSurgeon.surgeon$dispatch("-704559592", new Object[]{this}) : this.f32648a;
    }
}
