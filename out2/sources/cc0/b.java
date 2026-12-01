package cc0;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.h;
import com.ahe.android.hybridengine.r;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.ahe.view.AHELoopViewLayoutWidgetNode;
import com.aliexpress.component.ahe.view.AHENativeLoopViewLayout;
import com.aliexpress.component.ahe.view.looper.AHELooperWrapperLayoutWidgetNode;
import java.util.ArrayList;
import p4.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends e5.d implements t5.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean b;
    public boolean c;
    public e d;
    public int e;
    public boolean f;
    public d g;
    public f h;
    public boolean i;
    public long j;
    public long k;
    public final a l;

    public class a extends AHENativeLoopViewLayout.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.b
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-949829233")) {
                iSurgeon.surgeon$dispatch("-949829233", new Object[]{this});
                return;
            }
            b bVar = b.this;
            if (bVar.i) {
                bVar.j();
            }
        }

        @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.b
        public final void b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1693028819")) {
                iSurgeon.surgeon$dispatch("-1693028819", new Object[]{this});
                return;
            }
            b bVar = b.this;
            if (bVar.i) {
                bVar.i();
            }
        }

        @Override // com.aliexpress.component.ahe.view.AHENativeLoopViewLayout.b
        public final void c(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "647300707")) {
                iSurgeon.surgeon$dispatch("647300707", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            b bVar = b.this;
            if (i == 0) {
                bVar.i();
            } else {
                bVar.j();
            }
        }
    }

    /* JADX INFO: renamed from: cc0.b$b, reason: collision with other inner class name */
    public class C0010b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0010b() {
        }

        public final long a(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1752163435")) {
                return ((Long) iSurgeon.surgeon$dispatch("1752163435", new Object[]{this, Long.valueOf(j)})).longValue();
            }
            b bVar = b.this;
            e eVar = bVar.d;
            return eVar == null ? j : eVar.b(bVar.k, j);
        }
    }

    public b(e5.c cVar) {
        super(cVar);
        this.c = false;
        this.l = new a();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1766961109")) {
            iSurgeon.surgeon$dispatch("-1766961109", new Object[]{this});
        } else {
            super.b();
        }
    }

    public final boolean c(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-956038520")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-956038520", new Object[]{this, cVar})).booleanValue();
        }
        if (cVar.b() == -7438709588925531183L) {
            if (this.i) {
                j();
                g();
                i();
            }
        } else if (cVar.b() == 6473672261527970920L && this.i) {
            k();
            j();
        }
        return super.c(cVar);
    }

    public final void d(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-232932632")) {
            iSurgeon.surgeon$dispatch("-232932632", new Object[]{this, cVar});
            return;
        }
        ((e5.d) this).a.c().a(cVar);
        if (this.i) {
            g();
            i();
        }
    }

    public final void e(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1487863396")) {
            iSurgeon.surgeon$dispatch("-1487863396", new Object[]{this, cVar});
            return;
        }
        ((e5.d) this).a.c().a(cVar);
        if (this.i) {
            j();
            k();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View, com.aliexpress.component.ahe.view.AHENativeLoopViewLayout] */
    public final void f(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-155236412")) {
            iSurgeon.surgeon$dispatch("-155236412", new Object[]{this, cVar});
            return;
        }
        if (this.c) {
            return;
        }
        this.c = true;
        ?? r0 = (AHENativeLoopViewLayout) ((e5.d) this).a.i().getNativeView();
        if (r0 == 0) {
            return;
        }
        this.i = cVar.l();
        this.j = cVar.k();
        this.k = cVar.j();
        r0.setTouchDelegateRect(r0.getMeasuredWidth(), r0.getMeasuredHeight());
        if (this.i) {
            g();
            i();
        } else {
            k();
            j();
        }
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049021902")) {
            iSurgeon.surgeon$dispatch("-1049021902", new Object[]{this});
            return;
        }
        if (this.b) {
            return;
        }
        e5.c cVar = ((e5.d) this).a;
        if (cVar.d() == null) {
            return;
        }
        this.b = true;
        ((AHENativeLoopViewLayout) cVar.d()).setLifecycleListener(this.l);
    }

    public final void h(c cVar) {
        r pipeline;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1792730378")) {
            iSurgeon.surgeon$dispatch("-1792730378", new Object[]{this, cVar});
            return;
        }
        e5.c cVar2 = ((e5.d) this).a;
        AHELooperWrapperLayoutWidgetNode aHELooperWrapperLayoutWidgetNodeI = cVar2.i();
        AHENativeLoopViewLayout aHENativeLoopViewLayout = (AHENativeLoopViewLayout) aHELooperWrapperLayoutWidgetNodeI.getNativeView();
        if (aHENativeLoopViewLayout == null || (pipeline = aHELooperWrapperLayoutWidgetNodeI.getPipeline()) == null || aHELooperWrapperLayoutWidgetNodeI.getEngine() == null) {
            return;
        }
        this.c = false;
        if (this.g == null) {
            d dVar = new d();
            dVar.c = new SparseArray<>();
            dVar.a = pipeline;
            dVar.d = cVar2;
            this.g = dVar;
        }
        this.g.h(aHELooperWrapperLayoutWidgetNodeI.getItemWidget());
        if (this.h == null) {
            AHEngine engine = aHELooperWrapperLayoutWidgetNodeI.getEngine();
            f fVar = new f();
            fVar.a = new Handler(Looper.getMainLooper());
            fVar.b = engine;
            this.h = fVar;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "493758566")) {
            iSurgeon2.surgeon$dispatch("493758566", new Object[]{this});
        } else {
            AHERootView aHERootViewT = cVar2.i().getAHERuntimeContext().T();
            if (aHERootViewT == null) {
                this.d = null;
            } else {
                e eVarA = e.a(aHERootViewT);
                this.d = eVarA;
                eVarA.c();
            }
        }
        aHENativeLoopViewLayout.bindData(this.g, this.e, cVar.i());
    }

    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-822747151")) {
            iSurgeon.surgeon$dispatch("-822747151", new Object[]{this});
            return;
        }
        e eVar = this.d;
        if (eVar == null || this.h == null || this.j <= 0 || this.f) {
            return;
        }
        this.f = true;
        eVar.d();
        this.h.b(this.d.b(this.k, this.j), this.j, new C0010b(), this);
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-251049457")) {
            iSurgeon.surgeon$dispatch("-251049457", new Object[]{this});
            return;
        }
        if (this.f) {
            e eVar = this.d;
            if (eVar != null) {
                eVar.e();
            }
            f fVar = this.h;
            if (fVar != null) {
                fVar.a();
            }
            this.f = false;
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068370869")) {
            iSurgeon.surgeon$dispatch("-2068370869", new Object[]{this});
        } else if (this.b) {
            this.b = false;
            ((AHENativeLoopViewLayout) ((e5.d) this).a.d()).setLifecycleListener(null);
        }
    }

    public final void onTimerCallback() {
        AHETemplateItem aHETemplateItemK;
        AHENativeLoopViewLayout aHENativeLoopViewLayout;
        e5.c cVar = ((e5.d) this).a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1259758683")) {
            iSurgeon.surgeon$dispatch("1259758683", new Object[]{this});
            return;
        }
        try {
            d dVar = this.g;
            if (dVar != null && dVar.c() >= 3 && cVar.d() != null && (aHENativeLoopViewLayout = (AHENativeLoopViewLayout) cVar.d()) != null) {
                aHENativeLoopViewLayout.roll();
                int i = this.e;
                this.e = 1 + i;
                AHEWidgetNode aHEWidgetNodeG = this.g.g(i);
                AHEWidgetNode aHEWidgetNodeG2 = this.g.g(this.e);
                if (aHEWidgetNodeG != null && aHEWidgetNodeG2 != null) {
                    aHEWidgetNodeG.sendBroadcastEvent(new q(AHELoopViewLayoutWidgetNode.AHELOOPVIEWLAYOUT_ONPAGEDISAPPEAR));
                    aHEWidgetNodeG2.sendBroadcastEvent(new q(AHELoopViewLayoutWidgetNode.AHELOOPVIEWLAYOUT_ONPAGEAPPEAR));
                    aHEWidgetNodeG.sendBroadcastEvent(new q(5388973340095122049L));
                    aHEWidgetNodeG2.sendBroadcastEvent(new q(5288671110273408574L));
                }
            }
        } catch (Throwable th) {
            AHERuntimeContext aHERuntimeContext = cVar.i().getAHERuntimeContext();
            String strB = "unknown";
            if (aHERuntimeContext != null) {
                AHEngine aHEngineE = aHERuntimeContext.v().e();
                strB = aHEngineE != null ? aHEngineE.b() : "unknown";
                aHETemplateItemK = aHERuntimeContext.k();
            } else {
                aHETemplateItemK = null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new h.a("AHELoopViewLayout", "catch_error", 150000, n4.a.a(th)));
            AHEngine.i(strB, aHETemplateItemK, arrayList);
        }
    }
}
