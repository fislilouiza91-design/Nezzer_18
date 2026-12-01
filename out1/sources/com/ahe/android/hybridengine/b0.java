package com.ahe.android.hybridengine;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.v4.delegate.ANCHomeUltronAHEAdapterDelegate;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b0 extends i4.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ANCHomeUltronAHEAdapterDelegate.HomeHolder.b f5039h;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1730711686")) {
                iSurgeon.surgeon$dispatch("-1730711686", new Object[]{this});
            } else {
                b0 b0Var = b0.this;
                b0Var.f5039h.a(b0Var.a(), (Throwable) null);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f0 f5041a;

        public b(f0 f0Var) {
            this.f5041a = f0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "756801147")) {
                iSurgeon.surgeon$dispatch("756801147", new Object[]{this});
            } else {
                b0.this.f5039h.b(this.f5041a);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Throwable f5043a;

        public c(Throwable th2) {
            this.f5043a = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1050653316")) {
                iSurgeon.surgeon$dispatch("-1050653316", new Object[]{this});
            } else {
                b0 b0Var = b0.this;
                b0Var.f5039h.a(b0Var.a(), this.f5043a);
            }
        }
    }

    public b0(AHERuntimeContext aHERuntimeContext, AHERenderOptions aHERenderOptions, l0 l0Var, g gVar, j6.b bVar, ANCHomeUltronAHEAdapterDelegate.HomeHolder.b bVar2) {
        super(aHERuntimeContext, aHERenderOptions, l0Var, gVar, bVar);
        this.f5039h = bVar2;
    }

    @Override // i4.c, java.lang.Runnable
    public final void run() {
        ANCHomeUltronAHEAdapterDelegate.HomeHolder.b bVar = this.f5039h;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1787552659")) {
            iSurgeon.surgeon$dispatch("-1787552659", new Object[]{this});
            return;
        }
        try {
            AHERuntimeContext aHERuntimeContextA = a();
            if (aHERuntimeContextA == null) {
                return;
            }
            super.run();
            ThreadLocal<d0> threadLocal = i4.c.f13887g;
            d0 d0Var = threadLocal.get();
            g gVar = this.f13890c;
            if (d0Var == null || this.f13889b.f4772c != d0Var.c().f4772c) {
                d0 d0Var2 = new d0(gVar, new l0(gVar, AHEngine.p()));
                threadLocal.set(d0Var2);
                d0Var = d0Var2;
            }
            aHERuntimeContextA.n0(new WeakReference<>(d0Var));
            aHERuntimeContextA.V().f5141k = new WeakReference<>(new i4.e(aHERuntimeContextA.q().getApplicationContext()));
            AHERootView aHERootViewT = aHERuntimeContextA.T();
            if (aHERootViewT == null) {
                aHERootViewT = new AHERootView(aHERuntimeContextA.q());
            } else if (aHERootViewT.getParent() != null) {
                if (bVar != null) {
                    h.a aVar = new h.a("Pipeline", "Pipeline_Render", 30004);
                    aVar.f5163e = "Async render cannot use view that has added !";
                    aHERuntimeContextA.f4867k.f5156c.add(aVar);
                    bVar.a(aHERuntimeContextA, (Throwable) null);
                    return;
                }
                return;
            }
            aHERootViewT.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
            aHERootViewT.mTemplateItem = aHERuntimeContextA.k();
            if (gVar != null && gVar.e() != null) {
                aHERootViewT.setBindingXManagerWeakReference(gVar.e().f4894s);
                aHERootViewT.setAHEAnimationManagerWeakReference(gVar.e().f4895t);
            }
            aHERuntimeContextA.V().f5152v = new WeakReference<>(aHERootViewT);
            f0<AHERootView> f0VarM = d0Var.m(aHERootViewT, aHERuntimeContextA, -1, this.f13891d);
            this.f13892e = true;
            if (aHERuntimeContextA.W() != null) {
                aHERuntimeContextA.W().a(null, true);
            }
            if (f0VarM == null || f0VarM.f5124a == null || bVar == null) {
                return;
            }
            if (aHERuntimeContextA.e0()) {
                s5.c.n(new a());
            } else {
                s5.c.n(new b(f0VarM));
            }
        } catch (Throwable th2) {
            if (a() != null && !TextUtils.isEmpty(a().V().f5134d)) {
                AHEAppMonitor.k(a().V().f5134d, a().k(), "AsyncRender", "Pre_Render_3.0_Crash", 120003, n4.a.a(th2));
            }
            n4.a.b(th2);
            this.f13893f = true;
            if (bVar != null) {
                s5.c.n(new c(th2));
            }
        }
    }
}
