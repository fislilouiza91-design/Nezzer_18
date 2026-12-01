package com.ahe.android.hybridengine;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class w extends i4.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i4.a<Void> f5502h;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-45602994")) {
                iSurgeon.surgeon$dispatch("-45602994", new Object[]{this});
            } else {
                w wVar = w.this;
                wVar.f5502h.a(wVar.a(), null);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1853057457")) {
                iSurgeon.surgeon$dispatch("-1853057457", new Object[]{this});
            } else {
                w.this.f5502h.b(null);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Throwable f5505a;

        public c(Throwable th2) {
            this.f5505a = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "634455376")) {
                iSurgeon.surgeon$dispatch("634455376", new Object[]{this});
            } else {
                w wVar = w.this;
                wVar.f5502h.a(wVar.a(), this.f5505a);
            }
        }
    }

    public w(AHERuntimeContext aHERuntimeContext, AHERenderOptions aHERenderOptions, l0 l0Var, g gVar, j6.b bVar, i4.a aVar) {
        super(aHERuntimeContext, aHERenderOptions, l0Var, gVar, bVar);
        this.f5502h = aVar;
    }

    @Override // i4.c, java.lang.Runnable
    public final void run() {
        d0 d0Var;
        i4.a<Void> aVar = this.f5502h;
        g gVar = this.f13890c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815315265")) {
            iSurgeon.surgeon$dispatch("815315265", new Object[]{this});
            return;
        }
        AHERuntimeContext aHERuntimeContextA = a();
        if (aHERuntimeContextA == null) {
            return;
        }
        super.run();
        try {
            ThreadLocal<d0> threadLocal = i4.c.f13887g;
            d0 d0Var2 = threadLocal.get();
            if (d0Var2 == null || this.f13889b.f4772c != d0Var2.c().f4772c) {
                d0Var = new d0(gVar, new l0(gVar, AHEngine.p()));
                threadLocal.set(d0Var);
            } else {
                d0Var = d0Var2;
            }
            if (AHEngine.y()) {
                b5.a.n("prefetchTemplate start ", aHERuntimeContextA.k().name, Long.valueOf(aHERuntimeContextA.k().version), Integer.valueOf(aHERuntimeContextA.t().hashCode()));
            }
            aHERuntimeContextA.n0(new WeakReference<>(d0Var));
            d0Var.n(null, null, null, aHERuntimeContextA, this.f13891d);
            this.f13892e = true;
            if (AHEngine.y()) {
                b5.a.n("prefetchTemplate end ", aHERuntimeContextA.k().name, Long.valueOf(aHERuntimeContextA.k().version), Integer.valueOf(aHERuntimeContextA.t().hashCode()), "\n ");
            }
            if (aVar != null) {
                if (aHERuntimeContextA.e0()) {
                    s5.c.n(new a());
                } else {
                    s5.c.n(new b());
                }
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
            this.f13893f = true;
            if (aVar != null) {
                s5.c.n(new c(th2));
            }
        }
    }
}
