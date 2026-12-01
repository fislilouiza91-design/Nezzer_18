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

    @NotNull
    public final kv1.a<Boolean> a;

    @Nullable
    public c b;

    public a() {
        this(null);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1746524860")) {
            iSurgeon.surgeon$dispatch("1746524860", new Object[]{this});
        } else {
            this.b = null;
        }
    }

    @Nullable
    public final c b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "297423130")) {
            return (c) iSurgeon.surgeon$dispatch("297423130", new Object[]{this});
        }
        c cVar = this.b;
        this.b = null;
        return cVar;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281716483")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1281716483", new Object[]{this})).booleanValue();
        }
        return this.b != null;
    }

    public final boolean d(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1731922989")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1731922989", new Object[]{this, Long.valueOf(j)})).booleanValue();
        }
        c cVar = this.b;
        if (cVar != null) {
            if (((Boolean) this.a.invoke()).booleanValue()) {
                long jC = cVar.c();
                if (jC > 0 && j - cVar.g() < jC) {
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
            this.b = cVar;
        }
    }

    public a(Object obj) {
        JarvisDisplayUseCase$1 jarvisDisplayUseCase$1 = new kv1.a<Boolean>() { // from class: com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisDisplayUseCase$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m423invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "911212254") ? (Boolean) iSurgeon.surgeon$dispatch("911212254", new Object[]{this}) : Boolean.TRUE;
            }
        };
        i.f(jarvisDisplayUseCase$1, "isDelayedJarvisEnabled");
        this.a = jarvisDisplayUseCase$1;
    }
}
