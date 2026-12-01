package com.aliexpress.android.aesearch.recommend.module.jarvis.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sy.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kv1.a<Boolean> f19062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public c f19063b;

    public a() {
        this(null);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746524860")) {
            iSurgeon.surgeon$dispatch("1746524860", new Object[]{this});
        } else {
            this.f19063b = null;
        }
    }

    @Nullable
    public final c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "297423130")) {
            return (c) iSurgeon.surgeon$dispatch("297423130", new Object[]{this});
        }
        c cVar = this.f19063b;
        this.f19063b = null;
        return cVar;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281716483")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1281716483", new Object[]{this})).booleanValue();
        }
        return this.f19063b != null;
    }

    public final boolean d(long j12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1731922989")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1731922989", new Object[]{this, Long.valueOf(j12)})).booleanValue();
        }
        c cVar = this.f19063b;
        if (cVar != null) {
            if (this.f19062a.invoke().booleanValue()) {
                long jC = cVar.c();
                if (jC > 0 && j12 - cVar.g() < jC) {
                }
            }
            return true;
        }
        return false;
    }

    public final void e(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570873411")) {
            iSurgeon.surgeon$dispatch("570873411", new Object[]{this, cVar});
        } else {
            this.f19063b = cVar;
        }
    }

    public a(Object obj) {
        JarvisDisplayUseCase$1 isDelayedJarvisEnabled = new kv1.a<Boolean>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisDisplayUseCase$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            @NotNull
            public final Boolean invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "911212254") ? (Boolean) iSurgeon.surgeon$dispatch("911212254", new Object[]{this}) : Boolean.TRUE;
            }
        };
        i.f(isDelayedJarvisEnabled, "isDelayedJarvisEnabled");
        this.f19062a = isDelayedJarvisEnabled;
    }
}
