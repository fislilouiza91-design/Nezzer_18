package com.alibaba.global.verifysdk;

import androidx.p002lifecycle.a1;
import androidx.p002lifecycle.v0;
import androidx.p002lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.verifysdk.base.d f12586a;

    public d(@NotNull com.alibaba.global.verifysdk.base.d dVar) {
        this.f12586a = dVar;
    }

    @Override // androidx.lifecycle.z0.b
    public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
        return a1.a(this, cls, cVar);
    }

    @Override // androidx.lifecycle.z0.b
    @NotNull
    public final <T extends v0> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1812592984")) {
            return (T) iSurgeon.surgeon$dispatch("1812592984", new Object[]{this, cls});
        }
        i.f(cls, "modelClass");
        return new c(this.f12586a);
    }
}
