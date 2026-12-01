package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public PopWindowStatus f18577a = PopWindowStatus.IDLE;

    @NotNull
    public final PopWindowStatus a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-123546680") ? (PopWindowStatus) iSurgeon.surgeon$dispatch("-123546680", new Object[]{this}) : this.f18577a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1834553582")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1834553582", new Object[]{this})).booleanValue();
        }
        if (this.f18577a != PopWindowStatus.SHOWING) {
            return false;
        }
        this.f18577a = PopWindowStatus.DESTROYED;
        return true;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-243951445")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-243951445", new Object[]{this})).booleanValue();
        }
        if (this.f18577a == PopWindowStatus.DESTROYED) {
            return false;
        }
        this.f18577a = PopWindowStatus.SHOWING;
        return true;
    }
}
