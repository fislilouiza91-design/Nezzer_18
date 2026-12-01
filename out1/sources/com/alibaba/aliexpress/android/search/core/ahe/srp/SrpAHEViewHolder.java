package com.alibaba.aliexpress.android.search.core.ahe.srp;

import ab.c;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.o;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder;
import com.alibaba.aliexpress.android.search.core.ahe.holder.q;
import com.alibaba.aliexpress.android.search.core.net.datasource.ListStyle;
import com.alibaba.aliexpress.android.search.core.net.datasource.constant.SearchPageParams;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.aepageflash.PageFlashCenter;
import com.aliexpress.android.moduleaidetail.ui.event.j;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kv1.l;
import l8.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rb.d;
import w9.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/ahe/srp/SrpAHEViewHolder;", "Lcom/alibaba/aliexpress/android/search/core/ahe/holder/BaseAHEViewHolder;", "Lkotlin/l;", "destroy", "()V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSrpAHEViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrpAHEViewHolder.kt\ncom/alibaba/aliexpress/android/search/core/ahe/srp/SrpAHEViewHolder\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,312:1\n24#2,4:313\n215#3,2:317\n*S KotlinDebug\n*F\n+ 1 SrpAHEViewHolder.kt\ncom/alibaba/aliexpress/android/search/core/ahe/srp/SrpAHEViewHolder\n*L\n59#1:313,4\n177#1:317,2\n*E\n"})
public final class SrpAHEViewHolder extends BaseAHEViewHolder {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f6936t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f6937u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f6938v;

    public SrpAHEViewHolder(@NotNull FrameLayout frameLayout) {
        super(frameLayout);
        this.f6936t = 6;
    }

    public static void L0(JSONObject jSONObject) {
        String config;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-627805700")) {
            iSurgeon.surgeon$dispatch("-627805700", new Object[]{jSONObject});
            return;
        }
        i.f(jSONObject, "$extraStatus");
        PageFlashCenter.a aVar = PageFlashCenter.j;
        if (aVar.a().e("L-Detail-local") && (config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "flash_local_source_scene", "sea, rec")) != null && w.u(config, "sea", false)) {
            aVar.a().w(jSONObject);
        }
    }

    public static void M0(JSONObject jSONObject) {
        String config;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-298039939")) {
            iSurgeon.surgeon$dispatch("-298039939", new Object[]{jSONObject});
            return;
        }
        i.f(jSONObject, "$extraStatus");
        PageFlashCenter.a aVar = PageFlashCenter.j;
        if (aVar.a().e("L-Detail-local") && (config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "flash_local_source_scene", "sea, rec")) != null && w.u(config, "sea", false)) {
            aVar.a().w(jSONObject);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void A0(@NotNull JSONObject jSONObject) {
        String config;
        a viewAdapter;
        l<d, kotlin.l> lVarF;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-356724014")) {
            iSurgeon.surgeon$dispatch("-356724014", new Object[]{this, jSONObject});
            return;
        }
        i.f(jSONObject, "extraStatus");
        super.A0(jSONObject);
        try {
            ya.a aVar = ya.a.f17282a;
            if (aVar.a()) {
                c.f106a.a(new j(jSONObject, 4));
                return;
            }
            if (!aVar.f()) {
                PageFlashCenter.a aVar2 = PageFlashCenter.j;
                if (aVar2.a().e("L-Detail-local") && (config = OrangeConfig.getInstance().getConfig("ae_detail_ab", "flash_local_source_scene", "sea, rec")) != null && w.u(config, "sea", false)) {
                    aVar2.a().w(jSONObject);
                    return;
                }
                return;
            }
            o oVar = new o(jSONObject, 5);
            w8.a<?> aVarK0 = k0();
            if (aVarK0 == null || (viewAdapter = aVarK0.getViewAdapter()) == null || (lVarF = viewAdapter.f()) == null) {
                return;
            }
            lVarF.invoke(new d(SearchEventType.SEARCH_HANDLER_THREAD_EVENT, oVar, null, new Object[0], 4));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void F0(@Nullable AHEListBean aHEListBean) {
        b searchResult;
        y9.b<?> dataSource;
        JSONObject jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "292229101")) {
            iSurgeon.surgeon$dispatch("292229101", new Object[]{this, aHEListBean});
            return;
        }
        if (aHEListBean == null) {
            return;
        }
        try {
            HashMap map = new HashMap();
            w8.a<?> aVarK0 = k0();
            if (aVarK0 != null && (searchResult = aVarK0.getSearchResult()) != null && (dataSource = searchResult.getDataSource()) != null) {
                String strK = dataSource.k(SearchPageParams.KEY_QUERY);
                i.e(strK, "query");
                map.put(SearchPageParams.KEY_QUERY, strK);
                String string = aHEListBean.getModel().getString("productId");
                JSONObject jSONObject2 = aHEListBean.getModel().getJSONObject("trace");
                if (jSONObject2 != null && (jSONObject = jSONObject2.getJSONObject("click")) != null) {
                    String string2 = jSONObject.getString("algo_pvid");
                    i.e(string2, "pvid");
                    map.put("pvid", string2);
                }
                if (aHEListBean.getModel().getJSONObject("p4p") != null) {
                    map.put("isAd", "true");
                }
                l9.a.a().b(n9.a.f14875c.a(CodeInputView.EMPTY_TEXT + string, map));
                N0();
            }
        } catch (Exception unused) {
        }
    }

    public final void N0() {
        w8.a<?> aVarK0;
        com.alibaba.aliexpress.android.search.core.monitor.analysis.a searchMonitor;
        b searchResult;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        JSONObject jSONObject;
        int itemCount = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "933204652")) {
            iSurgeon.surgeon$dispatch("933204652", new Object[]{this});
            return;
        }
        try {
            JSONObject jSONObjectE0 = e0();
            Integer integer = (jSONObjectE0 == null || (jSONObject = jSONObjectE0.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_status)) == null) ? null : jSONObject.getInteger("index");
            int iIntValue = integer == null ? 0 : integer.intValue();
            w8.a<?> aVarK1 = k0();
            if (aVarK1 != null && (searchResult = aVarK1.getSearchResult()) != null && (recyclerView = searchResult.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                itemCount = adapter.getItemCount();
            }
            if (iIntValue == itemCount - 2 && (aVarK0 = k0()) != null && (searchMonitor = aVarK0.getSearchMonitor()) != null) {
                searchMonitor.b();
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(g.a(th2));
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final boolean U(int i10) {
        b searchResult;
        com.alibaba.aliexpress.android.search.core.monitor.analysis.a searchMonitor;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1035039277")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1035039277", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        w8.a<?> aVarK0 = k0();
        if (i10 < this.f6936t && za.b.f17439a.o() && !k9.a.f14398a.a() && (aVarK0 == null || (searchMonitor = aVarK0.getSearchMonitor()) == null || !searchMonitor.e())) {
            ListStyle listStyle = null;
            if (!(aVarK0 != null)) {
                aVarK0 = null;
            }
            if (aVarK0 != null && (searchResult = aVarK0.getSearchResult()) != null) {
                listStyle = searchResult.getListStyle();
            }
            if (listStyle == ListStyle.WATERFALL) {
                return true;
            }
        }
        return super.U(i10);
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void W(@NotNull q qVar, @NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-877826454")) {
            iSurgeon.surgeon$dispatch("-877826454", new Object[]{this, qVar, jSONObject, jSONObject2});
            return;
        }
        v8.b bVar = v8.b.f16656a;
        w8.a<?> aVarK0 = k0();
        b searchResult = aVarK0 != null ? aVarK0.getSearchResult() : null;
        bVar.g(qVar, jSONObject, jSONObject2, searchResult instanceof la.a ? (la.a) searchResult : null, Boolean.valueOf(this.f6937u));
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void X(int i10, @Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1763274227")) {
            iSurgeon.surgeon$dispatch("-1763274227", new Object[]{this, jSONObject, Integer.valueOf(i10)});
        } else {
            super.X(i10, jSONObject);
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final boolean Y(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1184561890")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1184561890", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        return super.Y(i10) && i10 >= 6;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-286975460")) {
            iSurgeon.surgeon$dispatch("-286975460", new Object[]{this});
        } else {
            v8.c.f16657a.b(g0());
            y8.a.f17238a.c(g0());
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final boolean m0(@NotNull w8.a<?> aVar) {
        Boolean showFeedback;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-161527535")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-161527535", new Object[]{this, aVar})).booleanValue();
        }
        i.f(aVar, "item");
        b searchResult = aVar.getSearchResult();
        if ((searchResult != null ? searchResult.getShowFeedback() : null) == null) {
            this.f6937u = false;
        }
        b searchResult2 = aVar.getSearchResult();
        boolean zBooleanValue = (searchResult2 == null || (showFeedback = searchResult2.getShowFeedback()) == null) ? false : showFeedback.booleanValue();
        boolean z10 = this.f6937u != zBooleanValue;
        if (z10) {
            this.f6937u = zBooleanValue;
        }
        return z10;
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void o0(int i10, boolean z10) {
        com.alibaba.aliexpress.android.search.core.monitor.analysis.a searchMonitor;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "195082890")) {
            iSurgeon.surgeon$dispatch("195082890", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        try {
            AHERootView aHERootViewG0 = g0();
            i.c(aHERootViewG0);
            AHERuntimeContext aHERuntimeContext = aHERootViewG0.getExpandWidgetNode().getAHERuntimeContext();
            HashMap map = new HashMap();
            Map<String, String> mapG = aHERuntimeContext.g();
            if (mapG != null) {
                for (Map.Entry<String, String> entry : mapG.entrySet()) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            map.put("templateName", aHERuntimeContext.k().name);
            map.put("isFromCache", String.valueOf(z10));
            map.put("position", String.valueOf(i10));
            map.put("waterfallStartTime", String.valueOf(this.f6938v));
            map.put("waterfallEndTime", String.valueOf(System.currentTimeMillis()));
            map.put("waterfallCostTime", String.valueOf(System.currentTimeMillis() - this.f6938v));
            w8.a<?> aVarK0 = k0();
            if (aVarK0 == null || (searchMonitor = aVarK0.getSearchMonitor()) == null) {
                return;
            }
            searchMonitor.a(map);
        } catch (Exception e10) {
            G0(e10.getMessage());
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final boolean p0(@NotNull AHETemplateItem aHETemplateItem, int i10) {
        com.alibaba.aliexpress.android.search.core.monitor.analysis.a searchMonitor;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-232266724")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-232266724", new Object[]{this, aHETemplateItem, Integer.valueOf(i10)})).booleanValue();
        }
        Context contextH0 = h0();
        w8.a<?> aVarK0 = k0();
        return com.alibaba.aliexpress.android.search.core.monitor.optimize.c.b(contextH0, aHETemplateItem, i10, (aVarK0 == null || (searchMonitor = aVarK0.getSearchMonitor()) == null || !searchMonitor.e()) ? false : true);
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void s0() {
        com.alibaba.aliexpress.android.search.core.monitor.analysis.a searchMonitor;
        boolean z10 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "871561510")) {
            iSurgeon.surgeon$dispatch("871561510", new Object[]{this});
            return;
        }
        com.alibaba.aliexpress.android.search.core.monitor.optimize.c cVar = com.alibaba.aliexpress.android.search.core.monitor.optimize.c.f7073a;
        Context contextH0 = h0();
        w8.a<?> aVarK0 = k0();
        if (aVarK0 != null && (searchMonitor = aVarK0.getSearchMonitor()) != null && !searchMonitor.e()) {
            z10 = true;
        }
        if (cVar.d(contextH0, !z10)) {
            super.s0();
        } else {
            tb.a.f16105a.a();
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void t0(@NotNull Context context, int i10, @NotNull w8.a<?> aVar) {
        JSONObject mStorage;
        boolean z10 = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826197450")) {
            iSurgeon.surgeon$dispatch("-1826197450", new Object[]{this, context, Integer.valueOf(i10), aVar});
            return;
        }
        i.f(context, "context");
        i.f(aVar, "item");
        com.alibaba.aliexpress.android.search.core.monitor.analysis.a searchMonitor = aVar.getSearchMonitor();
        if (searchMonitor != null) {
            searchMonitor.d();
        }
        this.f6938v = System.currentTimeMillis();
        try {
            com.alibaba.aliexpress.android.search.core.monitor.optimize.c cVar = com.alibaba.aliexpress.android.search.core.monitor.optimize.c.f7073a;
            com.alibaba.aliexpress.android.search.core.monitor.analysis.a searchMonitor2 = aVar.getSearchMonitor();
            if (searchMonitor2 == null || !searchMonitor2.e()) {
                z10 = false;
            }
            cVar.a(i10, this, context, z10);
            super.t0(context, i10, aVar);
            AHEListBean aHEListBeanD0 = d0();
            if (aHEListBeanD0 == null || (mStorage = aHEListBeanD0.getMStorage()) == null) {
                return;
            }
            mStorage.put("playPriceAnim", "false");
        } catch (Exception unused) {
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    @Nullable
    public final JSONObject u0(@NotNull BaseAHEViewHolder baseAHEViewHolder, @Nullable AHEListBean aHEListBean, int i10, boolean z10, @NotNull ListStyle listStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2002990883")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-2002990883", new Object[]{this, baseAHEViewHolder, aHEListBean, Integer.valueOf(i10), Boolean.valueOf(z10), listStyle});
        }
        i.f(listStyle, "listStyle");
        System.currentTimeMillis();
        if (Z(aHEListBean)) {
            this.f6937u = false;
        }
        return super.u0(baseAHEViewHolder, aHEListBean, i10, z10, listStyle);
    }

    @Override // com.alibaba.aliexpress.android.search.core.ahe.holder.BaseAHEViewHolder
    public final void w0(@Nullable JSONObject jSONObject) {
        la.a aVarO0;
        b searchResult;
        com.alibaba.aliexpress.android.search.core.monitor.analysis.a searchMonitor;
        a viewAdapter;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "516506147")) {
            iSurgeon.surgeon$dispatch("516506147", new Object[]{this, jSONObject});
            return;
        }
        super.w0(jSONObject);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "296590423")) {
            iSurgeon2.surgeon$dispatch("296590423", new Object[]{this, jSONObject});
        } else {
            try {
                w8.a<?> aVarK0 = k0();
                Integer numValueOf = null;
                if (((aVarK0 == null || (searchResult = aVarK0.getSearchResult()) == null) ? null : searchResult.getRecyclerView()) != null) {
                    w8.a<?> aVarK1 = k0();
                    t8.b bVar = aVarK1 instanceof t8.b ? (t8.b) aVarK1 : null;
                    if (bVar != null && (aVarO0 = bVar.O0()) != null) {
                        numValueOf = Integer.valueOf(aVarO0.a());
                    }
                    if (numValueOf == null || numValueOf.intValue() == 0) {
                        s9.a.b(jSONObject);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        w8.a<?> aVarK2 = k0();
        if (aVarK2 != null && (viewAdapter = aVarK2.getViewAdapter()) != null) {
            viewAdapter.a();
        }
        w8.a<?> aVarK3 = k0();
        if (aVarK3 == null || (searchMonitor = aVarK3.getSearchMonitor()) == null) {
            return;
        }
        searchMonitor.c();
    }
}
