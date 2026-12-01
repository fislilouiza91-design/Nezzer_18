package com.ahe.android.hybridengine.widget.recycler;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b extends RecyclerView.Adapter implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5886a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5887b = new ArrayList();

    public class a extends RecyclerView.AdapterDataObserver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f5888a;

        public a(h hVar) {
            this.f5888a = hVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "201572154")) {
                iSurgeon.surgeon$dispatch("201572154", new Object[]{this});
            } else {
                this.f5888a.s();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1476047150")) {
                iSurgeon.surgeon$dispatch("-1476047150", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            } else {
                super.onItemRangeChanged(i10, i11);
                this.f5888a.s();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "234552364")) {
                iSurgeon.surgeon$dispatch("234552364", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            } else {
                super.onItemRangeInserted(i10, i11);
                this.f5888a.s();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i10, int i11, int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1266368784")) {
                iSurgeon.surgeon$dispatch("-1266368784", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)});
            } else {
                super.onItemRangeMoved(i10, i11, i12);
                this.f5888a.s();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2057782438")) {
                iSurgeon.surgeon$dispatch("2057782438", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            } else {
                super.onItemRangeRemoved(i10, i11);
                this.f5888a.s();
            }
        }
    }

    public b() {
        s();
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.e
    public final void c(RecyclerView.ViewHolder viewHolder, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768202680")) {
            iSurgeon.surgeon$dispatch("-1768202680", new Object[]{this, viewHolder, Integer.valueOf(i10)});
        } else {
            if (i10 < 0 || i10 >= getItemCount()) {
                return;
            }
            p(viewHolder, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.e
    public final int f(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869879556")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1869879556", new Object[]{this, Integer.valueOf(i10)})).intValue();
        }
        ArrayList arrayList = this.f5886a;
        if (arrayList == null || i10 < 0 || i10 >= arrayList.size()) {
            return -1;
        }
        return ((Integer) arrayList.get(i10)).intValue();
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.e
    public final boolean j(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "879651985")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("879651985", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return f(i10) >= 0;
    }

    @Override // com.ahe.android.hybridengine.widget.recycler.e
    public final List<Integer> m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2091708899") ? (List) iSurgeon.surgeon$dispatch("-2091708899", new Object[]{this}) : this.f5887b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "313828676")) {
            iSurgeon.surgeon$dispatch("313828676", new Object[]{this, viewHolder, Integer.valueOf(i10)});
            return;
        }
        if (!((h) this).a(i10)) {
            p(viewHolder, i10);
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
        if (layoutParams != null) {
            layoutParams.height = 0;
        }
        viewHolder.itemView.requestLayout();
        this.f5887b.add(Integer.valueOf(i10));
    }

    public abstract void p(RecyclerView.ViewHolder viewHolder, int i10);

    public void q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1660537637")) {
            iSurgeon.surgeon$dispatch("1660537637", new Object[]{this});
        } else {
            registerAdapterDataObserver(new a((h) this));
        }
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1972003949")) {
            iSurgeon.surgeon$dispatch("-1972003949", new Object[]{this});
            return;
        }
        ArrayList arrayList = this.f5886a;
        arrayList.clear();
        int itemCount = getItemCount();
        int i10 = -1;
        for (int i11 = 0; i11 < itemCount; i11++) {
            if (((h) this).a(i11)) {
                i10 = i11;
            }
            arrayList.add(Integer.valueOf(i10));
        }
    }
}
