package com.aliexpress.framework.module.adapter;

import ag0.i;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.view.im.ImChooseProductFragment;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class c extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImChooseProductFragment.a f27600b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f27603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImChooseProductFragment f27604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RecyclerView f27605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f27606h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f27602d = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0233c f27601c = new C0233c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27599a = 1;

    public class a extends RecyclerView.OnScrollListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27607a = 6;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f27608b = 0;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i12) {
            boolean zBooleanValue = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-456475293")) {
                iSurgeon.surgeon$dispatch("-456475293", new Object[]{this, recyclerView, Integer.valueOf(i12)});
                return;
            }
            if (recyclerView.getScrollY() <= 0) {
                int i13 = this.f27608b;
            }
            this.f27608b = i12 == 0 ? 0 : this.f27608b;
            if (i12 == 0) {
                c cVar = c.this;
                if (cVar.f27599a == 1 && cVar.f27604f != null) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager instanceof LinearLayoutManager) {
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "747836395")) {
                            iSurgeon2.surgeon$dispatch("747836395", new Object[]{this, linearLayoutManager});
                        } else {
                            int itemCount = linearLayoutManager.getItemCount() - 1;
                            int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                            int i14 = this.f27607a;
                            if (itemCount >= 0 && cVar.getItemCount() < i14 && iFindLastCompletelyVisibleItemPosition == itemCount) {
                                cVar.f27604f.M2();
                            }
                            if (itemCount >= 0 && cVar.getItemCount() >= i14 && itemCount - iFindLastCompletelyVisibleItemPosition <= i14) {
                                cVar.f27604f.M2();
                            }
                        }
                    } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "197239207")) {
                            iSurgeon3.surgeon$dispatch("197239207", new Object[]{this, staggeredGridLayoutManager});
                        } else {
                            int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
                            int itemCount2 = staggeredGridLayoutManager.getItemCount() - 1;
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "-446352471")) {
                                zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-446352471", new Object[]{this, iArrFindLastCompletelyVisibleItemPositions, Integer.valueOf(itemCount2)})).booleanValue();
                            } else if (itemCount2 >= 0 || iArrFindLastCompletelyVisibleItemPositions != null) {
                                for (int i15 : iArrFindLastCompletelyVisibleItemPositions) {
                                    if (i15 == itemCount2) {
                                        zBooleanValue = true;
                                        break;
                                    }
                                }
                            }
                            if (zBooleanValue) {
                                cVar.f27604f.M2();
                            }
                        }
                    }
                }
            }
            super.onScrollStateChanged(recyclerView, i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1259860132")) {
                iSurgeon.surgeon$dispatch("-1259860132", new Object[]{this, recyclerView, Integer.valueOf(i12), Integer.valueOf(i13)});
                return;
            }
            super.onScrolled(recyclerView, i12, i13);
            this.f27608b = i13;
            if (recyclerView.canScrollVertically(1)) {
                return;
            }
            recyclerView.stopScroll();
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f27610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f27611b;

        public b(View view) {
            super(view);
            this.f27610a = view.findViewById(2131363619);
            this.f27611b = view.findViewById(2131362803);
        }

        public static b S(ViewGroup viewGroup) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "706203766") ? (b) iSurgeon.surgeon$dispatch("706203766", new Object[]{viewGroup}) : new b(i.a(viewGroup, 2131558535, viewGroup, false));
        }

        public final void T(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-16277638")) {
                iSurgeon.surgeon$dispatch("-16277638", new Object[]{this, Integer.valueOf(i12)});
                return;
            }
            View view = this.f27611b;
            View view2 = this.f27610a;
            if (i12 == 1) {
                view2.setVisibility(8);
                view.setVisibility(8);
                return;
            }
            if (i12 == 2) {
                view.setVisibility(8);
                view2.setVisibility(0);
            } else {
                if (i12 == 4) {
                    this.itemView.setVisibility(8);
                    return;
                }
                if (i12 == 8) {
                    view2.setVisibility(8);
                    view.setVisibility(0);
                } else {
                    if (i12 != 16) {
                        return;
                    }
                    this.itemView.setVisibility(0);
                }
            }
        }
    }

    public c(@NonNull ImChooseProductFragment.a aVar) {
        this.f27600b = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "620804442")) {
            return ((Integer) iSurgeon.surgeon$dispatch("620804442", new Object[]{this})).intValue();
        }
        int itemCount = this.f27600b.getItemCount();
        return this.f27599a != 4 ? itemCount + 1 : itemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-546214050")) {
            return ((Long) iSurgeon.surgeon$dispatch("-546214050", new Object[]{this, Integer.valueOf(i12)})).longValue();
        }
        ImChooseProductFragment.a aVar = this.f27600b;
        return i12 == aVar.getItemCount() ? super.getItemId(i12) : aVar.getItemId(i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453867265")) {
            return ((Integer) iSurgeon.surgeon$dispatch("453867265", new Object[]{this, Integer.valueOf(i12)})).intValue();
        }
        ImChooseProductFragment.a aVar = this.f27600b;
        if (i12 == aVar.getItemCount()) {
            return 1048576;
        }
        return aVar.getItemViewType(i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1284634060")) {
            iSurgeon.surgeon$dispatch("1284634060", new Object[]{this, recyclerView});
            return;
        }
        ImChooseProductFragment.a aVar = this.f27600b;
        aVar.registerAdapterDataObserver(this.f27601c);
        aVar.onAttachedToRecyclerView(recyclerView);
        this.f27605g = recyclerView;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1172923683")) {
            iSurgeon2.surgeon$dispatch("-1172923683", new Object[]{this, recyclerView});
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1954547715")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("1954547715", new Object[]{this, layoutManager})).booleanValue();
        } else if (!(layoutManager instanceof LinearLayoutManager) && !(layoutManager instanceof StaggeredGridLayoutManager)) {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            throw new UnsupportedOperationException("LayoutManager should be set before adapter,and it just supports LinearLayoutManager");
        }
        if (this.f27606h == null) {
            this.f27606h = new a();
        }
        recyclerView.addOnScrollListener(this.f27606h);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117716831")) {
            iSurgeon.surgeon$dispatch("2117716831", new Object[]{this, viewHolder, Integer.valueOf(i12)});
            return;
        }
        if (s(viewHolder)) {
            t(viewHolder);
            ((b) viewHolder).T(this.f27599a);
        } else {
            this.f27600b.onBindViewHolder(viewHolder, i12);
        }
        if (i12 < 0 || getItemCount() >= 6 || i12 != getItemCount() - 1) {
            return;
        }
        this.f27604f.M2();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-890488290")) {
            iSurgeon.surgeon$dispatch("-890488290", new Object[]{this, view});
        } else {
            if (view.getId() != 2131362803 || this.f27604f == null) {
                return;
            }
            q(1);
            this.f27604f.M2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1505519991")) {
            return (RecyclerView.ViewHolder) iSurgeon.surgeon$dispatch("1505519991", new Object[]{this, viewGroup, Integer.valueOf(i12)});
        }
        if (i12 != 1048576) {
            return this.f27600b.onCreateViewHolder(viewGroup, i12);
        }
        b bVarS = b.S(viewGroup);
        this.f27603e = bVarS;
        bVarS.f27611b.setOnClickListener(this);
        if (this.f27603e.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) {
            this.f27602d = true;
        }
        return this.f27603e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-806938423")) {
            iSurgeon.surgeon$dispatch("-806938423", new Object[]{this, recyclerView});
            return;
        }
        ImChooseProductFragment.a aVar = this.f27600b;
        aVar.unregisterAdapterDataObserver(this.f27601c);
        aVar.onDetachedFromRecyclerView(recyclerView);
        this.f27605g.removeOnScrollListener(this.f27606h);
        this.f27605g = null;
        this.f27604f = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1908238332")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1908238332", new Object[]{this, viewHolder})).booleanValue();
        }
        return s(viewHolder) ? super.onFailedToRecycleView(viewHolder) : this.f27600b.onFailedToRecycleView(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792818658")) {
            iSurgeon.surgeon$dispatch("-792818658", new Object[]{this, viewHolder});
        } else if (s(viewHolder)) {
            super.onViewAttachedToWindow(viewHolder);
        } else {
            this.f27600b.onViewAttachedToWindow(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        b bVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-612264831")) {
            iSurgeon.surgeon$dispatch("-612264831", new Object[]{this, viewHolder});
            return;
        }
        super.onViewDetachedFromWindow(viewHolder);
        if (!s(viewHolder)) {
            this.f27600b.onViewDetachedFromWindow(viewHolder);
        } else {
            if (this.f27599a != 4 || (bVar = this.f27603e) == null) {
                return;
            }
            bVar.f27611b.setOnClickListener(null);
            this.f27603e = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1740652092")) {
            iSurgeon.surgeon$dispatch("1740652092", new Object[]{this, viewHolder});
        } else if (s(viewHolder)) {
            super.onViewRecycled(viewHolder);
        } else {
            this.f27600b.onViewRecycled(viewHolder);
        }
    }

    public final d p(@NonNull ImChooseProductFragment imChooseProductFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1779610670")) {
            return (d) iSurgeon.surgeon$dispatch("1779610670", new Object[]{this, imChooseProductFragment});
        }
        this.f27604f = imChooseProductFragment;
        return new com.aliexpress.framework.module.adapter.b((f41.i) this);
    }

    public final void q(int i12) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "343099767")) {
            iSurgeon.surgeon$dispatch("343099767", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (this.f27599a != i12) {
            this.f27599a = i12;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "283970406")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("283970406", new Object[]{this})).booleanValue();
            } else {
                RecyclerView recyclerView = this.f27605g;
                if (recyclerView == null || recyclerView.isComputingLayout()) {
                    zBooleanValue = false;
                }
            }
            if (zBooleanValue) {
                notifyItemChanged(this.f27600b.getItemCount());
            }
        }
    }

    public final boolean s(RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1055034653") ? ((Boolean) iSurgeon.surgeon$dispatch("-1055034653", new Object[]{this, viewHolder})).booleanValue() : viewHolder instanceof b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void setHasStableIds(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1039440828")) {
            iSurgeon.surgeon$dispatch("1039440828", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f27600b.setHasStableIds(z12);
        }
    }

    public final void t(@NonNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "613640776")) {
            iSurgeon.surgeon$dispatch("613640776", new Object[]{this, viewHolder});
        } else if (this.f27602d) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
            this.f27602d = false;
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.framework.module.adapter.c$c, reason: collision with other inner class name */
    public class C0233c extends RecyclerView.AdapterDataObserver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0233c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "433874226")) {
                iSurgeon.surgeon$dispatch("433874226", new Object[]{this});
            } else {
                super.onChanged();
                c.this.notifyDataSetChanged();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-153371174")) {
                iSurgeon.surgeon$dispatch("-153371174", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            } else {
                super.onItemRangeChanged(i12, i13);
                c.this.notifyItemRangeChanged(i12, i13);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1712165340")) {
                iSurgeon.surgeon$dispatch("-1712165340", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            } else {
                super.onItemRangeInserted(i12, i13);
                c.this.notifyItemRangeInserted(i12, i13);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i12, int i13) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-914508882")) {
                iSurgeon.surgeon$dispatch("-914508882", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            } else {
                super.onItemRangeRemoved(i12, i13);
                c.this.notifyItemRangeRemoved(i12, i13);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i12, int i13, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "950119222")) {
                iSurgeon.surgeon$dispatch("950119222", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), obj});
            } else {
                super.onItemRangeChanged(i12, i13, obj);
                c.this.notifyItemRangeChanged(i12, i13, obj);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i12, List<Object> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "960215632")) {
            iSurgeon.surgeon$dispatch("960215632", new Object[]{this, viewHolder, Integer.valueOf(i12), list});
            return;
        }
        if (s(viewHolder)) {
            t(viewHolder);
            ((b) viewHolder).T(this.f27599a);
        } else {
            this.f27600b.onBindViewHolder(viewHolder, i12, list);
        }
        if (i12 < 0 || getItemCount() >= 6 || i12 != getItemCount() - 1) {
            return;
        }
        this.f27604f.M2();
    }
}
