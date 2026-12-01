package com.aliexpress.android.home.base.vm;

import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/home/base/vm/c;", "Landroidx/lifecycle/v0;", "<init>", "()V", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class c extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<d> a = new e0<>();

    @NotNull
    public final e0<Boolean> b = new e0<>();
    public boolean c;

    @NotNull
    public final e0<d> N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "813166826") ? (e0) iSurgeon.surgeon$dispatch("813166826", new Object[]{this}) : this.a;
    }

    @NotNull
    public final e0<Boolean> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1447246034") ? (e0) iSurgeon.surgeon$dispatch("1447246034", new Object[]{this}) : this.b;
    }

    public final boolean P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-565215867") ? ((Boolean) iSurgeon.surgeon$dispatch("-565215867", new Object[]{this})).booleanValue() : this.c;
    }

    public final void S0(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1769738209")) {
            iSurgeon.surgeon$dispatch("-1769738209", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }
}
