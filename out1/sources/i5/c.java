package i5;

import androidx.annotation.NonNull;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.optimize.widget.AHEOptimizeScrollerWidgetNode;
import com.ahe.android.hybridengine.view.AHENativeAutoLoopRecyclerView;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.widget.AHEScrollLayoutBase;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import p4.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c extends e5.d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f13906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AHEWidgetNode f13907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f13909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f13910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e5.e f13911g;

    public c(e5.c cVar) {
        super(cVar);
        this.f13909e = new q(AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_ON_PAGE_APPEAR);
        this.f13910f = new q(AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_ON_PAGE_DISAPPEAR);
        this.f13911g = (e5.e) cVar.c();
    }

    @Override // e5.d
    public void a(long j10, h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-351424968")) {
            iSurgeon.surgeon$dispatch("-351424968", new Object[]{this, Long.valueOf(j10), aVar});
        } else if (j10 == 5288751146867425108L || j10 == 9144262755562405950L || j10 == 2691126191158604142L) {
            d().b((f) aVar);
        }
    }

    @NonNull
    public final n d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1876929352")) {
            return (n) iSurgeon.surgeon$dispatch("1876929352", new Object[]{this});
        }
        e5.c cVar = this.f13039a;
        AHENativeRecyclerView aHENativeRecyclerView = (AHENativeRecyclerView) cVar.d();
        n lVar = (n) aHENativeRecyclerView.getTag(2131362112);
        if (lVar == null) {
            lVar = aHENativeRecyclerView instanceof AHENativeAutoLoopRecyclerView ? new l(cVar) : new n(cVar);
            aHENativeRecyclerView.addOnScrollListener(lVar);
            aHENativeRecyclerView.setTag(2131362112, lVar);
        }
        return lVar;
    }

    public void e(AHENativeRecyclerView aHENativeRecyclerView, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1309289493")) {
            iSurgeon.surgeon$dispatch("1309289493", new Object[]{this, aHENativeRecyclerView, fVar});
            return;
        }
        n nVar = (n) aHENativeRecyclerView.getTag(2131362112);
        if (nVar != null) {
            nVar.c(aHENativeRecyclerView);
        }
    }

    public final void f(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855620924")) {
            iSurgeon.surgeon$dispatch("-855620924", new Object[]{this, cVar});
            return;
        }
        ArrayList arrayList = this.f13906b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (AHEWidgetNode aHEWidgetNode : this.f13906b) {
            q qVar = new q(AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_ON_PAGE_APPEAR);
            qVar.e(false);
            qVar.f(aHEWidgetNode.getAHERuntimeContext().Y());
            aHEWidgetNode.sendBroadcastEvent(qVar);
        }
        ((e5.e) this.f13039a.c()).a(cVar);
    }

    public final void g(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-821945312")) {
            iSurgeon.surgeon$dispatch("-821945312", new Object[]{this, cVar});
            return;
        }
        ArrayList arrayList = this.f13906b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (AHEWidgetNode aHEWidgetNode : this.f13906b) {
            q qVar = new q(AHEScrollLayoutBase.AHE_SCROLL_LAYOUT_BASE_ON_PAGE_DISAPPEAR);
            qVar.e(false);
            qVar.f(aHEWidgetNode.getAHERuntimeContext().Y());
            aHEWidgetNode.sendBroadcastEvent(qVar);
        }
        ((e5.e) this.f13039a.c()).a(cVar);
    }

    public final void h(f fVar) {
        AHEOptimizeScrollerWidgetNode aHEOptimizeScrollerWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-737763150")) {
            iSurgeon.surgeon$dispatch("-737763150", new Object[]{this, fVar});
            return;
        }
        if (this.f13908d) {
            e5.c cVar = this.f13039a;
            AHENativeRecyclerView aHENativeRecyclerView = (AHENativeRecyclerView) cVar.d();
            if (aHENativeRecyclerView != null) {
                if (fVar.f13918e > -1) {
                    if (fVar.j() == 0) {
                        aHENativeRecyclerView.needScrollAfterLayout(fVar.f13918e, 0, aHENativeRecyclerView.computeHorizontalScrollRange(), 0);
                    } else {
                        aHENativeRecyclerView.needScrollAfterLayout(0, fVar.f13918e, 0, aHENativeRecyclerView.computeHorizontalScrollRange());
                    }
                }
                if (cVar.i() != null && (cVar.i() instanceof AHEOptimizeScrollerWidgetNode) && (aHEOptimizeScrollerWidgetNode = (AHEOptimizeScrollerWidgetNode) cVar.i()) != null) {
                    List<AHEWidgetNode> itemWidget = aHEOptimizeScrollerWidgetNode.getItemWidget();
                    AHERuntimeContext aHERuntimeContext = aHEOptimizeScrollerWidgetNode.getAHERuntimeContext();
                    if (itemWidget != null && !itemWidget.isEmpty() && aHERuntimeContext != null && aHERuntimeContext.W() != null) {
                        aHERuntimeContext.W().c(aHEOptimizeScrollerWidgetNode.getClass().getSimpleName() + aHEOptimizeScrollerWidgetNode.getUserId());
                    }
                }
                e(aHENativeRecyclerView, fVar);
                this.f13908d = false;
            }
        }
    }

    public final void i(AHEWidgetNode aHEWidgetNode, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "374360271")) {
            iSurgeon.surgeon$dispatch("374360271", new Object[]{this, Integer.valueOf(i10), aHEWidgetNode});
            return;
        }
        q qVar = this.f13909e;
        qVar.f(i10);
        if (aHEWidgetNode.getBindingXExecutingMap() != null) {
            aHEWidgetNode.getBindingXExecutingMap().clear();
        }
        ((e5.e) this.f13039a.c()).a(qVar);
        aHEWidgetNode.sendBroadcastEvent(qVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-271957691")) {
            iSurgeon2.surgeon$dispatch("-271957691", new Object[]{this, aHEWidgetNode});
            return;
        }
        if (this.f13906b == null) {
            this.f13906b = new ArrayList();
        }
        this.f13906b.add(aHEWidgetNode);
    }

    public final void j(AHEWidgetNode aHEWidgetNode, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-165129655")) {
            iSurgeon.surgeon$dispatch("-165129655", new Object[]{this, Integer.valueOf(i10), aHEWidgetNode});
            return;
        }
        q qVar = this.f13910f;
        qVar.f(i10);
        ((e5.e) this.f13039a.c()).a(qVar);
        aHEWidgetNode.sendBroadcastEvent(qVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-961019628")) {
            iSurgeon2.surgeon$dispatch("-961019628", new Object[]{this, aHEWidgetNode});
            return;
        }
        ArrayList arrayList = this.f13906b;
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        this.f13906b.remove(aHEWidgetNode);
    }

    public final void k(p4.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2117213526")) {
            iSurgeon.surgeon$dispatch("-2117213526", new Object[]{this, cVar});
            return;
        }
        AHEWidgetNode aHEWidgetNode = this.f13907c;
        if (aHEWidgetNode != null) {
            aHEWidgetNode.postEvent(cVar);
        }
        e5.e eVar = this.f13911g;
        if (eVar != null) {
            eVar.a(cVar);
        }
    }

    public final void l(String str) {
        AHEWidgetNode aHEWidgetNodeI;
        AHEWidgetNode parentWidget;
        e5.a aVar;
        AHEWidgetNode aHEWidgetNode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1814121663")) {
            iSurgeon.surgeon$dispatch("-1814121663", new Object[]{this, str});
            return;
        }
        if (this.f13907c == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1943849509")) {
                aHEWidgetNode = (AHEWidgetNode) iSurgeon2.surgeon$dispatch("1943849509", new Object[]{this, str});
            } else if (str == null || (aHEWidgetNodeI = this.f13039a.i()) == null || (parentWidget = aHEWidgetNodeI.getParentWidget()) == null) {
                aHEWidgetNode = null;
            } else {
                for (AHEWidgetNode aHEWidgetNode2 : parentWidget.getChildren()) {
                    androidx.collection.e<e5.a> constAttributeMap = aHEWidgetNode2.getConstAttributeMap();
                    if (constAttributeMap != null && (aVar = constAttributeMap.get(10297924263834610L)) != null && str.equals(aVar.f13037e)) {
                        aHEWidgetNode = aHEWidgetNode2;
                    }
                }
                aHEWidgetNode = null;
            }
            this.f13907c = aHEWidgetNode;
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174105866")) {
            iSurgeon.surgeon$dispatch("174105866", new Object[]{this, Boolean.TRUE});
        } else {
            this.f13908d = true;
        }
    }

    public final void n(boolean z10, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1996218285")) {
            iSurgeon.surgeon$dispatch("1996218285", new Object[]{this, Boolean.valueOf(z10), fVar});
            return;
        }
        AHEWidgetNode aHEWidgetNode = this.f13907c;
        if (aHEWidgetNode != null) {
            if (!z10) {
                aHEWidgetNode.setRealVisibility(2);
            } else {
                aHEWidgetNode.setRealVisibility(0);
                d().b(fVar);
            }
        }
    }
}
