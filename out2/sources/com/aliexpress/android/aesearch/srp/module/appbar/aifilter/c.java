package com.aliexpress.android.aesearch.srp.module.appbar.aifilter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.srp.module.appbar.AppBarModule$registerDelegates$1;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import kotlin.Pair;
import kotlin.l;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c extends com.aliexpress.anc.adapter.multitype.h<e, DeepInsightBarHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final SearchEventBus a;

    @NotNull
    public final AppBarModule$registerDelegates$1 b;

    @NotNull
    public final kotlinx.coroutines.internal.f c;

    @NotNull
    public final wz.a d;

    @Nullable
    public DeepInsightBarHolder e;

    @Nullable
    public e f;

    @NotNull
    public final b g;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarDelegate$callbacks$1] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarDelegate$callbacks$2] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarDelegate$callbacks$3] */
    public c(@NotNull SearchEventBus searchEventBus, @NotNull AppBarModule$registerDelegates$1 appBarModule$registerDelegates$1) {
        kotlin.jvm.internal.i.f(searchEventBus, "eventBus");
        this.a = searchEventBus;
        this.b = appBarModule$registerDelegates$1;
        a2 a2VarA = am1.d.a();
        ax1.b bVar = q0.a;
        kotlinx.coroutines.internal.f fVarA = f0.a(kotlin.coroutines.h.a.a.b(u.a.m0(), a2VarA));
        this.c = fVarA;
        this.d = new wz.a();
        this.g = new b(new p<String, Integer, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarDelegate$callbacks$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, ((Number) obj2).intValue());
                return l.a;
            }

            public final void invoke(@NotNull String str, int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-705048365")) {
                    iSurgeon.surgeon$dispatch("-705048365", new Object[]{this, str, Integer.valueOf(i)});
                } else {
                    kotlin.jvm.internal.i.f(str, "term");
                    c.s(this.this$0, str, i);
                }
            }
        }, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarDelegate$callbacks$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m490invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m490invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1413026117")) {
                    iSurgeon.surgeon$dispatch("1413026117", new Object[]{this});
                } else {
                    this.this$0.a.c("viewall", "event_ai_panel_open_request");
                }
            }
        }, new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarDelegate$callbacks$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1564026244")) {
                    return (String) iSurgeon.surgeon$dispatch("-1564026244", new Object[]{this});
                }
                e eVar = this.this$0.f;
                if (eVar != null) {
                    return eVar.b1();
                }
                return null;
            }
        });
        searchEventBus.e("event_ai_guide_term_sync", this, fVarA, new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.aifilter.DeepInsightBarDelegate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@Nullable String str) {
                e eVarW;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "351043546")) {
                    iSurgeon.surgeon$dispatch("351043546", new Object[]{this, str});
                    return;
                }
                DeepInsightBarHolder deepInsightBarHolder = this.this$0.e;
                if (deepInsightBarHolder != null && (eVarW = deepInsightBarHolder.W()) != null) {
                    eVarW.g1(str);
                }
                DeepInsightBarHolder deepInsightBarHolder2 = this.this$0.e;
                if (deepInsightBarHolder2 != null) {
                    deepInsightBarHolder2.Y();
                }
            }
        });
    }

    public static final void s(c cVar, String str, int i) {
        String str2;
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2065324568")) {
            iSurgeon.surgeon$dispatch("2065324568", new Object[]{cVar, str, Integer.valueOf(i)});
            return;
        }
        e eVar = cVar.f;
        if (eVar == null) {
            return;
        }
        boolean zA = kotlin.jvm.internal.i.a(eVar.b1(), str);
        Pair pair = (Pair) cVar.b.invoke();
        String str3 = (String) pair.component1();
        String str4 = (String) pair.component2();
        SearchEventBus searchEventBus = cVar.a;
        if (zA) {
            eVar.T0();
            DeepInsightBarHolder deepInsightBarHolder = cVar.e;
            if (deepInsightBarHolder != null) {
                deepInsightBarHolder.Y();
            }
            String str5 = str4.length() > 0 ? str4 : str3;
            z10.i iVar = new z10.i();
            iVar.h("aiOrigQ", str3);
            iVar.h("q", str5);
            iVar.h("query", str5);
            iVar.h("keywords", str5);
            iVar.d("aiRecWords", "aiRecWordsPosition", "pinPids");
            iVar.h(AHEWrapperView.MODULE_NAME, "ChangeFromAIRapid");
            searchEventBus.c(iVar, "event_page_refresh");
            searchEventBus.c(new i10.a(InitSecurityBridge.BLANK_STRING), "ai_query_update");
            searchEventBus.c(null, "event_ai_guide_term_sync");
            str2 = str;
            eVar = eVar;
        } else {
            str2 = str;
            eVar.e1(str2);
            DeepInsightBarHolder deepInsightBarHolder2 = cVar.e;
            if (deepInsightBarHolder2 != null) {
                deepInsightBarHolder2.Y();
            }
            Pair<String, String> pairA = cVar.d.a(str2, eVar.Y0());
            if (pairA != null) {
                String strA1 = eVar.a1(str2);
                if (strA1.length() <= 0) {
                    strA1 = str4.length() > 0 ? str4 : str3;
                }
                z10.i iVar2 = new z10.i();
                iVar2.h("aiRecWords", (String) pairA.getFirst());
                iVar2.h("aiRecWordsPosition", (String) pairA.getSecond());
                iVar2.h("aiOrigQ", str3);
                iVar2.h("q", strA1);
                iVar2.h("query", strA1);
                iVar2.h("keywords", strA1);
                iVar2.d("pinPids");
                iVar2.h(AHEWrapperView.MODULE_NAME, "ChangeFromAIRapid");
                searchEventBus.c(iVar2, "event_page_refresh");
            }
            searchEventBus.c(new i10.a(eVar.a1(str2)), "ai_query_update");
            searchEventBus.c(str2, "event_ai_guide_term_sync");
        }
        DeepInsightBarHolder deepInsightBarHolder3 = cVar.e;
        if (deepInsightBarHolder3 != null) {
            deepInsightBarHolder3.Z(eVar);
        }
        ke.i.E("Page_ProductList", "Page_Barrage_clk", "a1z65.productlist.aifilter.filter", d.b(str2, i, d.d(eVar.V0(), eVar.Z0(str2)), !zA, eVar.U0()));
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        DeepInsightBarHolder deepInsightBarHolder = (DeepInsightBarHolder) viewHolder;
        e eVar = (e) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1415158009")) {
            iSurgeon.surgeon$dispatch("-1415158009", new Object[]{this, deepInsightBarHolder, eVar, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(deepInsightBarHolder, "holder");
        kotlin.jvm.internal.i.f(eVar, "item");
        this.e = deepInsightBarHolder;
        this.f = eVar;
        deepInsightBarHolder.U(eVar);
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-962384324")) {
            return (DeepInsightBarHolder) iSurgeon.surgeon$dispatch("-962384324", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        View viewInflate = layoutInflater.inflate(2131559262, viewGroup, false);
        kotlin.jvm.internal.i.e(viewInflate, "view");
        DeepInsightBarHolder deepInsightBarHolder = new DeepInsightBarHolder(viewInflate, this.g);
        this.e = deepInsightBarHolder;
        return deepInsightBarHolder;
    }

    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2074313669")) {
            iSurgeon.surgeon$dispatch("-2074313669", new Object[]{this});
            return;
        }
        this.a.h(this);
        f0.b(this.c);
        this.e = null;
        this.f = null;
    }
}
