package com.alibaba.aliexpress.painter.image.plugin.glide.cache;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.s;
import ef1.c;
import gf1.h;
import gf1.i;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sh0.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class DualSizeMemoryCache implements i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final h f7918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final h f7919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final e f7920c = f.b(new a<Long>() { // from class: com.alibaba.aliexpress.painter.image.plugin.glide.cache.DualSizeMemoryCache$smallImageThreshold$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m162invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-637906447")) {
                return (Long) iSurgeon.surgeon$dispatch("-637906447", new Object[]{this});
            }
            long j10 = j.b;
            return Long.valueOf(j10 > 0 ? j10 * ((long) 1024) : 51200L);
        }
    });

    public DualSizeMemoryCache(long j10) {
        long j11 = j.c;
        if (j11 > 0) {
            this.f7919b = new h(j11 * ((long) 1024));
            this.f7918a = new h(j10);
        } else {
            long j12 = j10 / ((long) 4);
            this.f7919b = new h(j12);
            this.f7918a = new h(j10 - j12);
        }
    }

    public final void a(int i10) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-315428855")) {
            iSurgeon.surgeon$dispatch("-315428855", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        try {
            h hVar = this.f7919b;
            if (hVar != null) {
                hVar.a(i10);
            }
            h hVar2 = this.f7918a;
            if (hVar2 == null) {
                lVar = null;
            } else {
                hVar2.a(i10);
                lVar = l.a;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    public final void b(@NotNull Engine engine) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2073974603")) {
            iSurgeon.surgeon$dispatch("-2073974603", new Object[]{this, engine});
            return;
        }
        h hVar = this.f7919b;
        if (hVar != null) {
            hVar.a = engine;
        }
        h hVar2 = this.f7918a;
        if (hVar2 == null) {
            return;
        }
        hVar2.a = engine;
    }

    @Nullable
    public final s<?> c(@NotNull c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "608620659")) {
            return (s) iSurgeon.surgeon$dispatch("608620659", new Object[]{this, cVar});
        }
        kotlin.jvm.internal.i.f(cVar, "key");
        h hVar = this.f7919b;
        s<?> sVarC = hVar == null ? null : hVar.c(cVar);
        if (sVarC != null) {
            return sVarC;
        }
        h hVar2 = this.f7918a;
        if (hVar2 == null) {
            return null;
        }
        return hVar2.c(cVar);
    }

    public final void clearMemory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152589665")) {
            iSurgeon.surgeon$dispatch("-152589665", new Object[]{this});
            return;
        }
        h hVar = this.f7919b;
        if (hVar != null) {
            hVar.clearMemory();
        }
        h hVar2 = this.f7918a;
        if (hVar2 == null) {
            return;
        }
        hVar2.clearMemory();
    }

    @Nullable
    public final s<?> d(@NotNull c cVar, @Nullable s<?> sVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "178082274")) {
            return (s) iSurgeon.surgeon$dispatch("178082274", new Object[]{this, cVar, sVar});
        }
        kotlin.jvm.internal.i.f(cVar, "key");
        long size = sVar == null ? 0 : sVar.getSize();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (size <= (InstrumentAPI.support(iSurgeon2, "1879515696") ? ((Long) iSurgeon2.surgeon$dispatch("1879515696", new Object[]{this})).longValue() : ((Number) this.f7920c.getValue()).longValue())) {
            h hVar = this.f7919b;
            if (hVar == null) {
                return null;
            }
            return hVar.d(cVar, sVar);
        }
        h hVar2 = this.f7918a;
        if (hVar2 == null) {
            return null;
        }
        return hVar2.d(cVar, sVar);
    }

    public final long getCurrentSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "655416941")) {
            return ((Long) iSurgeon.surgeon$dispatch("655416941", new Object[]{this})).longValue();
        }
        h hVar = this.f7918a;
        if (hVar == null) {
            return 0L;
        }
        return hVar.getCurrentSize();
    }

    public final long getMaxSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1165436706")) {
            return ((Long) iSurgeon.surgeon$dispatch("1165436706", new Object[]{this})).longValue();
        }
        h hVar = this.f7918a;
        if (hVar == null) {
            return 0L;
        }
        return hVar.getMaxSize();
    }

    public final void setSizeMultiplier(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "578971639")) {
            iSurgeon.surgeon$dispatch("578971639", new Object[]{this, Float.valueOf(f10)});
            return;
        }
        h hVar = this.f7919b;
        if (hVar != null) {
            hVar.setSizeMultiplier(f10);
        }
        h hVar2 = this.f7918a;
        if (hVar2 == null) {
            return;
        }
        hVar2.setSizeMultiplier(f10);
    }
}
