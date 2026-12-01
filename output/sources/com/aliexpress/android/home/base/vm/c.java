package com.aliexpress.android.home.base.vm;

import androidx.p004lifecycle.e0;
import androidx.p004lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/home/base/vm/c;", "Landroidx/lifecycle/v0;", "<init>", "()V", "biz-home-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class c extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e0<d> f20888a = new e0<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e0<Boolean> f20889b = new e0<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20890c;

    @NotNull
    public final e0<d> N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "813166826") ? (e0) iSurgeon.surgeon$dispatch("813166826", new Object[]{this}) : this.f20888a;
    }

    @NotNull
    public final e0<Boolean> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1447246034") ? (e0) iSurgeon.surgeon$dispatch("1447246034", new Object[]{this}) : this.f20889b;
    }

    public final boolean P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-565215867") ? ((Boolean) iSurgeon.surgeon$dispatch("-565215867", new Object[]{this})).booleanValue() : this.f20890c;
    }

    public final void S0(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1769738209")) {
            iSurgeon.surgeon$dispatch("-1769738209", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f20890c = z12;
        }
    }
}
