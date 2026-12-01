package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final x0 a;

    @NotNull
    public final y0 b;

    @NotNull
    public final LinkedHashMap c;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a;

        @Nullable
        public hx.n b;

        @NotNull
        public Object c = kotlin.collections.i0.e();

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
        @NotNull
        public final Map<String, String> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "574467547") ? (Map) iSurgeon.surgeon$dispatch("574467547", new Object[]{this}) : this.c;
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1869816653") ? ((Boolean) iSurgeon.surgeon$dispatch("1869816653", new Object[]{this})).booleanValue() : this.a;
        }

        @Nullable
        public final hx.n c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "557887320") ? (hx.n) iSurgeon.surgeon$dispatch("557887320", new Object[]{this}) : this.b;
        }

        public final void d(@NotNull Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1991947349")) {
                iSurgeon.surgeon$dispatch("-1991947349", new Object[]{this, map});
            } else {
                this.c = map;
            }
        }

        public final void e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1245146593")) {
                iSurgeon.surgeon$dispatch("-1245146593", new Object[]{this, Boolean.TRUE});
            } else {
                this.a = true;
            }
        }

        public final void f(@Nullable hx.n nVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "643761832")) {
                iSurgeon.surgeon$dispatch("643761832", new Object[]{this, nVar});
            } else {
                this.b = nVar;
            }
        }
    }

    public v0() {
        this(0);
    }

    public final void a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1290414664")) {
            iSurgeon.surgeon$dispatch("-1290414664", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        a aVar = (a) this.c.get(Integer.valueOf(i));
        if (aVar == null) {
            return;
        }
        aVar.d(kotlin.collections.i0.e());
    }

    @Nullable
    public final hx.n b(int i, @NotNull hx.n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729629182")) {
            return (hx.n) iSurgeon.surgeon$dispatch("1729629182", new Object[]{this, Integer.valueOf(i), nVar});
        }
        kotlin.jvm.internal.i.f(nVar, "pkg");
        if (f(nVar) != i) {
            return null;
        }
        LinkedHashMap linkedHashMap = this.c;
        Integer numValueOf = Integer.valueOf(i);
        Object aVar = linkedHashMap.get(numValueOf);
        if (aVar == null) {
            aVar = new a();
            linkedHashMap.put(numValueOf, aVar);
        }
        a aVar2 = (a) aVar;
        if (aVar2.b()) {
            return null;
        }
        aVar2.e();
        aVar2.f(nVar);
        return nVar;
    }

    @Nullable
    public final hx.n c(int i, @NotNull hx.n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1546740735")) {
            return (hx.n) iSurgeon.surgeon$dispatch("1546740735", new Object[]{this, Integer.valueOf(i), nVar});
        }
        kotlin.jvm.internal.i.f(nVar, "pkg");
        if (f(nVar) != i) {
            return null;
        }
        LinkedHashMap linkedHashMap = this.c;
        Integer numValueOf = Integer.valueOf(i);
        Object aVar = linkedHashMap.get(numValueOf);
        if (aVar == null) {
            aVar = new a();
            linkedHashMap.put(numValueOf, aVar);
        }
        ((a) aVar).f(nVar);
        return nVar;
    }

    public final void d(int i, @NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1016971349")) {
            iSurgeon.surgeon$dispatch("-1016971349", new Object[]{this, Integer.valueOf(i), map});
            return;
        }
        a aVar = (a) this.c.get(Integer.valueOf(i));
        if (aVar == null) {
            return;
        }
        aVar.d(kotlin.collections.i0.m(aVar.a(), map));
    }

    @Nullable
    public final hx.n e(int i) {
        hx.n nVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1156588540")) {
            return (hx.n) iSurgeon.surgeon$dispatch("-1156588540", new Object[]{this, Integer.valueOf(i)});
        }
        a aVar = (a) this.c.get(Integer.valueOf(i));
        if (aVar == null || (nVarC = aVar.c()) == null) {
            return null;
        }
        return aVar.a().isEmpty() ? nVarC : hx.n.a(nVarC, kotlin.collections.i0.m(nVarC.c(), aVar.a()));
    }

    public final int f(hx.n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "649225103") ? ((Integer) iSurgeon.surgeon$dispatch("649225103", new Object[]{this, nVar})).intValue() : this.b.a(nVar.d(), this.a.a(nVar.b().e()));
    }

    public v0(int i) {
        x0 x0Var = new x0();
        y0 y0Var = new y0();
        this.a = x0Var;
        this.b = y0Var;
        this.c = new LinkedHashMap();
    }
}
