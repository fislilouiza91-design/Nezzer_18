package com.aliexpress.module.base.tab;

import androidx.p004lifecycle.e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.base.tab.repository.model.RcmdBodyModel;
import com.aliexpress.module.base.tab.repository.model.RcmdHeaderModel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e0<d41.a> f28493a = new e0<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e0<RcmdHeaderModel> f28494b = new e0<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e0<RcmdBodyModel> f28495c = new e0<>();

    @NotNull
    public final e0<RcmdBodyModel> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1169284760") ? (e0) iSurgeon.surgeon$dispatch("1169284760", new Object[]{this}) : this.f28495c;
    }

    @NotNull
    public final e0<d41.a> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-242256367") ? (e0) iSurgeon.surgeon$dispatch("-242256367", new Object[]{this}) : this.f28493a;
    }

    @NotNull
    public final e0<RcmdHeaderModel> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1364090243") ? (e0) iSurgeon.surgeon$dispatch("1364090243", new Object[]{this}) : this.f28494b;
    }
}
