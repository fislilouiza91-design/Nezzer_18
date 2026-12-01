package com.aliexpress.module.smart.sku.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.smart.sku.biz.track.l;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakReference<l> f38026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f38027b = new a();

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1951068230")) {
            iSurgeon.surgeon$dispatch("1951068230", new Object[]{this});
        } else {
            f38026a = null;
        }
    }

    @Nullable
    public final l b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2015511839")) {
            return (l) iSurgeon.surgeon$dispatch("-2015511839", new Object[]{this});
        }
        WeakReference<l> weakReference = f38026a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void c(@NotNull l tracker) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "7901913")) {
            iSurgeon.surgeon$dispatch("7901913", new Object[]{this, tracker});
        } else {
            i.f(tracker, "tracker");
            f38026a = new WeakReference<>(tracker);
        }
    }
}
