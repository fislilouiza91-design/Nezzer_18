package i5;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.view.AHENativeAutoLoopRecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l extends n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f13942p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13943q;

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AHENativeAutoLoopRecyclerView f13944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f13945b;

        public a(AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView, int i10) {
            this.f13944a = aHENativeAutoLoopRecyclerView;
            this.f13945b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1385763419")) {
                iSurgeon.surgeon$dispatch("1385763419", new Object[]{this});
            } else {
                this.f13944a.scrollToPosition(this.f13945b);
            }
        }
    }

    @Override // i5.n
    public final void b(f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1777949928")) {
            iSurgeon.surgeon$dispatch("1777949928", new Object[]{this, fVar});
            return;
        }
        super.b(fVar);
        this.f13943q = fVar.j();
        this.f13942p = ((k) fVar).f13938o;
    }

    @Override // i5.n, androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
        int measuredWidth;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1708456722")) {
            iSurgeon.surgeon$dispatch("-1708456722", new Object[]{this, recyclerView, Integer.valueOf(i10)});
            return;
        }
        super.onScrollStateChanged(recyclerView, i10);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) recyclerView;
        if (i10 != 0) {
            if (iFindFirstVisibleItemPosition == 0 && iFindLastVisibleItemPosition == 1 && i10 == 1) {
                aHENativeAutoLoopRecyclerView.setCurrentIndex(iFindFirstVisibleItemPosition);
                if (aHENativeAutoLoopRecyclerView.getOnPageChangeListener() != null) {
                    aHENativeAutoLoopRecyclerView.getOnPageChangeListener().onPageSelected(iFindFirstVisibleItemPosition);
                    return;
                }
                return;
            }
            return;
        }
        if (aHENativeAutoLoopRecyclerView.getCurrentIndex() == iFindFirstVisibleItemPosition || iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
            return;
        }
        aHENativeAutoLoopRecyclerView.setCurrentIndex(iFindFirstVisibleItemPosition);
        if (this.f13942p && !s5.c.e(new a(aHENativeAutoLoopRecyclerView, iFindFirstVisibleItemPosition))) {
            com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h("AHE");
            com.ahe.android.hybridengine.h.a aVar = new com.ahe.android.hybridengine.h.a("Render", "RENDER_ERROR", 200004);
            aVar.f5163e = androidx.appcompat.view.menu.c.a(iFindFirstVisibleItemPosition, "onScrollStateChanged state idle scrollToPosition failed, position =  ");
            hVar.f5156c.add(aVar);
            AHEAppMonitor.h(hVar);
        }
        if (aHENativeAutoLoopRecyclerView.getOnPageChangeListener() != null) {
            aHENativeAutoLoopRecyclerView.getOnPageChangeListener().onPageSelected(iFindFirstVisibleItemPosition);
        }
        if (this.f13943q != 0 || (measuredWidth = recyclerView.getMeasuredWidth()) == 0 || this.f13956j % measuredWidth == 0) {
            return;
        }
        int measuredWidth2 = recyclerView.getMeasuredWidth() * iFindFirstVisibleItemPosition;
        aHENativeAutoLoopRecyclerView.setScrolledX(measuredWidth2);
        aHENativeAutoLoopRecyclerView.setScrolledY(0);
        f(measuredWidth2);
        g(0);
        e(this.f13947a);
    }
}
