package com.aliexpress.android.aesearch.srp.module.appbar.smartnav;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.types.SmartNavSubType;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class SmartNavAppBarDelegate extends com.aliexpress.anc.adapter.multitype.h<c, SmartNavHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final SearchEventBus a;

    @NotNull
    public final g b;

    @NotNull
    public final f c;

    @NotNull
    public final e00.c d;

    @NotNull
    public final h e;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/appbar/smartnav/SmartNavAppBarDelegate$SmartNavHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SmartNavHolder extends BaseViewHolder {
    }

    public SmartNavAppBarDelegate(SearchEventBus searchEventBus) {
        g gVar = new g();
        f fVar = new f();
        e00.c cVar = new e00.c(new oz.a(0));
        h hVar = new h();
        this.a = searchEventBus;
        this.b = gVar;
        this.c = fVar;
        this.d = cVar;
        this.e = hVar;
    }

    public static final void s(SmartNavAppBarDelegate smartNavAppBarDelegate, c cVar, f00.a aVar, int i, SmartNavBarView smartNavBarView) {
        Map<String, String> mapE;
        smartNavAppBarDelegate.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-846574245")) {
            iSurgeon.surgeon$dispatch("-846574245", new Object[]{smartNavAppBarDelegate, cVar, aVar, Integer.valueOf(i), smartNavBarView});
            return;
        }
        SmartNavSubType smartNavSubTypeB1 = cVar.b1();
        SmartNavSubType smartNavSubType = SmartNavSubType.RESEARCH_NAV;
        h hVar = smartNavAppBarDelegate.e;
        if (smartNavSubTypeB1 == smartNavSubType) {
            hVar.g(cVar, aVar, i);
            String str = aVar.b().get("q");
            if (str == null || w.E(str)) {
                str = null;
            }
            if (str != null) {
                Uri.Builder builderBuildUpon = Uri.parse("https://m.aliexpress.com/search.htm").buildUpon();
                for (Map.Entry<String, String> entry : aVar.b().entrySet()) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                }
                i.e(builderBuildUpon, "builder");
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "664934079")) {
                    iSurgeon2.surgeon$dispatch("664934079", new Object[]{smartNavAppBarDelegate, builderBuildUpon, cVar, aVar});
                } else {
                    String str2 = aVar.g().get("guide_trace_template");
                    String str3 = aVar.i().get("mod_name");
                    String str4 = aVar.i().get("term_id");
                    String strV0 = aVar.i().get("type");
                    if (strV0 == null) {
                        strV0 = cVar.V0();
                    }
                    for (Map.Entry<String, String> entry2 : smartNavAppBarDelegate.d.a(str3, str4, strV0, null, str2 != null ? com.alibaba.global.payment.cards.d.a("guide_trace_template", str2) : null, false, true).a().entrySet()) {
                        builderBuildUpon.appendQueryParameter(entry2.getKey(), entry2.getValue());
                    }
                }
                Nav.d(smartNavBarView.getContext()).z(builderBuildUpon.build().toString());
                return;
            }
            return;
        }
        if (aVar.e()) {
            hVar.f(cVar, aVar, i);
        } else {
            hVar.g(cVar, aVar, i);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1409774487")) {
            mapE = (Map) iSurgeon3.surgeon$dispatch("1409774487", new Object[]{smartNavAppBarDelegate, cVar});
        } else {
            String strZ0 = cVar.Z0();
            if (strZ0 == null) {
                mapE = i0.e();
            } else {
                String strY0 = cVar.Y0();
                if (strY0 == null) {
                    strY0 = ",";
                }
                String str5 = strY0;
                List<f00.a> listW0 = cVar.W0();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listW0) {
                    if (((f00.a) obj).e()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String strF = ((f00.a) it.next()).f();
                    if (strF != null) {
                        arrayList2.add(strF);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (!w.E((String) obj2)) {
                        arrayList3.add(obj2);
                    }
                }
                mapE = arrayList3.isEmpty() ? i0.e() : com.alibaba.global.payment.cards.d.a(strZ0, y.N(arrayList3, str5, (String) null, (String) null, (l) null, 62));
            }
        }
        z10.i iVarA = smartNavAppBarDelegate.c.a(cVar, aVar, mapE);
        cVar.h1(smartNavAppBarDelegate.b.a(cVar.W0(), aVar, cVar.a1()));
        smartNavBarView.updateOptimistic(cVar);
        SearchEventBus searchEventBus = smartNavAppBarDelegate.a;
        if (searchEventBus != null) {
            searchEventBus.c(iVarA, "event_page_refresh");
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        SmartNavHolder smartNavHolder = (SmartNavHolder) viewHolder;
        final c cVar = (c) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1604677927")) {
            iSurgeon.surgeon$dispatch("-1604677927", new Object[]{this, smartNavHolder, cVar, Integer.valueOf(i)});
            return;
        }
        i.f(smartNavHolder, "holder");
        i.f(cVar, "item");
        ((RecyclerView.ViewHolder) smartNavHolder).itemView.setVisibility((cVar.isShow() && cVar.c1()) ? 0 : 8);
        View view = ((RecyclerView.ViewHolder) smartNavHolder).itemView;
        final SmartNavBarView smartNavBarView = view instanceof SmartNavBarView ? (SmartNavBarView) view : null;
        if (smartNavBarView != null && cVar.isShow() && cVar.c1()) {
            smartNavBarView.bindData(cVar, new p<f00.a, Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.smartnav.SmartNavAppBarDelegate.onBindViewHolder.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    invoke((f00.a) obj2, ((Number) obj3).intValue());
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull f00.a aVar, int i2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-946601194")) {
                        iSurgeon2.surgeon$dispatch("-946601194", new Object[]{this, aVar, Integer.valueOf(i2)});
                    } else {
                        i.f(aVar, "clickedItem");
                        SmartNavAppBarDelegate.s(SmartNavAppBarDelegate.this, cVar, aVar, i2, smartNavBarView);
                    }
                }
            });
            cVar.g1(new l<List<? extends f00.a>, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.smartnav.SmartNavAppBarDelegate.onBindViewHolder.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((List<f00.a>) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull List<f00.a> list) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1740470328")) {
                        iSurgeon2.surgeon$dispatch("1740470328", new Object[]{this, list});
                    } else {
                        i.f(list, "it");
                        smartNavBarView.updateOptimistic(cVar);
                    }
                }
            });
            this.e.h(cVar);
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1007630359")) {
            return (SmartNavHolder) iSurgeon.surgeon$dispatch("-1007630359", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        SmartNavBarView smartNavBarView = new SmartNavBarView(context, null, 0, 6, null);
        smartNavBarView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new SmartNavHolder(smartNavBarView);
    }
}
