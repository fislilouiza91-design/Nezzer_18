package i5;

import android.content.Context;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.optimize.widget.AHEOptimizeScrollerWidgetNode;
import com.ahe.android.hybridengine.view.AHELinearLayoutManager;
import com.ahe.android.hybridengine.view.AHENativeAutoLoopRecyclerView;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.view.AHEScrollLinearLayoutManager;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a extends b.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // i5.b.a, androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1921002453")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1921002453", new Object[]{this})).intValue();
            }
            List<AHEWidgetNode> list = this.f13903e;
            if (list == null || list.size() == 0) {
                return 0;
            }
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }

        @Override // i5.b.a, androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1510948526")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1510948526", new Object[]{this, Integer.valueOf(i10)})).intValue();
            }
            List<AHEWidgetNode> list = this.f13903e;
            return list.get(i10 % list.size()).getAutoId();
        }

        @Override // i5.b.a
        public final AHEWidgetNode p(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2001563898") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-2001563898", new Object[]{this, Integer.valueOf(i10)}) : super.p(i10 % this.f13903e.size());
        }
    }

    @Override // i5.b, e5.f
    public final e5.h b(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-373887293")) {
            return (e5.h) iSurgeon.surgeon$dispatch("-373887293", new Object[]{this, cVar});
        }
        j jVar = new j(cVar);
        jVar.f13924h = false;
        return jVar;
    }

    @Override // i5.b, e5.f
    public final void f(e5.c cVar, p4.c cVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1742129088")) {
            iSurgeon.surgeon$dispatch("-1742129088", new Object[]{this, cVar, cVar2});
        } else {
            super.f(cVar, cVar2);
            ((j) cVar.b()).o();
        }
    }

    @Override // i5.b, e5.f
    public final void g(e5.c cVar, p4.c cVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1277046262")) {
            iSurgeon.surgeon$dispatch("1277046262", new Object[]{this, cVar, cVar2});
        } else {
            super.g(cVar, cVar2);
            ((j) cVar.b()).p();
        }
    }

    @Override // i5.b, e5.f
    /* JADX INFO: renamed from: m */
    public final f d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2068663256") ? (f) iSurgeon.surgeon$dispatch("2068663256", new Object[]{this}) : new k();
    }

    @Override // i5.b, e5.f
    /* JADX INFO: renamed from: n */
    public final AHENativeRecyclerView e(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1058919018")) {
            return (AHENativeRecyclerView) iSurgeon.surgeon$dispatch("-1058919018", new Object[]{this, cVar});
        }
        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = new AHENativeAutoLoopRecyclerView(cVar.a());
        aHENativeAutoLoopRecyclerView.setIsUseBroadcastReceiver(false);
        return aHENativeAutoLoopRecyclerView;
    }

    @Override // i5.b
    public final AHELinearLayoutManager o(Context context, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1415635837") ? (AHELinearLayoutManager) iSurgeon.surgeon$dispatch("-1415635837", new Object[]{this, context, fVar}) : new AHEScrollLinearLayoutManager(context, fVar.j());
    }

    @Override // i5.b
    public final void p(e5.c cVar, AHENativeRecyclerView aHENativeRecyclerView, AHEOptimizeScrollerWidgetNode aHEOptimizeScrollerWidgetNode, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "579885001")) {
            iSurgeon.surgeon$dispatch("579885001", new Object[]{this, cVar, aHENativeRecyclerView, aHEOptimizeScrollerWidgetNode, fVar});
            return;
        }
        RecyclerView.Adapter adapter = aHENativeRecyclerView.getAdapter();
        if (((k) fVar).f13931h) {
            if (adapter instanceof a) {
                a aVar = (a) adapter;
                aVar.q(aHEOptimizeScrollerWidgetNode.getItemWidget());
                aVar.notifyDataSetChanged();
                return;
            } else {
                a aVar2 = new a(cVar);
                aVar2.q(aHEOptimizeScrollerWidgetNode.getItemWidget());
                aHENativeRecyclerView.setAdapter(aVar2);
                return;
            }
        }
        if (adapter instanceof a) {
            aHENativeRecyclerView.setAdapter(null);
            b.a aVar3 = new b.a(cVar);
            aVar3.setHasStableIds(true);
            aVar3.q(aHEOptimizeScrollerWidgetNode.getItemWidget());
            aHENativeRecyclerView.setAdapter(aVar3);
            return;
        }
        if (adapter != null) {
            ((b.a) aHENativeRecyclerView.getAdapter()).q(aHEOptimizeScrollerWidgetNode.getItemWidget());
            adapter.notifyDataSetChanged();
        } else {
            b.a aVar4 = new b.a(cVar);
            aVar4.setHasStableIds(true);
            aVar4.q(aHEOptimizeScrollerWidgetNode.getItemWidget());
            aHENativeRecyclerView.setAdapter(aVar4);
        }
    }

    @Override // i5.b, e5.f
    /* JADX INFO: renamed from: q */
    public final void l(e5.c cVar, AHENativeRecyclerView aHENativeRecyclerView, f fVar, f fVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1724073313")) {
            iSurgeon.surgeon$dispatch("-1724073313", new Object[]{this, cVar, aHENativeRecyclerView, fVar, fVar2});
            return;
        }
        super.l(cVar, aHENativeRecyclerView, fVar, fVar2);
        AHENativeAutoLoopRecyclerView aHENativeAutoLoopRecyclerView = (AHENativeAutoLoopRecyclerView) aHENativeRecyclerView;
        k kVar = (k) fVar2;
        aHENativeAutoLoopRecyclerView.setOverrideCanScrollHorizontal(kVar.f13941r);
        aHENativeAutoLoopRecyclerView.setAEHybridXEngine(cVar.i().getEngine());
        aHENativeAutoLoopRecyclerView.setNestedType(kVar.f13935l);
        aHENativeAutoLoopRecyclerView.setInterceptMultipointTouch(kVar.f13940q);
        if (cVar.i() == null || cVar.i().getAHERuntimeContext() == null) {
            return;
        }
        AHERootView aHERootViewT = cVar.i().getAHERuntimeContext().T();
        if (aHERootViewT != null) {
            aHENativeAutoLoopRecyclerView.setNeedProcessViewLifeCycle(!aHERootViewT.hasAHERootViewLifeCycle());
        }
        ((j) cVar.b()).q(kVar.f13938o);
        aHENativeAutoLoopRecyclerView.setManualSwitchEnabled(kVar.f13932i);
        aHENativeAutoLoopRecyclerView.setAvoidIncessantScroll(kVar.f13936m);
        if (kVar.f13931h && kVar.f13934k > 0 && kVar.f13933j && kVar.m()) {
            aHENativeAutoLoopRecyclerView.setInterval(kVar.f13934k);
            aHENativeAutoLoopRecyclerView.setAutoPlay(true);
        }
    }
}
