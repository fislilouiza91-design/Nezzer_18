package com.aliexpress.android.aehome.modules.base;

import android.view.View;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.event.HomeEventBus;
import com.aliexpress.android.aehome.page.NewHomeFragment;
import com.aliexpress.framework.base.AEBasicFragment;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;

    @NotNull
    public final NewHomeFragment b;

    @Nullable
    public final x0 c;

    @Nullable
    public final com.aliexpress.component.ahe.event.a d;

    @NotNull
    public final HomeEventBus e;

    @NotNull
    public final qw.a f;

    public c(@NotNull View view, @NotNull NewHomeFragment newHomeFragment, @Nullable x0 x0Var, @Nullable com.aliexpress.component.ahe.event.a aVar, @NotNull HomeEventBus homeEventBus, @NotNull qw.a aVar2) {
        i.f(homeEventBus, "eventBus");
        i.f(aVar2, "services");
        this.a = view;
        this.b = newHomeFragment;
        this.c = x0Var;
        this.d = aVar;
        this.e = homeEventBus;
        this.f = aVar2;
    }

    @Nullable
    public final x0 a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1667685740") ? (x0) iSurgeon.surgeon$dispatch("-1667685740", new Object[]{this}) : this.c;
    }

    @Nullable
    public final com.aliexpress.component.ahe.event.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1579208476") ? (com.aliexpress.component.ahe.event.a) iSurgeon.surgeon$dispatch("1579208476", new Object[]{this}) : this.d;
    }

    @NotNull
    public final HomeEventBus c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-994803174") ? (HomeEventBus) iSurgeon.surgeon$dispatch("-994803174", new Object[]{this}) : this.e;
    }

    @NotNull
    public final AEBasicFragment d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1313861537") ? (AEBasicFragment) iSurgeon.surgeon$dispatch("-1313861537", new Object[]{this}) : this.b;
    }

    @NotNull
    public final View e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1301441557") ? (View) iSurgeon.surgeon$dispatch("1301441557", new Object[]{this}) : this.a;
    }

    @NotNull
    public final qw.a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1292301297") ? (qw.a) iSurgeon.surgeon$dispatch("-1292301297", new Object[]{this}) : this.f;
    }
}
