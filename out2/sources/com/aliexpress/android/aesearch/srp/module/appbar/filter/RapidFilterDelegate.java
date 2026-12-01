package com.aliexpress.android.aesearch.srp.module.appbar.filter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RapidFilterDelegate extends h<g, ViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SearchEventBus a;

    @NotNull
    public final e00.c b;

    @NotNull
    public final e00.b c;

    @NotNull
    public Map<String, String> d;

    @NotNull
    public final f e;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/filter/RapidFilterDelegate$ViewHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends BaseViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final f a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ViewHolder(@NotNull RapidFilterBarView rapidFilterBarView, @NotNull f fVar) {
            super(rapidFilterBarView);
            i.f(fVar, "callbacks");
            this.a = fVar;
        }

        public final void S(@NotNull g gVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1398826258")) {
                iSurgeon.surgeon$dispatch("-1398826258", new Object[]{this, gVar});
                return;
            }
            i.f(gVar, "viewModel");
            if (!gVar.isShow()) {
                ((RecyclerView.ViewHolder) this).itemView.setVisibility(8);
                return;
            }
            ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
            Object obj = ((RecyclerView.ViewHolder) this).itemView;
            RapidFilterBarView rapidFilterBarView = obj instanceof RapidFilterBarView ? (RapidFilterBarView) obj : null;
            if (rapidFilterBarView == null) {
                return;
            }
            rapidFilterBarView.setData(gVar, this.a);
        }

        @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
        public final void bind(@Nullable dt.a aVar, int i, @Nullable List<? extends Object> list) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1396427626")) {
                iSurgeon.surgeon$dispatch("-1396427626", new Object[]{this, aVar, Integer.valueOf(i), list});
                return;
            }
            super.bind(aVar, i, list);
            if (aVar instanceof g) {
                S((g) aVar);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterDelegate$callbacks$2] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterDelegate$callbacks$3] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterDelegate$callbacks$1] */
    public RapidFilterDelegate(@NotNull SearchEventBus searchEventBus, @NotNull e00.c cVar) {
        i.f(searchEventBus, "eventBus");
        this.a = searchEventBus;
        this.b = cVar;
        this.c = new e00.b();
        this.d = i0.e();
        this.e = new f(new l<d00.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterDelegate$callbacks$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((d00.d) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull d00.d dVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-198118304")) {
                    iSurgeon.surgeon$dispatch("-198118304", new Object[]{this, dVar});
                } else {
                    i.f(dVar, "param");
                    RapidFilterDelegate.s(this.this$0, dVar);
                }
            }
        }, new l<n00.a, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterDelegate$callbacks$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((n00.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull n00.a aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1411658707")) {
                    iSurgeon.surgeon$dispatch("1411658707", new Object[]{this, aVar});
                } else {
                    i.f(aVar, "event");
                    this.this$0.a.c(aVar, "event_build_in_filter_open");
                }
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterDelegate$callbacks$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m512invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m512invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "608166693")) {
                    iSurgeon.surgeon$dispatch("608166693", new Object[]{this});
                } else {
                    this.this$0.a.c(null, "event_build_in_filter_close");
                }
            }
        });
    }

    public static final void s(RapidFilterDelegate rapidFilterDelegate, d00.d dVar) {
        rapidFilterDelegate.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-819392544")) {
            iSurgeon.surgeon$dispatch("-819392544", new Object[]{rapidFilterDelegate, dVar});
            return;
        }
        e00.b.a aVarA = rapidFilterDelegate.c.a(dVar.f(), dVar.g(), rapidFilterDelegate.d, dVar.h());
        rapidFilterDelegate.d = aVarA.b();
        z10.i iVar = new z10.i();
        for (Map.Entry<String, String> entry : aVarA.b().entrySet()) {
            iVar.h(entry.getKey(), entry.getValue());
        }
        Iterator<T> it = aVarA.a().iterator();
        while (it.hasNext()) {
            iVar.d((String) it.next());
        }
        String strA = dVar.a();
        String strE = dVar.e();
        String strC = dVar.c();
        Map<String, String> mapB = dVar.b();
        Map<String, String> mapD = dVar.d();
        boolean zH = dVar.h();
        e00.c.a aVar = e00.c.b;
        e00.a aVarA2 = rapidFilterDelegate.b.a(strA, strE, strC, mapB, mapD, zH, false);
        for (Map.Entry<String, String> entry2 : aVarA2.a().entrySet()) {
            iVar.h(entry2.getKey(), entry2.getValue());
        }
        Iterator<T> it2 = aVarA2.b().iterator();
        while (it2.hasNext()) {
            iVar.d((String) it2.next());
        }
        iVar.d("pinPids");
        iVar.h(AHEWrapperView.MODULE_NAME, "ChangeFromRapidBar");
        SearchEventBus searchEventBus = rapidFilterDelegate.a;
        searchEventBus.c(iVar, "event_page_refresh");
        searchEventBus.c(null, "event_filter_applied");
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        g gVar = (g) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "777238948")) {
            iSurgeon.surgeon$dispatch("777238948", new Object[]{this, viewHolder2, gVar, Integer.valueOf(i)});
            return;
        }
        i.f(viewHolder2, "holder");
        i.f(gVar, "item");
        viewHolder2.S(gVar);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterBarView] */
    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1084734422")) {
            return (ViewHolder) iSurgeon.surgeon$dispatch("-1084734422", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        ?? rapidFilterBarView = new RapidFilterBarView(context, null, 0, 6, null);
        rapidFilterBarView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new ViewHolder(rapidFilterBarView, this.e);
    }
}
