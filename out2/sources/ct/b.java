package ct;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.BaseAdapter;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.multitype.c;
import com.aliexpress.anc.adapter.multitype.e;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends BaseAdapter<dt.a, RecyclerView.ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e e;

    @Nullable
    public et.b f;

    public b() {
        super(dt.a.d0.a());
        this.e = new e(this);
    }

    public final void B(@NotNull ex0.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1914657552")) {
            iSurgeon.surgeon$dispatch("1914657552", new Object[]{this, bVar});
        } else {
            i.f(bVar, "interceptor");
            this.e.a(bVar);
        }
    }

    @NotNull
    public final c<Object, RecyclerView.ViewHolder> C(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "955789542") ? (c) iSurgeon.surgeon$dispatch("955789542", new Object[]{this, Integer.valueOf(i)}) : this.e.c(i);
    }

    public final c<Object, RecyclerView.ViewHolder> D(RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-44843575") ? (c) iSurgeon.surgeon$dispatch("-44843575", new Object[]{this, viewHolder}) : this.e.d(viewHolder);
    }

    @NotNull
    public final e E() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1922379119") ? (e) iSurgeon.surgeon$dispatch("-1922379119", new Object[]{this}) : this.e;
    }

    public final void F(@NotNull c cVar, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1228032815")) {
            iSurgeon.surgeon$dispatch("1228032815", new Object[]{this, str, null, cVar});
            return;
        }
        i.f(str, "viewTypeId");
        i.f(cVar, "delegate");
        this.e.j(str, null, cVar);
    }

    public final void H(@NotNull RecyclerView.ViewHolder viewHolder, int i, @NotNull List<? extends Object> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-575003233")) {
            iSurgeon.surgeon$dispatch("-575003233", new Object[]{this, viewHolder, Integer.valueOf(i), list});
        } else {
            D(viewHolder).onBindViewHolder(viewHolder, s().get(i), list, i);
        }
    }

    public final void I(@NotNull AbstractANCViewHolder abstractANCViewHolder, @NotNull dt.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-639059819")) {
            iSurgeon.surgeon$dispatch("-639059819", new Object[]{this, abstractANCViewHolder, aVar});
            return;
        }
        i.f(abstractANCViewHolder, "holder");
        i.f(aVar, "item");
        e eVar = this.e;
        eVar.c(eVar.g(-1, aVar)).onBindViewHolder(abstractANCViewHolder, aVar, EmptyList.INSTANCE, -1);
    }

    @NotNull
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final AbstractANCViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "434575568")) {
            return (AbstractANCViewHolder) iSurgeon.surgeon$dispatch("434575568", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        e eVar = this.e;
        int iE = eVar.e(i);
        c<Object, RecyclerView.ViewHolder> cVarC = eVar.c(i);
        cVarC.setAncViewPool(this.f);
        Context context = viewGroup.getContext();
        i.e(context, "parent.context");
        AbstractANCViewHolder abstractANCViewHolder = (AbstractANCViewHolder) cVarC.onCreateViewHolder(context, viewGroup, iE);
        abstractANCViewHolder.setDelegate(cVarC);
        abstractANCViewHolder.setOwner(cVarC.getLifecycleOwner());
        abstractANCViewHolder.setViewPool(this.f);
        return abstractANCViewHolder;
    }

    public final <T> void K(@NotNull Class<T> cls, @NotNull c<T, ?> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-446245150")) {
            iSurgeon.surgeon$dispatch("-446245150", new Object[]{this, cls, cVar});
            return;
        }
        i.f(cls, "clazz");
        i.f(cVar, "delegate");
        this.e.i(cls, cVar);
    }

    public final void L(@Nullable et.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1342979016")) {
            iSurgeon.surgeon$dispatch("-1342979016", new Object[]{this, bVar});
        } else {
            this.f = bVar;
            this.e.l(bVar);
        }
    }

    public final <T> void M(@NotNull c<T, ?> cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-426128464")) {
            iSurgeon.surgeon$dispatch("-426128464", new Object[]{this, cVar});
        } else {
            i.f(cVar, "delegate");
            this.e.m(cVar);
        }
    }

    @Override // vt.a
    public final boolean a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1315297352") ? ((Boolean) iSurgeon.surgeon$dispatch("-1315297352", new Object[]{this, Integer.valueOf(i)})).booleanValue() : w(i).isSticky();
    }

    @Override // com.aliexpress.anc.adapter.BaseAdapter, vt.a
    public final void b(@NotNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1162004972")) {
            iSurgeon.surgeon$dispatch("1162004972", new Object[]{this, viewHolder});
        } else {
            i.f(viewHolder, "viewHolder");
            D(viewHolder).onStickyVHDetached(viewHolder);
        }
    }

    public final long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1410814541") ? ((Long) iSurgeon.surgeon$dispatch("-1410814541", new Object[]{this, Integer.valueOf(i)})).longValue() : this.e.c(getItemViewType(i)).getItemId(s().get(i));
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-988814954") ? ((Integer) iSurgeon.surgeon$dispatch("-988814954", new Object[]{this, Integer.valueOf(i)})).intValue() : this.e.g(i, s().get(i));
    }

    @Override // com.aliexpress.anc.adapter.BaseAdapter, vt.a
    public final void i(@NotNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1011639302")) {
            iSurgeon.surgeon$dispatch("-1011639302", new Object[]{this, viewHolder});
        } else {
            D(viewHolder).onStickyVHAttached(viewHolder);
        }
    }

    @Override // vt.a
    @Nullable
    public final dt.a k(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-82487853") ? (dt.a) iSurgeon.surgeon$dispatch("-82487853", new Object[]{this, Integer.valueOf(i)}) : w(i);
    }

    @Override // com.aliexpress.anc.adapter.BaseAdapter
    public final void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-162716393")) {
            iSurgeon.surgeon$dispatch("-162716393", new Object[]{this, recyclerView});
        } else {
            i.f(recyclerView, "recyclerView");
            super.onAttachedToRecyclerView(recyclerView);
        }
    }

    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i, @NotNull List<? extends Object> list) {
        RecyclerView.LayoutManager layoutManager;
        StaggeredGridLayoutManager.LayoutParams layoutParamsGenerateLayoutParams;
        Lifecycle lifecycle;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2103006747")) {
            iSurgeon.surgeon$dispatch("2103006747", new Object[]{this, viewHolder, Integer.valueOf(i), list});
            return;
        }
        i.f(viewHolder, "holder");
        i.f(list, "payloads");
        StaggeredGridLayoutManager.LayoutParams layoutParams = null;
        AbstractANCViewHolder abstractANCViewHolder = viewHolder instanceof AbstractANCViewHolder ? (AbstractANCViewHolder) viewHolder : null;
        if (abstractANCViewHolder != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1686182591")) {
                iSurgeon2.surgeon$dispatch("1686182591", new Object[]{this, abstractANCViewHolder});
            } else {
                RecyclerView recyclerViewV = v();
                if (((recyclerViewV == null ? null : recyclerViewV.getLayoutManager()) instanceof StaggeredGridLayoutManager) && !abstractANCViewHolder.isStaggered()) {
                    if (((RecyclerView.ViewHolder) abstractANCViewHolder).itemView.getLayoutParams() != null) {
                        RecyclerView recyclerViewV2 = v();
                        if (recyclerViewV2 != null && (layoutManager = recyclerViewV2.getLayoutManager()) != null && (layoutParamsGenerateLayoutParams = layoutManager.generateLayoutParams(((RecyclerView.ViewHolder) abstractANCViewHolder).itemView.getLayoutParams())) != null) {
                            layoutParams = layoutParamsGenerateLayoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? layoutParamsGenerateLayoutParams : null;
                            if (layoutParams != null) {
                                layoutParams.setFullSpan(true);
                            }
                            ((RecyclerView.ViewHolder) abstractANCViewHolder).itemView.setLayoutParams(layoutParamsGenerateLayoutParams);
                            layoutParams = layoutParamsGenerateLayoutParams;
                        }
                        if (layoutParams == null) {
                            StaggeredGridLayoutManager.LayoutParams layoutParams2 = new StaggeredGridLayoutManager.LayoutParams(-1, -2);
                            layoutParams2.setFullSpan(true);
                            ((RecyclerView.ViewHolder) abstractANCViewHolder).itemView.setLayoutParams(layoutParams2);
                            layoutParams = layoutParams2;
                        }
                    }
                    if (layoutParams == null) {
                        View view = ((RecyclerView.ViewHolder) abstractANCViewHolder).itemView;
                        StaggeredGridLayoutManager.LayoutParams layoutParams3 = new StaggeredGridLayoutManager.LayoutParams(-1, -2);
                        layoutParams3.setFullSpan(true);
                        l lVar = l.a;
                        view.setLayoutParams(layoutParams3);
                    }
                }
            }
            if (abstractANCViewHolder.getOwner() == null) {
                c<Object, RecyclerView.ViewHolder> cVarC = E().c(abstractANCViewHolder.getItemViewType());
                x lifecycleOwner = cVarC.getLifecycleOwner();
                if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.a(abstractANCViewHolder);
                }
                abstractANCViewHolder.setDelegate(cVarC);
            }
        }
        D(viewHolder).onBindViewHolder(viewHolder, s().get(i), list, i);
    }

    public final boolean onFailedToRecycleView(@NotNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1298877519")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1298877519", new Object[]{this, viewHolder})).booleanValue();
        }
        i.f(viewHolder, "holder");
        return D(viewHolder).onFailedToRecycleView(viewHolder);
    }

    public final void onViewAttachedToWindow(@NotNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-156475085")) {
            iSurgeon.surgeon$dispatch("-156475085", new Object[]{this, viewHolder});
        } else {
            i.f(viewHolder, "holder");
            D(viewHolder).onViewAttachedToWindow(viewHolder);
        }
    }

    public final void onViewDetachedFromWindow(@NotNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028552790")) {
            iSurgeon.surgeon$dispatch("1028552790", new Object[]{this, viewHolder});
        } else {
            i.f(viewHolder, "holder");
            D(viewHolder).onViewDetachedFromWindow(viewHolder);
        }
    }

    public final void onViewRecycled(@NotNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-177538991")) {
            iSurgeon.surgeon$dispatch("-177538991", new Object[]{this, viewHolder});
        } else {
            i.f(viewHolder, "holder");
            D(viewHolder).onViewRecycled(viewHolder);
        }
    }

    public final void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1827036458")) {
            iSurgeon.surgeon$dispatch("1827036458", new Object[]{this, viewHolder, Integer.valueOf(i)});
        } else {
            i.f(viewHolder, "holder");
            onBindViewHolder(viewHolder, i, EmptyList.INSTANCE);
        }
    }
}
