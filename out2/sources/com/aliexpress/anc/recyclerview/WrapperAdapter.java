package com.aliexpress.anc.recyclerview;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.e;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class WrapperAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> implements vt.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final FooterHeaderHelper a;

    @NotNull
    public final RecyclerView.Adapter<VH> b;

    @NotNull
    public final e c;

    public WrapperAdapter(@NotNull FooterHeaderHelper footerHeaderHelper, @NotNull RecyclerView.Adapter<VH> adapter) {
        i.f(footerHeaderHelper, "helper");
        this.a = footerHeaderHelper;
        this.b = adapter;
        this.c = f.b(new kv1.a<b>(this) { // from class: com.aliexpress.anc.recyclerview.WrapperAdapter$mDataObserver$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            final /* synthetic */ WrapperAdapter<VH> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final b m93invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "404909676")) {
                    return (b) iSurgeon.surgeon$dispatch("404909676", new Object[]{this});
                }
                b bVar = new b(this.this$0.a);
                bVar.b(this.this$0);
                return bVar;
            }
        });
    }

    @Override // vt.a
    public final boolean a(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1200410091")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1200410091", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        FooterHeaderHelper footerHeaderHelper = this.a;
        if (footerHeaderHelper.j(i)) {
            return false;
        }
        vt.a aVar = this.b;
        if (aVar instanceof vt.a) {
            return aVar.a(i - footerHeaderHelper.d());
        }
        return false;
    }

    @Override // vt.a
    public final void b(@NotNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-401306449")) {
            iSurgeon.surgeon$dispatch("-401306449", new Object[]{this, viewHolder});
            return;
        }
        i.f(viewHolder, "viewHolder");
        vt.a aVar = this.b;
        if (aVar instanceof vt.a) {
            aVar.b(viewHolder);
        }
    }

    @Override // vt.a
    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1814121742") ? ((Integer) iSurgeon.surgeon$dispatch("-1814121742", new Object[]{this})).intValue() : this.b.getItemCount() + this.a.i();
    }

    public final long getItemId(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2144276746")) {
            return ((Long) iSurgeon.surgeon$dispatch("-2144276746", new Object[]{this, Integer.valueOf(i)})).longValue();
        }
        int iD = this.a.d();
        if (i <= iD) {
            return -1L;
        }
        int i2 = i - iD;
        RecyclerView.Adapter<VH> adapter = this.b;
        if (i2 < adapter.getItemCount()) {
            return adapter.getItemId(i2);
        }
        return -1L;
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1868241767")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1868241767", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        FooterHeaderHelper footerHeaderHelper = this.a;
        Integer numE = footerHeaderHelper.e(i);
        return numE != null ? numE.intValue() : this.b.getItemViewType(i - footerHeaderHelper.d());
    }

    @Override // vt.a
    public final void i(@NotNull RecyclerView.ViewHolder viewHolder) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1720016573")) {
            iSurgeon.surgeon$dispatch("1720016573", new Object[]{this, viewHolder});
            return;
        }
        vt.a aVar = this.b;
        if (aVar instanceof vt.a) {
            aVar.i(viewHolder);
        }
    }

    @Override // vt.a
    @Nullable
    public final dt.a k(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1410062806")) {
            return (dt.a) iSurgeon.surgeon$dispatch("1410062806", new Object[]{this, Integer.valueOf(i)});
        }
        FooterHeaderHelper footerHeaderHelper = this.a;
        if (footerHeaderHelper.j(i)) {
            return null;
        }
        vt.a aVar = this.b;
        if (aVar instanceof vt.a) {
            return aVar.k(i - footerHeaderHelper.d());
        }
        return null;
    }

    @Override // vt.a
    public final int n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1661353903")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1661353903", new Object[]{this})).intValue();
        }
        return 0;
    }

    public final void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "938545460")) {
            iSurgeon.surgeon$dispatch("938545460", new Object[]{this, recyclerView});
            return;
        }
        i.f(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.b.onAttachedToRecyclerView(recyclerView);
    }

    public final void onBindViewHolder(@NotNull VH vh, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "609022663")) {
            iSurgeon.surgeon$dispatch("609022663", new Object[]{this, vh, Integer.valueOf(i)});
        } else {
            i.f(vh, "holder");
            onBindViewHolder(vh, i, new ArrayList());
        }
    }

    @NotNull
    public final VH onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2063394575")) {
            return (VH) iSurgeon.surgeon$dispatch("2063394575", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        VH vh = (VH) this.a.c(viewGroup, i);
        if (vh != null) {
            return vh;
        }
        VH vh2 = (VH) this.b.onCreateViewHolder(viewGroup, i);
        i.e(vh2, "adapter.onCreateViewHolder(parent, viewType)");
        return vh2;
    }

    public final void onDetachedFromRecyclerView(@NotNull RecyclerView recyclerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1609366065")) {
            iSurgeon.surgeon$dispatch("1609366065", new Object[]{this, recyclerView});
            return;
        }
        i.f(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.b.onDetachedFromRecyclerView(recyclerView);
    }

    public final void onViewAttachedToWindow(@NotNull VH vh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1023657398")) {
            iSurgeon.surgeon$dispatch("1023657398", new Object[]{this, vh});
            return;
        }
        i.f(vh, "holder");
        super.onViewAttachedToWindow(vh);
        if (vh instanceof FooterHeaderHelper.a) {
            return;
        }
        try {
            p().onViewAttachedToWindow(vh);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void onViewDetachedFromWindow(@NotNull VH vh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1264502809")) {
            iSurgeon.surgeon$dispatch("1264502809", new Object[]{this, vh});
            return;
        }
        i.f(vh, "holder");
        super.onViewDetachedFromWindow(vh);
        if (vh instanceof FooterHeaderHelper.a) {
            return;
        }
        try {
            p().onViewDetachedFromWindow(vh);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void onViewRecycled(@NotNull VH vh) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-398159916")) {
            iSurgeon.surgeon$dispatch("-398159916", new Object[]{this, vh});
            return;
        }
        i.f(vh, "holder");
        super.onViewRecycled(vh);
        if (vh instanceof FooterHeaderHelper.a) {
            return;
        }
        try {
            p().onViewRecycled(vh);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    @NotNull
    public final RecyclerView.Adapter<VH> p() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1235351560") ? (RecyclerView.Adapter) iSurgeon.surgeon$dispatch("1235351560", new Object[]{this}) : this.b;
    }

    public final void registerAdapterDataObserver(@NotNull RecyclerView.AdapterDataObserver adapterDataObserver) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "217146739")) {
            iSurgeon.surgeon$dispatch("217146739", new Object[]{this, adapterDataObserver});
            return;
        }
        i.f(adapterDataObserver, "observer");
        super.registerAdapterDataObserver(adapterDataObserver);
        ISurgeon iSurgeon2 = $surgeonFlag;
        this.b.registerAdapterDataObserver(InstrumentAPI.support(iSurgeon2, "548781716") ? (b) iSurgeon2.surgeon$dispatch("548781716", new Object[]{this}) : (b) this.c.getValue());
    }

    public final void unregisterAdapterDataObserver(@NotNull RecyclerView.AdapterDataObserver adapterDataObserver) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951771782")) {
            iSurgeon.surgeon$dispatch("-951771782", new Object[]{this, adapterDataObserver});
            return;
        }
        i.f(adapterDataObserver, "observer");
        super.unregisterAdapterDataObserver(adapterDataObserver);
        ISurgeon iSurgeon2 = $surgeonFlag;
        this.b.unregisterAdapterDataObserver(InstrumentAPI.support(iSurgeon2, "548781716") ? (b) iSurgeon2.surgeon$dispatch("548781716", new Object[]{this}) : (b) this.c.getValue());
    }

    public final void onBindViewHolder(@NotNull VH vh, int i, @NotNull List<Object> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-14478920")) {
            iSurgeon.surgeon$dispatch("-14478920", new Object[]{this, vh, Integer.valueOf(i), list});
            return;
        }
        i.f(vh, "holder");
        i.f(list, "payloads");
        FooterHeaderHelper footerHeaderHelper = this.a;
        if (footerHeaderHelper.j(i)) {
            return;
        }
        int iD = i - footerHeaderHelper.d();
        int size = list.size();
        RecyclerView.Adapter<VH> adapter = this.b;
        if (size <= 0 || !i.a(list.get(0), "sticky")) {
            adapter.onBindViewHolder(vh, iD, list);
            return;
        }
        ct.b bVar = adapter instanceof ct.b ? (ct.b) adapter : null;
        if (bVar == null) {
            return;
        }
        bVar.H(vh, iD, list);
    }
}
