package com.alibaba.global.verifysdk.password;

import androidx.p002lifecycle.a1;
import androidx.p002lifecycle.v0;
import androidx.p002lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final com.alibaba.global.verifysdk.base.d f12613a;

    public l(@NotNull com.alibaba.global.verifysdk.base.d dVar) {
        this.f12613a = dVar;
    }

    @Override // androidx.lifecycle.z0.b
    public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
        return a1.a(this, cls, cVar);
    }

    @Override // androidx.lifecycle.z0.b
    @NotNull
    public final <T extends v0> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-824296041")) {
            return (T) iSurgeon.surgeon$dispatch("-824296041", new Object[]{this, cls});
        }
        kotlin.jvm.internal.i.f(cls, "modelClass");
        return new PasswordViewModel(this.f12613a);
    }
}
