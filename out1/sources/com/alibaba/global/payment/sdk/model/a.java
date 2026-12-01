package com.alibaba.global.payment.sdk.model;

import android.os.Looper;
import androidx.p002lifecycle.C0250e0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hk.c;
import hk.i;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a<T> extends C0250e0<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final String f11055l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final c f11056m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11057n;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull String str, @NotNull i iVar) {
        this.f11055l = str;
        this.f11056m = (c) iVar;
    }

    @Override // androidx.p002lifecycle.LiveData
    @Nullable
    public final T d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1893980528")) {
            return (T) iSurgeon.surgeon$dispatch("-1893980528", new Object[]{this});
        }
        if (!this.f11057n) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            Map<String, Object> mapZ = InstrumentAPI.support(iSurgeon2, "-763619930") ? (Map) iSurgeon2.surgeon$dispatch("-763619930", new Object[]{this}) : this.f11056m.Z();
            Object obj = mapZ != null ? mapZ.get(this.f11055l) : null;
            Object obj2 = obj != null ? obj : null;
            if (obj2 != null) {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    m(obj2);
                } else {
                    j(obj2);
                }
            }
            this.f11057n = true;
        }
        return (T) super.d();
    }

    @Override // androidx.p002lifecycle.LiveData
    public final void m(T t7) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "16745034")) {
            iSurgeon.surgeon$dispatch("16745034", new Object[]{this, t7});
            return;
        }
        this.f11057n = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        Map<String, Object> mapZ = InstrumentAPI.support(iSurgeon2, "-763619930") ? (Map) iSurgeon2.surgeon$dispatch("-763619930", new Object[]{this}) : this.f11056m.Z();
        if (mapZ != null) {
            mapZ.put(this.f11055l, t7);
        }
        super.m(t7);
    }
}
