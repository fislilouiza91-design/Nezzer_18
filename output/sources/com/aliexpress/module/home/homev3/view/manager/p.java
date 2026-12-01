package com.aliexpress.module.home.homev3.view.manager;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class p {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f31448a;

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1566700928") ? ((Boolean) iSurgeon.surgeon$dispatch("-1566700928", new Object[]{this})).booleanValue() : this.f31448a;
    }

    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2108543610")) {
            iSurgeon.surgeon$dispatch("-2108543610", new Object[]{this, str});
        }
    }

    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "631208918")) {
            iSurgeon.surgeon$dispatch("631208918", new Object[]{this, str});
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949881398")) {
            iSurgeon.surgeon$dispatch("-949881398", new Object[]{this, Boolean.TRUE});
        } else {
            this.f31448a = true;
        }
    }
}
