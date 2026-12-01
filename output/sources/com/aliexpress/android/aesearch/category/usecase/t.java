package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class t {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public Object f18595a;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    @NotNull
    public final Map<String, String> a(@NotNull Map<String, String> base) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-374464319")) {
            return (Map) iSurgeon.surgeon$dispatch("-374464319", new Object[]{this, base});
        }
        kotlin.jvm.internal.i.f(base, "base");
        return kotlin.collections.i0.m(base, this.f18595a);
    }

    public final void b(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793857209")) {
            iSurgeon.surgeon$dispatch("-1793857209", new Object[]{this, map});
        } else {
            this.f18595a = map;
        }
    }
}
