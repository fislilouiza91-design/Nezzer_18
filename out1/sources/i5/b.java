package i5;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHEOptimizeRootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.android.hybridengine.optimize.widget.AHEOptimizeScrollerWidgetNode;
import com.ahe.android.hybridengine.r;
import com.ahe.android.hybridengine.view.AHELinearLayoutManager;
import com.ahe.android.hybridengine.view.AHENativeRecyclerView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class b extends e5.f<AHENativeRecyclerView, f> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a extends RecyclerView.Adapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f13899a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e5.c f13900b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AHEOptimizeScrollerWidgetNode f13901c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f13902d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<AHEWidgetNode> f13903e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f13904f = false;

        /* JADX INFO: renamed from: i5.b$a$a, reason: collision with other inner class name */
        public static class C0136a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public AHEWidgetNode f13905a;
        }

        public a(@NonNull e5.c cVar) {
            this.f13900b = cVar;
            AHEOptimizeScrollerWidgetNode aHEOptimizeScrollerWidgetNode = (AHEOptimizeScrollerWidgetNode) cVar.i();
            this.f13901c = aHEOptimizeScrollerWidgetNode;
            if (aHEOptimizeScrollerWidgetNode != null) {
                this.f13899a = aHEOptimizeScrollerWidgetNode.getPipeline();
            }
            this.f13902d = (c) cVar.b();
            this.f13900b = cVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1439050143")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1439050143", new Object[]{this})).intValue();
            }
            List<AHEWidgetNode> list = this.f13903e;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final long getItemId(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1082925605") ? ((Long) iSurgeon.surgeon$dispatch("1082925605", new Object[]{this, Integer.valueOf(i10)})).longValue() : i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-187516792")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-187516792", new Object[]{this, Integer.valueOf(i10)})).intValue();
            }
            List<AHEWidgetNode> list = this.f13903e;
            return list.get(i10 % list.size()).getAutoId();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
            AHERuntimeContext aHERuntimeContextB;
            AHEWidgetNode aHEWidgetNodeP;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1182458376")) {
                iSurgeon.surgeon$dispatch("-1182458376", new Object[]{this, viewHolder, Integer.valueOf(i10)});
                return;
            }
            AHEWidgetNode aHEWidgetNodeP2 = p(i10);
            C0136a c0136a = (C0136a) viewHolder;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1663023535")) {
                aHERuntimeContextB = (AHERuntimeContext) iSurgeon2.surgeon$dispatch("1663023535", new Object[]{this, aHEWidgetNodeP2});
            } else {
                aHERuntimeContextB = aHEWidgetNodeP2.getAHERuntimeContext().b(aHEWidgetNodeP2);
                com.ahe.android.hybridengine.h hVar = new com.ahe.android.hybridengine.h(aHERuntimeContextB.m());
                hVar.f5155b = aHERuntimeContextB.k();
                aHERuntimeContextB.m0(hVar);
            }
            ViewGroup.LayoutParams layoutParams = c0136a.itemView.getLayoutParams();
            e5.c cVar = this.f13900b;
            RecyclerView recyclerView = (RecyclerView) cVar.d();
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            if (linearLayoutManager == null) {
                return;
            }
            if (layoutParams != null) {
                layoutParams.width = cVar.i().getLayoutWidth();
                layoutParams.height = cVar.i().getLayoutHeight();
            } else {
                layoutParams = new RecyclerView.LayoutParams(cVar.i().getLayoutWidth(), cVar.i().getLayoutHeight());
                c0136a.itemView.setLayoutParams(layoutParams);
            }
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-697935173")) {
                iSurgeon3.surgeon$dispatch("-697935173", new Object[]{this, recyclerView, Integer.valueOf(i10), layoutParams2});
            } else {
                LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) recyclerView.getLayoutManager();
                if (linearLayoutManager2 != null) {
                    AHEWidgetNode aHEWidgetNodeI = cVar.i();
                    if (linearLayoutManager2.getOrientation() == 0) {
                        if (i10 == 0) {
                            layoutParams2.setMargins(aHEWidgetNodeI.getPaddingLeft(), aHEWidgetNodeI.getPaddingTop(), 0, aHEWidgetNodeI.getPaddingBottom());
                        } else if (i10 == this.f13903e.size() - 1) {
                            layoutParams2.setMargins(0, aHEWidgetNodeI.getPaddingTop(), aHEWidgetNodeI.getPaddingRight(), aHEWidgetNodeI.getPaddingBottom());
                        } else {
                            layoutParams2.setMargins(0, aHEWidgetNodeI.getPaddingTop(), 0, aHEWidgetNodeI.getPaddingBottom());
                        }
                    } else if (i10 == 0) {
                        layoutParams2.setMargins(aHEWidgetNodeI.getPaddingLeft(), aHEWidgetNodeI.getPaddingTop(), aHEWidgetNodeI.getPaddingRight(), 0);
                    } else if (i10 == this.f13903e.size() - 1) {
                        layoutParams2.setMargins(aHEWidgetNodeI.getPaddingLeft(), 0, aHEWidgetNodeI.getPaddingRight(), aHEWidgetNodeI.getPaddingBottom());
                    } else {
                        layoutParams2.setMargins(aHEWidgetNodeI.getPaddingLeft(), 0, aHEWidgetNodeI.getPaddingRight(), 0);
                    }
                }
            }
            View view = viewHolder.itemView;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int orientation = linearLayoutManager.getOrientation();
                AHEOptimizeScrollerWidgetNode aHEOptimizeScrollerWidgetNode = this.f13901c;
                aHEWidgetNodeP = this.f13899a.p(aHEWidgetNodeP2, viewGroup, orientation, aHEOptimizeScrollerWidgetNode.getPath(), aHEOptimizeScrollerWidgetNode.getCssStyleSheet());
            } else {
                aHEWidgetNodeP = null;
            }
            if (aHERuntimeContextB.e0()) {
                AHEAppMonitor.i(aHERuntimeContextB.f(), true);
            }
            if (aHEWidgetNodeP != null) {
                c0136a.f13905a = aHEWidgetNodeP;
                this.f13902d.i(aHEWidgetNodeP, i10);
                AHEWidgetNode aHEWidgetNodeI2 = cVar.i();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1206531016")) {
                    iSurgeon4.surgeon$dispatch("-1206531016", new Object[]{this, aHEWidgetNodeI2});
                    return;
                }
                if (aHEWidgetNodeI2 != null && aHEWidgetNodeI2.getAHERuntimeContext() != null && aHEWidgetNodeI2.getAHERuntimeContext().W() != null && !this.f13904f) {
                    aHEWidgetNodeI2.getAHERuntimeContext().W().a(aHEWidgetNodeI2.getClass().getSimpleName() + aHEWidgetNodeI2.getUserId(), false);
                }
                this.f13904f = true;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1873541890") ? (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("-1873541890", new Object[]{this, viewGroup, Integer.valueOf(i10)}) : new C0136a(new AHEOptimizeRootView(this.f13900b.a()));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1173710269")) {
                iSurgeon.surgeon$dispatch("-1173710269", new Object[]{this, viewHolder});
                return;
            }
            if (viewHolder instanceof C0136a) {
                C0136a c0136a = (C0136a) viewHolder;
                if (c0136a.f13905a != null) {
                    this.f13902d.j(c0136a.f13905a, viewHolder.getAdapterPosition());
                }
            }
        }

        public AHEWidgetNode p(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "738009788") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("738009788", new Object[]{this, Integer.valueOf(i10)}) : this.f13903e.get(i10);
        }

        public final void q(List<AHEWidgetNode> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1938794176")) {
                iSurgeon.surgeon$dispatch("1938794176", new Object[]{this, list});
            } else {
                this.f13903e = list;
            }
        }
    }

    @Override // e5.f
    public final ViewGroup.LayoutParams a(AHEWidgetNode aHEWidgetNode) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1943414887")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("1943414887", new Object[]{this, aHEWidgetNode});
        }
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(aHEWidgetNode.getLayoutWidth(), aHEWidgetNode.getLayoutHeight());
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = aHEWidgetNode.getMarginLeft();
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = aHEWidgetNode.getMarginRight();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = aHEWidgetNode.getMarginTop();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = aHEWidgetNode.getMarginBottom();
        return layoutParams;
    }

    @Override // e5.f
    public e5.h b(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-311537462") ? (e5.h) iSurgeon.surgeon$dispatch("-311537462", new Object[]{this, cVar}) : new c(cVar);
    }

    @Override // e5.f
    public final e5.k c(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "430857761") ? (e5.k) iSurgeon.surgeon$dispatch("430857761", new Object[]{this, cVar}) : new e5.e(cVar);
    }

    @Override // e5.f
    public void f(e5.c cVar, p4.c cVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "479162375")) {
            iSurgeon.surgeon$dispatch("479162375", new Object[]{this, cVar, cVar2});
        } else {
            ((c) cVar.b()).f(cVar2);
        }
    }

    @Override // e5.f
    public void g(e5.c cVar, p4.c cVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1085076273")) {
            iSurgeon.surgeon$dispatch("-1085076273", new Object[]{this, cVar, cVar2});
        } else {
            ((c) cVar.b()).g(cVar2);
        }
    }

    @Override // e5.f
    public final void h(e5.c cVar, h5.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1626330670")) {
            iSurgeon.surgeon$dispatch("-1626330670", new Object[]{this, cVar, aVar});
        } else {
            super.h(cVar, aVar);
            ((c) cVar.b()).h((f) aVar);
        }
    }

    @Override // e5.f
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public f d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-484258401") ? (f) iSurgeon.surgeon$dispatch("-484258401", new Object[]{this}) : new f();
    }

    @Override // e5.f
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AHENativeRecyclerView e(e5.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1162372445") ? (AHENativeRecyclerView) iSurgeon.surgeon$dispatch("1162372445", new Object[]{this, cVar}) : new AHENativeRecyclerView(cVar.a());
    }

    public AHELinearLayoutManager o(Context context, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1072559542") ? (AHELinearLayoutManager) iSurgeon.surgeon$dispatch("-1072559542", new Object[]{this, context, fVar}) : new AHELinearLayoutManager(context);
    }

    public void p(e5.c cVar, AHENativeRecyclerView aHENativeRecyclerView, AHEOptimizeScrollerWidgetNode aHEOptimizeScrollerWidgetNode, f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2102364656")) {
            iSurgeon.surgeon$dispatch("-2102364656", new Object[]{this, cVar, aHENativeRecyclerView, aHEOptimizeScrollerWidgetNode, fVar});
            return;
        }
        a aVar = (a) aHENativeRecyclerView.getAdapter();
        if (aVar != null) {
            aVar.q(aHEOptimizeScrollerWidgetNode.getItemWidget());
            aVar.notifyDataSetChanged();
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        a aVar2 = InstrumentAPI.support(iSurgeon2, "646837928") ? (a) iSurgeon2.surgeon$dispatch("646837928", new Object[]{this, cVar}) : new a(cVar);
        aVar2.setHasStableIds(true);
        aVar2.q(aHEOptimizeScrollerWidgetNode.getItemWidget());
        aHENativeRecyclerView.setAdapter(aVar2);
    }

    @Override // e5.f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void l(e5.c cVar, AHENativeRecyclerView aHENativeRecyclerView, f fVar, f fVar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883049528")) {
            iSurgeon.surgeon$dispatch("1883049528", new Object[]{this, cVar, aHENativeRecyclerView, fVar, fVar2});
            return;
        }
        AHEOptimizeScrollerWidgetNode aHEOptimizeScrollerWidgetNode = (AHEOptimizeScrollerWidgetNode) cVar.i();
        if (aHEOptimizeScrollerWidgetNode == null) {
            return;
        }
        c cVar2 = (c) cVar.b();
        if (cVar2 != null) {
            if (!TextUtils.equals(fVar2.i(), fVar.i())) {
                cVar2.l(fVar2.i());
            }
            cVar2.n(fVar2.n(), fVar2);
            cVar2.m();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-391980267")) {
            iSurgeon2.surgeon$dispatch("-391980267", new Object[]{this, cVar, aHENativeRecyclerView});
        } else {
            AHEOptimizeScrollerWidgetNode aHEOptimizeScrollerWidgetNode2 = (AHEOptimizeScrollerWidgetNode) cVar.i();
            if (aHEOptimizeScrollerWidgetNode2 != null) {
                int minHeight = aHEOptimizeScrollerWidgetNode2.getMinHeight();
                if (minHeight != 0 && aHENativeRecyclerView.getMinimumHeight() != minHeight) {
                    aHENativeRecyclerView.setMinimumHeight(minHeight);
                }
                int minWidth = aHEOptimizeScrollerWidgetNode2.getMinWidth();
                if (minWidth != 0 && aHENativeRecyclerView.getMinimumWidth() != minWidth) {
                    aHENativeRecyclerView.setMinimumWidth(minWidth);
                }
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1847964170")) {
            iSurgeon3.surgeon$dispatch("1847964170", new Object[]{this, cVar, fVar2, aHENativeRecyclerView});
        } else {
            AHELinearLayoutManager aHELinearLayoutManagerO = (AHELinearLayoutManager) aHENativeRecyclerView.getLayoutManager();
            int iJ = fVar2.j();
            if (aHELinearLayoutManagerO == null) {
                aHELinearLayoutManagerO = o(cVar.a(), fVar2);
                aHENativeRecyclerView.setLayoutManager(aHELinearLayoutManagerO);
            }
            if (iJ == 1) {
                aHELinearLayoutManagerO.setOrientation(1);
            } else {
                aHELinearLayoutManagerO.setOrientation(0);
            }
            aHELinearLayoutManagerO.setItemPrefetchEnabled(fVar2.k());
            aHELinearLayoutManagerO.k(fVar2.m());
        }
        p(cVar, aHENativeRecyclerView, aHEOptimizeScrollerWidgetNode, fVar2);
    }
}
