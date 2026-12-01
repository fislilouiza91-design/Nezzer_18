package i5;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.optimize.widget.AHEOptimizeScrollerWidgetNode;
import com.ahe.android.hybridengine.view.AHENativeAutoLoopRecyclerView;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.view.AHEScrollLinearLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j extends i5.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13924h;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHENativeAutoLoopRecyclerView f13925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f13926b;

        public a(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView, int i10) {
            this.f13925a = aHENativeAutoLoopRecyclerView;
            this.f13926b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "664574088")) {
                iSurgeon.surgeon$dispatch("664574088", new Object[]{this});
            } else {
                this.f13925a.scrollToPosition(this.f13926b);
            }
        }
    }

    public class b implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHENativeAutoLoopRecyclerView f13927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f13928b;

        public b(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView, int i10) {
            this.f13927a = aHENativeAutoLoopRecyclerView;
            this.f13928b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1142880375")) {
                iSurgeon.surgeon$dispatch("-1142880375", new Object[]{this});
            } else {
                this.f13927a.scrollToPosition(this.f13928b);
            }
        }
    }

    public class c implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f13929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n f13930b;

        public c(int i10, n nVar) {
            this.f13929a = i10;
            this.f13930b = nVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1344632458")) {
                iSurgeon.surgeon$dispatch("1344632458", new Object[]{this});
                return;
            }
            int i10 = this.f13929a;
            n nVar = this.f13930b;
            if (i10 == 0) {
                nVar.f(1);
                nVar.d("scrolling");
                nVar.f(0);
            }
            nVar.d("scrolling");
        }
    }

    @Override // i5.c, e5.d
    public final void a(long j10, h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283023905")) {
            iSurgeon.surgeon$dispatch("-1283023905", new Object[]{this, Long.valueOf(j10), aVar});
            return;
        }
        super.a(j10, aVar);
        if (j10 == -8975195222378757716L) {
            e5.c cVar = this.f13039a;
            if (cVar.d() instanceof AHENativeAutoLoopRecyclerView) {
                AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) cVar.d();
                k kVar = (k) aVar;
                if (aHENativeAutoLoopRecyclerView.getOnPageChangeListener() == null) {
                    aHENativeAutoLoopRecyclerView.setOnPageChangeListener(new o(kVar, cVar));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0095  */
    @Override // i5.c
    public final void e(AHENativeRecyclerView aHENativeRecyclerView, f fVar) {
        int size;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1217476156")) {
            iSurgeon.surgeon$dispatch("1217476156", new Object[]{this, aHENativeRecyclerView, fVar});
            return;
        }
        super.e(aHENativeRecyclerView, fVar);
        e5.c cVar = this.f13039a;
        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) cVar.d();
        AHEScrollLinearLayoutManager aHEScrollLinearLayoutManager = (AHEScrollLinearLayoutManager) aHENativeAutoLoopRecyclerView.getLayoutManager();
        if (aHEScrollLinearLayoutManager != null) {
            if (aHEScrollLinearLayoutManager.getOrientation() == 1) {
                aHEScrollLinearLayoutManager.l(aHENativeAutoLoopRecyclerView.getMeasuredHeight());
            } else {
                aHEScrollLinearLayoutManager.l(aHENativeAutoLoopRecyclerView.getMeasuredWidth());
            }
        }
        k kVar = (k) fVar;
        int iR = cVar.i().getAHERuntimeContext().R();
        int iO = kVar.o();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1878833105")) {
            iO = ((Integer) iSurgeon2.surgeon$dispatch("-1878833105", new Object[]{this, cVar, Integer.valueOf(iO), kVar})).intValue();
        } else {
            if (cVar.i() instanceof AHEOptimizeScrollerWidgetNode) {
                AHEOptimizeScrollerWidgetNode aHEOptimizeScrollerWidgetNode = (AHEOptimizeScrollerWidgetNode) cVar.i();
                if (aHEOptimizeScrollerWidgetNode.getItemWidget() != null) {
                    size = aHEOptimizeScrollerWidgetNode.getItemWidget().size();
                } else {
                    size = 0;
                }
            } else {
                size = 0;
            }
            if (kVar.f13931h) {
                iO = size != 0 ? iO + ((536870911 / size) * size) : 0;
            }
        }
        if (kVar.f13937n && iR == 2) {
            return;
        }
        aHENativeAutoLoopRecyclerView.setCurrentIndex(iO);
        if (kVar.f13931h) {
            boolean zE = s5.c.e(new a(aHENativeAutoLoopRecyclerView, iO));
            if (this.f13924h && !zE) {
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AHE");
                com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "RENDER_ERROR", 200003);
                aVar.f5163e = androidx.appcompat.view.menu.c.a(iO, "onRenderView scrollToPosition failed, targetIndex = ");
                hVar.f5156c.add(aVar);
                AHEAppMonitor.h(hVar);
            }
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "804435226")) {
                iSurgeon3.surgeon$dispatch("804435226", new Object[]{this, aHENativeAutoLoopRecyclerView, Integer.valueOf(iO), kVar});
            } else if (iO > 0) {
                n nVar = (n) aHENativeAutoLoopRecyclerView.getTag(2131362112);
                if (kVar.j() == 0) {
                    aHENativeAutoLoopRecyclerView.needScrollAfterLayout(aHENativeAutoLoopRecyclerView.getMeasuredWidth() * iO, 0, aHENativeAutoLoopRecyclerView.computeHorizontalScrollRange(), 0);
                    s5.c.e(new h(nVar));
                } else {
                    s5.c.e(new i(aHENativeAutoLoopRecyclerView, iO));
                }
            }
        }
        AHENativeAutoLoopRecyclerView.b onPageChangeListener = aHENativeAutoLoopRecyclerView.getOnPageChangeListener();
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(iO);
        }
        if (kVar.f13931h && kVar.f13934k > 0 && kVar.f13933j && kVar.m()) {
            aHENativeAutoLoopRecyclerView.startTimer();
        } else {
            aHENativeAutoLoopRecyclerView.stopTimer();
            aHENativeAutoLoopRecyclerView.setAutoPlay(false);
        }
    }

    public final void o() {
        AHERootView aHERootViewT;
        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView;
        int measuredWidth;
        int scrolledX;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12275714")) {
            iSurgeon.surgeon$dispatch("12275714", new Object[]{this});
            return;
        }
        e5.c cVar = this.f13039a;
        if (cVar.i() == null || cVar.i().getAHERuntimeContext() == null || (aHERootViewT = cVar.i().getAHERuntimeContext().T()) == null || !aHERootViewT.hasAHERootViewLifeCycle() || (aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) cVar.d()) == null) {
            return;
        }
        aHENativeAutoLoopRecyclerView.setNeedProcessViewLifeCycle(false);
        aHENativeAutoLoopRecyclerView.startTimer();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) aHENativeAutoLoopRecyclerView.getLayoutManager();
        if (linearLayoutManager == null || aHENativeAutoLoopRecyclerView.isAutoPlay() || linearLayoutManager.getOrientation() != 0 || aHENativeAutoLoopRecyclerView.isNeedScrollAfterLayout() || (measuredWidth = aHENativeAutoLoopRecyclerView.getMeasuredWidth()) < 0 || (scrolledX = aHENativeAutoLoopRecyclerView.getScrolledX() % measuredWidth) == 0) {
            return;
        }
        int i10 = measuredWidth / 2;
        int scrolledX2 = aHENativeAutoLoopRecyclerView.getScrolledX() / measuredWidth;
        if (scrolledX > i10) {
            aHENativeAutoLoopRecyclerView.scrollBy(measuredWidth - scrolledX, 0);
            scrolledX2++;
        } else {
            aHENativeAutoLoopRecyclerView.scrollBy(-scrolledX, 0);
        }
        aHENativeAutoLoopRecyclerView.setCurrentIndex(scrolledX2);
        if (this.f13924h && !s5.c.e(new b(aHENativeAutoLoopRecyclerView, scrolledX2))) {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AHE");
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "RENDER_ERROR", 200005);
            aVar.f5163e = androidx.appcompat.view.menu.c.a(scrolledX2, "onAppear correct index scrollToPosition failed, position =  ");
            hVar.f5156c.add(aVar);
            AHEAppMonitor.h(hVar);
        }
        if (aHENativeAutoLoopRecyclerView.getOnPageChangeListener() != null) {
            aHENativeAutoLoopRecyclerView.getOnPageChangeListener().onPageSelected(scrolledX2);
        }
        n nVar = (n) aHENativeAutoLoopRecyclerView.getTag(2131362112);
        if (nVar == null) {
            return;
        }
        s5.c.e(new c(scrolledX2, nVar));
    }

    public final void p() {
        AHERootView aHERootViewT;
        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-838762640")) {
            iSurgeon.surgeon$dispatch("-838762640", new Object[]{this});
            return;
        }
        e5.c cVar = this.f13039a;
        if (cVar.i() == null || cVar.i().getAHERuntimeContext() == null || (aHERootViewT = cVar.i().getAHERuntimeContext().T()) == null || !aHERootViewT.hasAHERootViewLifeCycle() || (aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) cVar.d()) == null) {
            return;
        }
        aHENativeAutoLoopRecyclerView.setNeedProcessViewLifeCycle(false);
        try {
            aHENativeAutoLoopRecyclerView.stopTimer();
            if (aHENativeAutoLoopRecyclerView.getLayoutManager() != null) {
                aHENativeAutoLoopRecyclerView.setSaveInstanceState(aHENativeAutoLoopRecyclerView.getLayoutManager().onSaveInstanceState());
            }
        } catch (Throwable th2) {
            n4.a.b(th2);
        }
    }

    public final void q(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1141863449")) {
            iSurgeon.surgeon$dispatch("-1141863449", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f13924h = z10;
        }
    }
}
