package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.a1;
import androidx.lifecycle.v0;
import androidx.lifecycle.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.rep.SimpleRepository;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e implements z0.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SimpleRepository a;

    @NotNull
    public final io.reactivex.disposables.a b;

    public e(@NotNull SimpleRepository simpleRepository, @NotNull io.reactivex.disposables.a aVar) {
        kotlin.jvm.internal.i.f(aVar, "mDisposable");
        this.a = simpleRepository;
        this.b = aVar;
    }

    public final /* synthetic */ v0 a(Class cls, i2.c cVar) {
        return a1.a(this, cls, cVar);
    }

    @NotNull
    public final <T extends v0> T b(@NotNull Class<T> cls) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "257118934")) {
            return (T) iSurgeon.surgeon$dispatch("257118934", new Object[]{this, cls});
        }
        kotlin.jvm.internal.i.f(cls, "modelClass");
        return new d(this.a, this.b);
    }
}
