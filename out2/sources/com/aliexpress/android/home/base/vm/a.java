package com.aliexpress.android.home.base.vm;

import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/home/base/vm/a;", "Landroidx/lifecycle/v0;", "<init>", "()V", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class a extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<b> a = new e0<>();

    @NotNull
    public final e0<b> b = new e0<>();

    @NotNull
    public final e0<b> N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1406750206") ? (e0) iSurgeon.surgeon$dispatch("1406750206", new Object[]{this}) : this.a;
    }

    @NotNull
    public final e0<b> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-771594391") ? (e0) iSurgeon.surgeon$dispatch("-771594391", new Object[]{this}) : this.b;
    }

    public final void P0(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "377727111")) {
            iSurgeon.surgeon$dispatch("377727111", new Object[]{this, bVar});
        } else {
            this.a.m(bVar);
        }
    }

    public final void S0(@NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566526798")) {
            iSurgeon.surgeon$dispatch("-1566526798", new Object[]{this, bVar});
        } else {
            this.b.m(bVar);
        }
    }
}
