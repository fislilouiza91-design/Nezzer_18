package com.aliexpress.android.aesearch.srp.module.appbar.aifilter;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/aifilter/DeepInsightBarHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DeepInsightBarHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a;

    @NotNull
    public final iy.a b;

    @NotNull
    public final kotlin.e c;

    @NotNull
    public final kotlin.e d;

    @Nullable
    public a e;

    @Nullable
    public e f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepInsightBarHolder(@NotNull View view, @NotNull b bVar) {
        super(view);
        kotlin.jvm.internal.i.f(bVar, "callbacks");
        this.a = bVar;
        this.b = new iy.a(view);
        this.c = kotlin.f.b(new kv1.a<ImageView>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarHolder$aiLogoView$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ImageView m492invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-189730408") ? (ImageView) iSurgeon.surgeon$dispatch("-189730408", new Object[]{this}) : (ImageView) this.this$0.b.b(2131364084);
            }
        });
        this.d = kotlin.f.b(new kv1.a<RecyclerView>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarHolder$recyclerView$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final RecyclerView m494invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-992405805") ? (RecyclerView) iSurgeon.surgeon$dispatch("-992405805", new Object[]{this}) : this.this$0.b.b(2131366178);
            }
        });
    }

    public static void S(DeepInsightBarHolder deepInsightBarHolder, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "314501837")) {
            iSurgeon.surgeon$dispatch("314501837", new Object[]{deepInsightBarHolder, view});
        } else {
            kotlin.jvm.internal.i.f(deepInsightBarHolder, "this$0");
            deepInsightBarHolder.a.c().invoke();
        }
    }

    public static void T(DeepInsightBarHolder deepInsightBarHolder, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1206734537")) {
            iSurgeon.surgeon$dispatch("1206734537", new Object[]{deepInsightBarHolder, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(deepInsightBarHolder, "this$0");
        RecyclerView recyclerViewX = deepInsightBarHolder.X();
        if (recyclerViewX != null) {
            recyclerViewX.smoothScrollToPosition(i);
        }
    }

    public final void U(@NotNull e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-995880146")) {
            iSurgeon.surgeon$dispatch("-995880146", new Object[]{this, eVar});
        } else {
            kotlin.jvm.internal.i.f(eVar, "viewModel");
            V(eVar);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarHolder$bindViewModel$1] */
    public final void V(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1506830390")) {
            iSurgeon.surgeon$dispatch("-1506830390", new Object[]{this, eVar});
            return;
        }
        this.f = eVar;
        if (!eVar.d1() || !eVar.isShow()) {
            ((RecyclerView.ViewHolder) this).itemView.setVisibility(8);
            return;
        }
        ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
        dh0.f.j(((RecyclerView.ViewHolder) this).itemView);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "548254250")) {
            iSurgeon2.surgeon$dispatch("548254250", new Object[]{this, eVar});
        } else {
            String strX0 = eVar.X0();
            ISurgeon iSurgeon3 = $surgeonFlag;
            ImageView imageView = InstrumentAPI.support(iSurgeon3, "-1964994590") ? (ImageView) iSurgeon3.surgeon$dispatch("-1964994590", new Object[]{this}) : (ImageView) this.c.getValue();
            if (imageView != null) {
                if (strX0.length() > 0) {
                    te.g.n().q(imageView, RequestParams.p().O0(strX0).S0(72).P(72));
                }
                imageView.setOnClickListener(new com.alibaba.global.payment.ui.widgets.h(this, 1));
                if (eVar.c1()) {
                    eVar.f1();
                    ke.i.e("Page_ProductList", "Page_DeepInsight_entry_exp", "a1z65.productlist.aifilter.entry", d.a(AEDetailRichTextBannerItem.TYPE_ICON, eVar.U0(), eVar.V0()));
                }
            }
        }
        RecyclerView recyclerViewX = X();
        if (recyclerViewX == null) {
            return;
        }
        if (recyclerViewX.getLayoutManager() == null) {
            recyclerViewX.setLayoutManager(new LinearLayoutManager(recyclerViewX.getContext(), 0, false));
        }
        if (this.e == null) {
            a aVar = new a(this.a, new kv1.a<e>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarHolder$bindViewModel$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final e m493invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-137671339") ? (e) iSurgeon4.surgeon$dispatch("-137671339", new Object[]{this}) : this.this$0.W();
                }
            });
            this.e = aVar;
            recyclerViewX.setAdapter(aVar);
        }
        a aVar2 = this.e;
        if (aVar2 != null) {
            aVar2.p(eVar.W0());
        }
        Z(eVar);
    }

    @Nullable
    public final e W() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1263409821") ? (e) iSurgeon.surgeon$dispatch("1263409821", new Object[]{this}) : this.f;
    }

    public final RecyclerView X() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1797985527") ? (RecyclerView) iSurgeon.surgeon$dispatch("-1797985527", new Object[]{this}) : (RecyclerView) this.d.getValue();
    }

    public final void Y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1462232638")) {
            iSurgeon.surgeon$dispatch("-1462232638", new Object[]{this});
            return;
        }
        e eVar = this.f;
        if (eVar == null) {
            return;
        }
        a aVar = this.e;
        if (aVar != null) {
            aVar.p(eVar.W0());
        }
        Z(eVar);
    }

    public final void Z(@NotNull e eVar) {
        final int iIndexOf;
        RecyclerView recyclerViewX;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874368428")) {
            iSurgeon.surgeon$dispatch("-1874368428", new Object[]{this, eVar});
            return;
        }
        kotlin.jvm.internal.i.f(eVar, "viewModel");
        String strB1 = eVar.b1();
        if (strB1 == null || (iIndexOf = eVar.W0().indexOf(strB1)) < 0 || (recyclerViewX = X()) == null) {
            return;
        }
        recyclerViewX.post(new Runnable() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.aifilter.f
            @Override // java.lang.Runnable
            public final void run() {
                DeepInsightBarHolder.T(this.a, iIndexOf);
            }
        });
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
    public final void bind(@Nullable dt.a aVar, int i, @Nullable List<? extends Object> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2065332347")) {
            iSurgeon.surgeon$dispatch("-2065332347", new Object[]{this, aVar, Integer.valueOf(i), list});
            return;
        }
        super.bind(aVar, i, list);
        e eVar = aVar instanceof e ? (e) aVar : null;
        if (eVar == null) {
            return;
        }
        V(eVar);
    }
}
