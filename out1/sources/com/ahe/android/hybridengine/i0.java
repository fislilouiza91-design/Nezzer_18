package com.ahe.android.hybridengine;

import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i0 extends h0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.ahe.android.hybridengine.widget.recycler.f.b f5172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f5173i;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1044042720")) {
                iSurgeon.surgeon$dispatch("-1044042720", new Object[]{this});
            } else {
                i0 i0Var = i0.this;
                i0Var.f5172h.b(i0Var.f5165a);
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
            if (InstrumentAPI.support(iSurgeon, "1443470113")) {
                iSurgeon.surgeon$dispatch("1443470113", new Object[]{this});
            } else {
                i0 i0Var = i0.this;
                i0Var.f5172h.a(i0Var.f5165a, null);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Throwable f5176a;

        public c(Throwable th2) {
            this.f5176a = th2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-363984350")) {
                iSurgeon.surgeon$dispatch("-363984350", new Object[]{this});
            } else {
                i0 i0Var = i0.this;
                i0Var.f5172h.a(i0Var.f5165a, this.f5176a);
            }
        }
    }

    public i0() {
        throw null;
    }

    @Override // com.ahe.android.hybridengine.h0
    public final void b() {
        AHERenderOptions aHERenderOptions = this.f5169e;
        com.ahe.android.hybridengine.widget.recycler.f.b bVar = this.f5172h;
        AHERuntimeContext aHERuntimeContext = this.f5165a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460599603")) {
            iSurgeon.surgeon$dispatch("-1460599603", new Object[]{this});
            return;
        }
        try {
            a().h(aHERuntimeContext.b0(), null, this.f5170f.get(), this.f5165a, this.f5169e);
            this.f5166b = true;
            if (bVar == null || aHERenderOptions.k()) {
                return;
            }
            if (aHERuntimeContext.e0()) {
                this.f5173i = new b();
            } else {
                d(aHERuntimeContext.b0());
                this.f5173i = new a();
            }
            s5.c.n(this.f5173i);
        } catch (Throwable th2) {
            n4.a.b(th2);
            this.f5166b = true;
            if (bVar == null || aHERenderOptions.k()) {
                return;
            }
            c cVar = new c(th2);
            this.f5173i = cVar;
            s5.c.n(cVar);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574055790")) {
            iSurgeon.surgeon$dispatch("-1574055790", new Object[]{this});
            return;
        }
        Runnable runnable = this.f5173i;
        if (runnable != null) {
            s5.c.a(runnable);
        }
        this.f5169e.n();
        this.f5166b = true;
    }

    public final void d(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000673509")) {
            iSurgeon.surgeon$dispatch("-2000673509", new Object[]{this, aHEWidgetNode});
            return;
        }
        if (aHEWidgetNode == 0) {
            return;
        }
        try {
            if (aHEWidgetNode instanceof d1) {
                ((d1) aHEWidgetNode).onPrefetchSuccess();
            }
            if (aHEWidgetNode.getChildren() == null || aHEWidgetNode.getChildren().isEmpty()) {
                return;
            }
            Iterator<AHEWidgetNode> it = aHEWidgetNode.getChildren().iterator();
            while (it.hasNext()) {
                d(it.next());
            }
        } catch (Throwable th2) {
            h hVar = new h(this.f5165a.m());
            h.a aVar = new h.a("Engine", "Engine_Render", 233001);
            aVar.f5163e = n4.a.a(th2);
            hVar.f5156c.add(aVar);
            AHEAppMonitor.h(hVar);
        }
    }
}
