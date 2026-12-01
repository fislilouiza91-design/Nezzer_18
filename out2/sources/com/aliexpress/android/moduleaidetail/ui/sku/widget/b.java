package com.aliexpress.android.moduleaidetail.ui.sku.widget;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import c60.e;
import c60.f;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends RecyclerView.Adapter<a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SkuPropertyRowView.AnonymousClass1 a;
    public boolean c;
    public int e;

    @Nullable
    public l<? super SkuImageItemView, kotlin.l> f;

    @Nullable
    public l<? super SkuTextItemView, kotlin.l> g;

    @NotNull
    public List<f> b = EmptyList.INSTANCE;

    @NotNull
    public String d = InitSecurityBridge.BLANK_STRING;

    public static abstract class a extends RecyclerView.ViewHolder {
    }

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.sku.widget.b$b, reason: collision with other inner class name */
    public static final class C0067b extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final SkuImageItemView a;

        public C0067b(@NotNull SkuImageItemView skuImageItemView) {
            super(skuImageItemView);
            this.a = skuImageItemView;
        }

        @NotNull
        public final SkuImageItemView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1957127944") ? (SkuImageItemView) iSurgeon.surgeon$dispatch("-1957127944", new Object[]{this}) : this.a;
        }
    }

    public static final class c extends DiffUtil.Callback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<f> a;

        @NotNull
        public final List<f> b;

        public c(@NotNull List<f> list, @NotNull List<f> list2) {
            i.f(list, "oldList");
            this.a = list;
            this.b = list2;
        }

        public final boolean areContentsTheSame(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1419543082") ? ((Boolean) iSurgeon.surgeon$dispatch("-1419543082", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue() : i.a(this.a.get(i), this.b.get(i2));
        }

        public final boolean areItemsTheSame(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1557643896") ? ((Boolean) iSurgeon.surgeon$dispatch("-1557643896", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue() : i.a(this.a.get(i).k(), this.b.get(i2).k());
        }

        public final int getNewListSize() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1621631579") ? ((Integer) iSurgeon.surgeon$dispatch("-1621631579", new Object[]{this})).intValue() : this.b.size();
        }

        public final int getOldListSize() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1956351678") ? ((Integer) iSurgeon.surgeon$dispatch("1956351678", new Object[]{this})).intValue() : this.a.size();
        }
    }

    public static final class d extends a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final SkuTextItemView a;

        public d(@NotNull SkuTextItemView skuTextItemView) {
            super(skuTextItemView);
            this.a = skuTextItemView;
        }

        @NotNull
        public final SkuTextItemView S() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1433240818") ? (SkuTextItemView) iSurgeon.surgeon$dispatch("-1433240818", new Object[]{this}) : this.a;
        }
    }

    public b(@NotNull SkuPropertyRowView.AnonymousClass1 anonymousClass1) {
        this.a = anonymousClass1;
    }

    public final int getItemCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1976400088") ? ((Integer) iSurgeon.surgeon$dispatch("1976400088", new Object[]{this})).intValue() : this.b.size();
    }

    public final int getItemViewType(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336785025")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1336785025", new Object[]{this, Integer.valueOf(i)})).intValue();
        }
        f fVar = (f) y.I(this.b);
        if (fVar == null) {
            return 0;
        }
        return fVar.p(this.c) ? 1 : 0;
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1989246894")) {
            iSurgeon.surgeon$dispatch("1989246894", new Object[]{this, aVar, Integer.valueOf(i)});
            return;
        }
        i.f(aVar, "holder");
        f fVar = this.b.get(i);
        if (aVar instanceof d) {
            d dVar = (d) aVar;
            dVar.S().bind(fVar);
            dVar.S().setOnValueClickListener(new l<f, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuItemAdapter$onBindViewHolder$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((f) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull f fVar2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1468057332")) {
                        iSurgeon2.surgeon$dispatch("1468057332", new Object[]{this, fVar2});
                        return;
                    }
                    i.f(fVar2, "clickedValue");
                    p pVar = (p) invoke();
                    if (pVar != null) {
                        pVar.invoke(this.this$0.d, fVar2.k());
                    }
                }
            });
        } else if (aVar instanceof C0067b) {
            C0067b c0067b = (C0067b) aVar;
            c0067b.S().bind(fVar);
            c0067b.S().setOnValueClickListener(new l<f, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.sku.widget.SkuItemAdapter$onBindViewHolder$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((f) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull f fVar2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1887574163")) {
                        iSurgeon2.surgeon$dispatch("1887574163", new Object[]{this, fVar2});
                        return;
                    }
                    i.f(fVar2, "clickedValue");
                    p pVar = (p) invoke();
                    if (pVar != null) {
                        pVar.invoke(this.this$0.d, fVar2.k());
                    }
                }
            });
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1368042808")) {
            return (a) iSurgeon.surgeon$dispatch("-1368042808", new Object[]{this, viewGroup, Integer.valueOf(i)});
        }
        i.f(viewGroup, "parent");
        if (i == 1) {
            Context context = viewGroup.getContext();
            i.e(context, "parent.context");
            SkuImageItemView skuImageItemView = new SkuImageItemView(context);
            l<? super SkuImageItemView, kotlin.l> lVar = this.f;
            if (lVar != null) {
                lVar.invoke(skuImageItemView);
            }
            return new C0067b(skuImageItemView);
        }
        Context context2 = viewGroup.getContext();
        i.e(context2, "parent.context");
        SkuTextItemView skuTextItemView = new SkuTextItemView(context2);
        l<? super SkuTextItemView, kotlin.l> lVar2 = this.g;
        if (lVar2 != null) {
            lVar2.invoke(skuTextItemView);
        }
        return new d(skuTextItemView);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x003b A[RETURN] */
    public final int p() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1426846145")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1426846145", new Object[]{this})).intValue();
        }
        Iterator<f> it = this.b.iterator();
        while (it.hasNext()) {
            if (it.next().o()) {
                if (i < 0) {
                    return -1;
                }
                return i;
            }
            i++;
        }
        i = -1;
        if (i < 0) {
            return -1;
        }
        return i;
    }

    public final void q(@NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "845813213")) {
            iSurgeon.surgeon$dispatch("845813213", new Object[]{this, eVar});
            return;
        }
        List<f> listF = eVar.f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (!((f) obj).e()) {
                arrayList.add(obj);
            }
        }
        List<f> listF0 = arrayList;
        if (this.e > 0) {
            int size = arrayList.size();
            int i = this.e;
            if (size > i) {
                listF0 = arrayList;
                listF0 = y.f0(arrayList, i);
            }
        }
        listF0 = arrayList;
        if (listF0.size() != this.b.size()) {
            v(eVar);
            return;
        }
        List<f> list = this.b;
        this.b = listF0;
        if (i.a(list, listF0)) {
            notifyDataSetChanged();
            return;
        }
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new c(list, listF0));
        i.e(diffResultCalculateDiff, "calculateDiff(SkuValueDi…oldItems, displayValues))");
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }

    public final void s(@Nullable l<? super SkuImageItemView, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505102595")) {
            iSurgeon.surgeon$dispatch("505102595", new Object[]{this, lVar});
        } else {
            this.f = lVar;
        }
    }

    public final void t(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1525620761")) {
            iSurgeon.surgeon$dispatch("-1525620761", new Object[]{this, Integer.valueOf(i)});
        } else {
            this.e = i;
        }
    }

    public final void u(@Nullable l<? super SkuTextItemView, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "995883009")) {
            iSurgeon.surgeon$dispatch("995883009", new Object[]{this, lVar});
        } else {
            this.g = lVar;
        }
    }

    public final void v(@NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1929931319")) {
            iSurgeon.surgeon$dispatch("-1929931319", new Object[]{this, eVar});
            return;
        }
        this.d = eVar.j();
        this.c = eVar.o();
        List<f> listF = eVar.f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (!((f) obj).e()) {
                arrayList.add(obj);
            }
        }
        List<f> listF0 = arrayList;
        if (this.e > 0) {
            int size = arrayList.size();
            int i = this.e;
            if (size > i) {
                listF0 = arrayList;
                listF0 = y.f0(arrayList, i);
            }
        }
        listF0 = arrayList;
        this.b = listF0;
        notifyDataSetChanged();
    }
}
