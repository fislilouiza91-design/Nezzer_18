package com.ahe.android.hybridengine;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v extends i4.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i4.a<f0<AHERootView>> f5350h;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1353213491")) {
                iSurgeon.surgeon$dispatch("-1353213491", new Object[]{this});
            } else {
                v vVar = v.this;
                vVar.f5350h.a(vVar.a(), null);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f0 f5352a;

        public b(f0 f0Var) {
            this.f5352a = f0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1134299342")) {
                iSurgeon.surgeon$dispatch("1134299342", new Object[]{this});
            } else {
                v.this.f5350h.b(this.f5352a);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Throwable f5354a;

        public c(Throwable th2) {
            this.f5354a = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-673155121")) {
                iSurgeon.surgeon$dispatch("-673155121", new Object[]{this});
            } else {
                v vVar = v.this;
                vVar.f5350h.a(vVar.a(), this.f5354a);
            }
        }
    }

    public v(AHERuntimeContext aHERuntimeContext, AHERenderOptions aHERenderOptions, l0 l0Var, g gVar, j6.b bVar, i4.a aVar) {
        super(aHERuntimeContext, aHERenderOptions, l0Var, gVar, bVar);
        this.f5350h = aVar;
    }

    public static void b(AHERuntimeContext aHERuntimeContext, AHEEngineConfig aHEEngineConfig, AHERenderOptions aHERenderOptions, d0 d0Var, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-534692662")) {
            iSurgeon.surgeon$dispatch("-534692662", new Object[]{aHERuntimeContext, aHEEngineConfig, aHERenderOptions, d0Var, gVar});
            return;
        }
        AHERootView aHERootView = new AHERootView(aHERuntimeContext.q());
        aHERootView.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        aHERootView.mTemplateItem = aHERuntimeContext.k();
        if (gVar != null && gVar.e() != null) {
            aHERootView.setBindingXManagerWeakReference(gVar.e().f4894s);
        }
        aHERuntimeContext.V().f5152v = new WeakReference<>(aHERootView);
        f0<AHERootView> f0VarM = d0Var.m(aHERootView, aHERuntimeContext, -1, aHERenderOptions);
        if (f0VarM == null || f0VarM.f5124a == null) {
            return;
        }
        i4.d.d().b(f0VarM.f5124a, aHERuntimeContext.k(), aHEEngineConfig.f4770a);
    }

    @Override // i4.c, java.lang.Runnable
    public final void run() {
        AHEngine aHEngineE;
        AHERuntimeContext aHERuntimeContextZ;
        i4.a<f0<AHERootView>> aVar = this.f5350h;
        AHERenderOptions aHERenderOptions = this.f13891d;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9486208")) {
            iSurgeon.surgeon$dispatch("9486208", new Object[]{this});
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
            AHEEngineConfig aHEEngineConfig = this.f13889b;
            g gVar = this.f13890c;
            if (d0Var == null || aHEEngineConfig.f4772c != d0Var.c().f4772c) {
                d0 d0Var2 = new d0(gVar, new l0(gVar, AHEngine.p()));
                threadLocal.set(d0Var2);
                d0Var = d0Var2;
            }
            aHERuntimeContextA.n0(new WeakReference<>(d0Var));
            aHERuntimeContextA.V().f5141k = new WeakReference<>(new i4.e(aHERuntimeContextA.q().getApplicationContext()));
            if (aHERenderOptions.e() != 0) {
                for (int i10 = 0; i10 < aHERenderOptions.e(); i10++) {
                    AHERenderOptions aHERenderOptions2 = this.f13891d;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-640588280")) {
                        aHERuntimeContextZ = (AHERuntimeContext) iSurgeon2.surgeon$dispatch("-640588280", new Object[]{aHERuntimeContextA, aHERenderOptions2, d0Var});
                    } else {
                        g gVarV = aHERuntimeContextA.v();
                        if (gVarV == null || (aHEngineE = gVarV.e()) == null) {
                            aHERuntimeContextZ = null;
                        } else {
                            try {
                                d0 d0Var3 = d0Var;
                                try {
                                    aHERuntimeContextZ = aHEngineE.z(new i4.e(AHEngine.p()), null, aHERuntimeContextA.k(), aHERuntimeContextA.t(), d0Var3, aHERenderOptions2);
                                } catch (Throwable unused) {
                                    d0Var = d0Var3;
                                    aHERuntimeContextZ = null;
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                    if (aHERuntimeContextZ != null) {
                        b(aHERuntimeContextZ, aHEEngineConfig, aHERenderOptions, d0Var, gVar);
                    }
                }
                this.f13892e = true;
                return;
            }
            AHERootView aHERootView = new AHERootView(aHERuntimeContextA.q());
            aHERootView.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
            aHERootView.mTemplateItem = aHERuntimeContextA.k();
            if (gVar != null && gVar.e() != null) {
                aHERootView.setBindingXManagerWeakReference(gVar.e().f4894s);
                aHERootView.setAHEAnimationManagerWeakReference(gVar.e().f4895t);
            }
            aHERuntimeContextA.V().f5152v = new WeakReference<>(aHERootView);
            f0<AHERootView> f0VarM = d0Var.m(aHERootView, aHERuntimeContextA, -1, aHERenderOptions);
            this.f13892e = true;
            if (f0VarM == null || f0VarM.f5124a == null) {
                return;
            }
            i4.d.d().b(f0VarM.f5124a, aHERuntimeContextA.k(), aHEEngineConfig.f4770a);
            if (aVar != null) {
                if (aHERuntimeContextA.e0()) {
                    s5.c.n(new a());
                } else {
                    s5.c.n(new b(f0VarM));
                }
            }
        } catch (Throwable th2) {
            if (a() != null && !TextUtils.isEmpty(a().V().f5134d)) {
                AHEAppMonitor.k(a().V().f5134d, a().k(), "AsyncRender", "Pre_Render_3.0_Crash", 120003, n4.a.a(th2));
            }
            n4.a.b(th2);
            this.f13893f = true;
            if (aVar != null) {
                s5.c.n(new c(th2));
            }
        }
    }
}
