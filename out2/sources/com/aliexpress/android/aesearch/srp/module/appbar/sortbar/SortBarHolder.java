package com.aliexpress.android.aesearch.srp.module.appbar.sortbar;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.android.aesearch.srp.module.appbar.sortbar.types.PriceSortState;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import ke.i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/sortbar/SortBarHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SortBarHolder extends BaseViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SortBarDelegate$onCreateViewHolder$1 a;

    @NotNull
    public final SortBarDelegate$onCreateViewHolder$2 b;

    @NotNull
    public final h00.a c;

    @NotNull
    public final iy.a d;

    @Nullable
    public c e;

    public SortBarHolder() {
        throw null;
    }

    public SortBarHolder(View view, SortBarDelegate$onCreateViewHolder$1 sortBarDelegate$onCreateViewHolder$1, SortBarDelegate$onCreateViewHolder$2 sortBarDelegate$onCreateViewHolder$2) {
        h00.a aVar = new h00.a();
        super(view);
        this.a = sortBarDelegate$onCreateViewHolder$1;
        this.b = sortBarDelegate$onCreateViewHolder$2;
        this.c = aVar;
        this.d = new iy.a(view);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void S(SortBarHolder sortBarHolder, int i, boolean z, g00.b bVar) throws NoWhenBranchMatchedException {
        sortBarHolder.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142431481")) {
            iSurgeon.surgeon$dispatch("2142431481", new Object[]{sortBarHolder, Integer.valueOf(i), Boolean.valueOf(z), bVar});
            return;
        }
        String str = InitSecurityBridge.BLANK_STRING;
        h00.a aVar = sortBarHolder.c;
        if (z) {
            c cVar = sortBarHolder.e;
            if (cVar == null) {
                return;
            }
            PriceSortState priceSortStateP = cVar.p(i);
            g00.c cVar2 = (g00.c) y.J(i, bVar.a());
            String strE = cVar2 != null ? cVar2.e() : null;
            if (strE != null) {
                str = strE;
            }
            Pair<PriceSortState, Pair<String, String>> pairD = aVar.d(priceSortStateP, str);
            PriceSortState priceSortState = (PriceSortState) pairD.component1();
            Pair pair = (Pair) pairD.component2();
            cVar.s(i, priceSortState);
            sortBarHolder.U((String) pair.getFirst(), (String) pair.getSecond(), bVar.b());
            return;
        }
        Pair pairC = aVar.c(i, bVar.a());
        List<g00.c> list = (List) pairC.component1();
        Pair pair2 = (Pair) pairC.component2();
        c cVar3 = sortBarHolder.e;
        if (cVar3 != null) {
            cVar3.q(list);
        }
        if (pair2 != null) {
            sortBarHolder.U((String) pair2.getFirst(), (String) pair2.getSecond(), bVar.b());
            return;
        }
        String strB = bVar.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1509768442")) {
            iSurgeon2.surgeon$dispatch("1509768442", new Object[]{sortBarHolder, strB});
        } else {
            i.F("Page_ProductList", "SortByRule", aVar.a(InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, strB));
            sortBarHolder.b.invoke(strB);
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.aliexpress.android.aesearch.srp.module.appbar.sortbar.SortBarHolder$bind$1$1] */
    public final void T(@NotNull b bVar) {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360500688")) {
            iSurgeon.surgeon$dispatch("-1360500688", new Object[]{this, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, "viewModel");
        final g00.b bVarU0 = bVar.U0();
        if (!bVar.isShow() || bVarU0 == null) {
            ((RecyclerView.ViewHolder) this).itemView.setVisibility(8);
            return;
        }
        ((RecyclerView.ViewHolder) this).itemView.setVisibility(0);
        iy.a aVar = this.d;
        RecyclerView recyclerViewB = aVar.b(2131366468);
        if (recyclerViewB != null) {
            RecyclerView recyclerView = recyclerViewB;
            if (recyclerView.getLayoutManager() == null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                recyclerView.setNestedScrollingEnabled(false);
            }
            if (this.e == null) {
                c cVar = new c(this.c, new p<Integer, Boolean, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.sortbar.SortBarHolder$bind$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
                        invoke(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
                        return l.a;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(int i, boolean z) throws NoWhenBranchMatchedException {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-258788577")) {
                            iSurgeon2.surgeon$dispatch("-258788577", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
                        } else {
                            SortBarHolder.S(this.this$0, i, z, bVarU0);
                        }
                    }
                });
                this.e = cVar;
                recyclerView.setAdapter(cVar);
            }
        }
        c cVar2 = this.e;
        if (cVar2 != null) {
            cVar2.q(bVarU0.a());
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "369868517")) {
            iSurgeon2.surgeon$dispatch("369868517", new Object[]{this, bVar});
            return;
        }
        g00.a aVarT0 = bVar.T0();
        if (aVarT0 == null || !aVarT0.b() || (strA = aVarT0.a()) == null || strA.length() == 0) {
            aVar.t(2131363172, false);
            return;
        }
        aVar.t(2131363172, true);
        RemoteImageView remoteImageViewB = aVar.b(2131363172);
        if (remoteImageViewB != null) {
            g.n().q(remoteImageViewB, RequestParams.p().O0(aVarT0.a()).S0(36).P(36));
        }
        aVar.p(2131363172, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.sortbar.SortBarHolder$bindDsaIcon$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m513invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m513invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1734848311")) {
                    iSurgeon3.surgeon$dispatch("1734848311", new Object[]{this});
                } else {
                    i.F("Page_ProductList", "page_search_sorticon_click", (Map) null);
                    androidx.recyclerview.widget.a.c(((RecyclerView.ViewHolder) this.this$0).itemView, "https://www.aliexpress.com/p/search-dsa-description-page/index.html?pha_manifest=search&adc_popup=true&adc_popup_ratio=0.5&isTransparent=true&needLogin=false");
                }
            }
        });
    }

    public final void U(String str, String str2, String str3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "855306792")) {
            iSurgeon.surgeon$dispatch("855306792", new Object[]{this, str, str2, str3});
        } else {
            i.F("Page_ProductList", "SortByRule", this.c.a(str, str2, str3));
            invoke(str, str2, str3);
        }
    }

    @Override // com.aliexpress.anc.adapter.base.AbstractANCViewHolder
    public final void bind(@Nullable dt.a aVar, int i, @Nullable List<? extends Object> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1734322516")) {
            iSurgeon.surgeon$dispatch("-1734322516", new Object[]{this, aVar, Integer.valueOf(i), list});
            return;
        }
        super.bind(aVar, i, list);
        b bVar = aVar instanceof b ? (b) aVar : null;
        if (bVar == null) {
            return;
        }
        T(bVar);
    }
}
