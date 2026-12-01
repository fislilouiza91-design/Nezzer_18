package d8;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.p002lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.animation.m0;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.core.net.datasource.net.ResultException;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpress.android.search.util.utils.SearchDebugUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.framework.pojo.Province;
import com.aliexpress.service.utils.x;
import com.ut.mini.UTPageHitHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k8.b;
import kotlin.collections.r;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q0.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nActivateSuggestPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivateSuggestPresenter.kt\ncom/alibaba/aliexpress/android/search/activate/nav/suggest/ActivateSuggestPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ANCAdapterHelper.kt\ncom/aliexpress/anc/core/container/ANCAdapterHelper\n+ 6 MultiTypeAdapter.kt\ncom/aliexpress/anc/adapter/MultiTypeAdapter\n*L\n1#1,533:1\n766#2:534\n857#2,2:535\n1855#2,2:537\n766#2:539\n857#2,2:540\n23#3,5:542\n1#4:547\n70#5,2:548\n72#5:552\n150#6,2:550\n*S KotlinDebug\n*F\n+ 1 ActivateSuggestPresenter.kt\ncom/alibaba/aliexpress/android/search/activate/nav/suggest/ActivateSuggestPresenter\n*L\n159#1:534\n159#1:535,2\n160#1:537,2\n208#1:539\n208#1:540,2\n225#1:542,5\n287#1:548,2\n287#1:552\n287#1:550,2\n*E\n"})
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final FragmentActivity f12847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinearLayout f12848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f12849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ANCContainerView f12850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final l f12851e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final e f12854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public g8.a f12855i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public k f12857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public i f12858l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final j f12860n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final a8.c f12852f = new a8.c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final a8.b f12853g = new a8.b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final qa.a f12856j = new qa.a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final kotlin.e f12859m = kotlin.f.b(new kv1.a<x0>() { // from class: com.alibaba.aliexpress.android.search.activate.nav.suggest.ActivateSuggestPresenter$aheEngine$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x0 m105invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1086980494") ? (x0) iSurgeon.surgeon$dispatch("-1086980494", new Object[]{this}) : b.a.b(b.f14397a, false, 6);
        }
    });

    @FunctionalInterface
    public interface a {
        void a();
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f12862b;

        public b(String str) {
            this.f12862b = str;
        }

        public final void a(@Nullable ResultException resultException) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "989111723")) {
                iSurgeon.surgeon$dispatch("989111723", new Object[]{this, resultException});
                return;
            }
            c cVar = c.this;
            cVar.getClass();
            a8.b bVar = cVar.f12853g;
            String str = this.f12862b;
            bVar.c(str);
            cVar.n(str, false);
        }

        public final void b(Object obj) {
            i iVar = (i) obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-889365642")) {
                iSurgeon.surgeon$dispatch("-889365642", new Object[]{this, iVar});
                return;
            }
            kotlin.jvm.internal.i.f(iVar, "result");
            c cVar = c.this;
            cVar.getClass();
            cVar.f12852f.a();
            a8.b bVar = cVar.f12853g;
            String str = this.f12862b;
            bVar.c(str);
            c.c(cVar, iVar, str);
        }
    }

    public c(@NotNull FragmentActivity fragmentActivity, @NotNull LinearLayout linearLayout, @Nullable a9.a aVar) {
        ANCContainerView aNCContainerView;
        this.f12847a = fragmentActivity;
        this.f12848b = linearLayout;
        this.f12851e = new l(null);
        l lVar = new l(null);
        this.f12851e = lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1730062536")) {
            aNCContainerView = (ANCContainerView) iSurgeon.surgeon$dispatch("-1730062536", new Object[]{this});
        } else {
            ANCContainerView aNCContainerView2 = new ANCContainerView(fragmentActivity);
            aNCContainerView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            aNCContainerView2.setOverScrollMode(2);
            d dVar = new d(this);
            RecyclerView recyclerView = aNCContainerView2.getRecyclerView();
            if (recyclerView != null) {
                recyclerView.setOnTouchListener(dVar);
            }
            RecyclerView recyclerView2 = aNCContainerView2.getRecyclerView();
            if (recyclerView2 != null) {
                recyclerView2.setItemAnimator(null);
            }
            RecyclerView recyclerView3 = aNCContainerView2.getRecyclerView();
            if (recyclerView3 != null) {
                com.aliexpress.service.utils.h.a(recyclerView3);
            }
            Lifecycle lifecycle = fragmentActivity.getLifecycle();
            kotlin.jvm.internal.i.e(lifecycle, "mActivity.lifecycle");
            aNCContainerView2.bindObserver(lifecycle);
            aNCContainerView2.setEnabled(true);
            aNCContainerView2.setViewModel(lVar);
            aNCContainerView2.getAdapterHelper().o(com.alibaba.aliexpress.android.search.core.header.ahe.d.class, new com.alibaba.aliexpress.android.search.core.header.ahe.b());
            this.f12860n = new j(fragmentActivity, aVar);
            ANCAdapterHelper adapterHelper = aNCContainerView2.getAdapterHelper();
            j jVar = this.f12860n;
            if (jVar == null) {
                kotlin.jvm.internal.i.o("suggestDelegate");
                throw null;
            }
            jVar.setLifecycleOwner(adapterHelper.h());
            adapterHelper.g().E().k(y7.a.class, jVar);
            aNCContainerView = aNCContainerView2;
        }
        this.f12850d = aNCContainerView;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1467849748")) {
            iSurgeon2.surgeon$dispatch("-1467849748", new Object[]{this});
            return;
        }
        if (aVar == null) {
            return;
        }
        this.f12854h = new e(this);
        String[] strArr = (String[]) Arrays.copyOf(new String[]{SearchEventType.ACT_SUGGEST_QUERY_CLICK_V2, SearchEventType.ACT_SEARCHBAR_TEXT_CHANGED}, 2);
        e eVar = this.f12854h;
        kotlin.jvm.internal.i.c(eVar);
        aVar.d(strArr, eVar);
    }

    public static void a(c cVar, i iVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-689523690")) {
            iSurgeon.surgeon$dispatch("-689523690", new Object[]{cVar, iVar, str});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "this$0");
        kotlin.jvm.internal.i.f(iVar, "$searchDoorSuggestResult");
        kotlin.jvm.internal.i.f(str, "$keyword");
        ArrayList arrayList = iVar.f12883c;
        kotlin.jvm.internal.i.e(arrayList, "searchDoorSuggestResult.ancViewModelList");
        cVar.f12851e.p1(arrayList);
        ANCContainerView aNCContainerView = cVar.f12850d;
        aNCContainerView.requestLayout();
        ANCContainerView.scrollToPosition$default(aNCContainerView, 0, 0, false, 6, (Object) null);
        if (iVar.f12882b.size() <= 0) {
            cVar.n(str, true);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2116158180")) {
            iSurgeon2.surgeon$dispatch("2116158180", new Object[]{cVar, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            if (w.u(str, ",", false)) {
                str = t.p(str, ",", "|-f-|");
            }
            map.put("inputwords", str);
            map.put("iserror", "false");
            map.put("spm-cnt", "a1z65.search.searchguidequery");
            cVar.o(map);
            i iVar2 = cVar.f12858l;
            if (iVar2 != null) {
                qa.g.a aVar = qa.g.f15443a;
                aVar.a(map, iVar2.f12882b);
                i iVar3 = cVar.f12858l;
                kotlin.jvm.internal.i.c(iVar3);
                aVar.b(iVar3.f12884d, map);
            }
            xa.h.f16889a.a("AutoSuggestShow", map);
        } catch (Throwable th2) {
            com.aliexpress.service.utils.l.c("ActivateSuggestPresenter", d8.b.a(CodeInputView.EMPTY_TEXT, th2), new Object[0]);
        }
    }

    public static final void b(c cVar, String str, String str2, String str3) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "543305949")) {
            iSurgeon.surgeon$dispatch("543305949", new Object[]{cVar, str, str2, str3});
        } else {
            i8.g.f14005a.a(cVar.f12847a, str, str2, str3);
        }
    }

    public static final void c(final c cVar, final i iVar, final String str) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1990326400")) {
            iSurgeon.surgeon$dispatch("-1990326400", new Object[]{cVar, iVar, str});
        } else {
            cVar.f12858l = iVar;
            cVar.f12847a.runOnUiThread(new Runnable() { // from class: d8.a
                @Override // java.lang.Runnable
                public final void run() {
                    c.a(this.f12844a, iVar, str);
                }
            });
        }
    }

    public static final boolean d(c cVar) {
        String stringExtra;
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1042245297")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1042245297", new Object[]{cVar})).booleanValue();
        }
        Intent intent = cVar.f12847a.getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("hideSuggestView")) == null) {
            return false;
        }
        return stringExtra.equals("true");
    }

    public static final void e(c cVar, String str, JSONObject jSONObject, String str2) {
        cVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1730482115")) {
            iSurgeon.surgeon$dispatch("1730482115", new Object[]{cVar, str, jSONObject, "AutoSuggestClick", str2});
            return;
        }
        if (jSONObject == null) {
            return;
        }
        HashMap map = new HashMap();
        try {
            String jSONString = jSONObject.toJSONString();
            kotlin.jvm.internal.i.e(jSONString, "utLogMap.toJSONString()");
            map.put("utLogMap", jSONString);
        } catch (Exception unused) {
        }
        map.put("spm-cnt", str);
        if (str2.length() != 0) {
            map.put("queryType", str2);
        }
        ke.i.F("Search", "AutoSuggestClick", map);
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1091685536")) {
            iSurgeon.surgeon$dispatch("-1091685536", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.f12848b;
        linearLayout.removeAllViews();
        linearLayout.addView(this.f12850d);
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012856190")) {
            iSurgeon.surgeon$dispatch("-2012856190", new Object[]{this});
        } else if (this.f12857k != null) {
            qa.f.a().c(this.f12857k);
        }
    }

    @Nullable
    public final a h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-450830754") ? (a) iSurgeon.surgeon$dispatch("-450830754", new Object[]{this}) : this.f12855i;
    }

    public final void i(@Nullable g8.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85566250")) {
            iSurgeon.surgeon$dispatch("-85566250", new Object[]{this, aVar});
        } else {
            this.f12855i = aVar;
        }
    }

    public final void j(@Nullable m0 m0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1171701288")) {
            iSurgeon.surgeon$dispatch("-1171701288", new Object[]{this, m0Var});
        }
    }

    public final void k(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "642990481")) {
            iSurgeon.surgeon$dispatch("642990481", new Object[]{this, str});
        } else {
            this.f12849c = str;
        }
    }

    public final void l(@NotNull String str) {
        String str2;
        String str3 = CodeInputView.EMPTY_TEXT;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1895475228")) {
            iSurgeon.surgeon$dispatch("1895475228", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "keyword");
        com.aliexpress.service.utils.l.a("tao", "startSearchAssocWord :".concat(str), new Object[0]);
        this.f12852f.b();
        g();
        com.aliexpress.service.utils.l.a("ActivateSuggestPresenter", "取消前一个关键词推荐任务", new Object[0]);
        HashMap map = new HashMap();
        i8.b bVar = i8.b.f13995a;
        FragmentActivity fragmentActivity = this.f12847a;
        Map mapP = i8.b.p(fragmentActivity);
        if (fragmentActivity.getIntent() != null) {
            Intent intent = fragmentActivity.getIntent();
            String stringExtra = intent != null ? intent.getStringExtra("commonTransferData") : null;
            if (stringExtra != null) {
                map.put("extraParams", stringExtra);
            }
        }
        for (String str4 : mapP.keySet()) {
            map.put(str4, mapP.get(str4));
        }
        map.put("query", str);
        try {
            if (j61.a.b().k()) {
                String strValueOf = String.valueOf(j61.a.b().c().memberSeq);
                map.put("userMemberSeq", strValueOf);
                map.put("userId", strValueOf);
            }
        } catch (Throwable th2) {
            com.aliexpress.service.utils.l.c("ActivateSuggestPresenter", d8.b.a(CodeInputView.EMPTY_TEXT, th2), new Object[0]);
        }
        map.put("aggrement_version", "2.0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-877700299")) {
            str2 = (String) iSurgeon2.surgeon$dispatch("-877700299", new Object[]{this});
        } else {
            String lastCacheKey = UTPageHitHelper.getInstance().getLastCacheKey();
            str2 = (lastCacheKey == null || !w.u(lastCacheKey, "ProductList", false)) ? "index" : "srp";
        }
        map.put("page_from", str2);
        if (!x.f((String) map.get("osf"))) {
            map.put("osf", "index");
        }
        map.put("history_query", i8.f.a(this.f12849c));
        map.put("abBucket", "supportMuise");
        map.put("newNative", "true");
        map.put("pageSize", q.NOT_INSTALL_FAILED);
        Province provinceB = tg0.k.a().b();
        String str5 = provinceB != null ? provinceB.code : CodeInputView.EMPTY_TEXT;
        if (provinceB != null) {
            str3 = provinceB.name;
        }
        map.put("_state", str5);
        map.put("_stateName", str3);
        SearchDebugUtil searchDebugUtil = SearchDebugUtil.f7521a;
        if (searchDebugUtil.e() && searchDebugUtil.a("19652")) {
            List<ub.b> listB = searchDebugUtil.b();
            ArrayList<ub.b> arrayList = new ArrayList();
            for (Object obj : listB) {
                ub.b bVar2 = (ub.b) obj;
                if (bVar2.a().length() > 0 && bVar2.b().length() > 0) {
                    arrayList.add(obj);
                }
            }
            for (ub.b bVar3 : arrayList) {
                map.put(bVar3.a(), bVar3.b());
            }
        }
        Map mapC = qa.g.f15443a.c("19652", map);
        this.f12853g.a(str);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "618858602")) {
            iSurgeon3.surgeon$dispatch("618858602", new Object[]{this, mapC});
        } else if (mapC != null && !mapC.isEmpty()) {
            try {
                List listG = r.g(new String[]{"query", "osf", "sversion"});
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listG) {
                    if (!mapC.containsKey((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    HashMap map2 = new HashMap();
                    map2.put("missingParams", JSON.toJSONString(arrayList2));
                    map2.put("appId", "19652");
                    map2.put("requestParams", JSON.toJSONString(mapC));
                    sb.a.C0186a.b(20004, 10, null, null, map2);
                }
            } catch (Exception e10) {
                if (tb.a.f16105a.a() || Log.isLoggable("SearchFlowLog", 2)) {
                    e10.getMessage();
                }
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        k kVar = new k(this.f12856j, str, mapC, InstrumentAPI.support(iSurgeon4, "-2048548982") ? (x0) iSurgeon4.surgeon$dispatch("-2048548982", new Object[]{this}) : (x0) this.f12859m.getValue(), new b(str));
        this.f12857k = kVar;
        qa.f.a().b(kVar);
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1223143946")) {
            iSurgeon5.surgeon$dispatch("1223143946", new Object[]{this});
            return;
        }
        ANCContainerView aNCContainerView = this.f12850d;
        if (aNCContainerView.getVisibility() == 8) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(200L);
            aNCContainerView.startAnimation(alphaAnimation);
            aNCContainerView.setVisibility(0);
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-961530162")) {
            iSurgeon.surgeon$dispatch("-961530162", new Object[]{this});
            return;
        }
        g();
        com.aliexpress.service.utils.l.a("ActivateSuggestPresenter", "清空搜索框取消关键词推荐任务", new Object[0]);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "68472229")) {
            iSurgeon2.surgeon$dispatch("68472229", new Object[]{this});
            return;
        }
        ANCContainerView aNCContainerView = this.f12850d;
        kotlin.jvm.internal.i.d(aNCContainerView, "null cannot be cast to non-null type com.aliexpress.anc.core.container.ANCContainerView");
        if (aNCContainerView.getChildCount() > 0) {
            this.f12851e.p1(new ArrayList());
        }
        aNCContainerView.setVisibility(8);
    }

    public final void n(@Nullable String str, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656607208")) {
            iSurgeon.surgeon$dispatch("1656607208", new Object[]{this, str, Boolean.valueOf(z10)});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HashMap map = new HashMap();
            if (str != null) {
                if (w.u(str, ",", false)) {
                    str = t.p(str, ",", "|-f-|");
                }
                map.put("inputwords", str);
            }
            map.put("sug_content", CodeInputView.EMPTY_TEXT);
            if (z10) {
                map.put("iserror", "false");
            } else {
                map.put("iserror", "true");
            }
            map.put("spm-cnt", "a1z65.search.searchguidequery");
            xa.h.f16889a.a("AutoSuggestShow", map);
        } catch (Throwable th2) {
            com.aliexpress.service.utils.l.c("ActivateSuggestPresenter", d8.b.a(CodeInputView.EMPTY_TEXT, th2), new Object[0]);
        }
    }

    public final void o(HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "327016970")) {
            iSurgeon.surgeon$dispatch("327016970", new Object[]{this, map});
            return;
        }
        if (this.f12858l != null) {
            HashMap map2 = new HashMap(map);
            qa.g.a aVar = qa.g.f15443a;
            i iVar = this.f12858l;
            kotlin.jvm.internal.i.c(iVar);
            aVar.a(map2, iVar.f12882b);
            i iVar2 = this.f12858l;
            kotlin.jvm.internal.i.c(iVar2);
            aVar.b(iVar2.f12884d, map2);
            xa.h.f16889a.a("auto_suggestion_card_Exposure", map2);
        }
    }
}
