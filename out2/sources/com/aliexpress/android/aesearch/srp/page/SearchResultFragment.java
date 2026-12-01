package com.aliexpress.android.aesearch.srp.page;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.z0;
import com.ahe.android.hybridengine.AHEEngineConfig;
import com.ahe.android.hybridengine.x0;
import com.ahe.jscore.sdk.context.AHEJSContextConfig;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelModule;
import com.aliexpress.android.aesearch.srp.module.brandzone.BrandZoneBackgroundModule;
import com.aliexpress.android.aesearch.srp.module.buildin.AESearchFilterPlugin;
import com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule;
import com.aliexpress.android.aesearch.srp.module.buildin.FilterSearchRapidProperty;
import com.aliexpress.android.aesearch.srp.module.direct.DirectJumpModule;
import com.aliexpress.android.aesearch.srp.module.feedback.FeedbackModule;
import com.aliexpress.android.aesearch.srp.module.performance.PerformanceOptimizationModule;
import com.aliexpress.android.aesearch.srp.module.popx.POPxModule;
import com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarModule;
import com.aliexpress.android.aesearch.srp.module.searchbar.SearchBarView;
import com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.ShoppingCartFloatingModule;
import com.aliexpress.android.aesearch.srp.module.waterfall.ItemListModule;
import com.aliexpress.android.aesearch.srp.module.waterfall.k;
import com.aliexpress.android.aesearch.srp.module.whitescreenmonitor.WhiteScreenMonitorModule;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicFragment;
import com.ut.mini.UTAnalytics;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.text.w;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/page/SearchResultFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SearchResultFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public SearchPageViewModel a;

    @NotNull
    public final d b = new d();

    @NotNull
    public final SearchEventBus c = new SearchEventBus();

    @Nullable
    public x0 d;

    @Nullable
    public kotlinx.coroutines.internal.f e;

    @Nullable
    public String f;

    public static void E2(SearchResultFragment searchResultFragment, k kVar) {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-557018775")) {
            iSurgeon.surgeon$dispatch("-557018775", new Object[]{searchResultFragment, kVar});
            return;
        }
        boolean z2 = kVar instanceof k.c;
        d dVar = searchResultFragment.b;
        SearchEventBus searchEventBus = searchResultFragment.c;
        if (!z2) {
            if (!(kVar instanceof k.d)) {
                kotlin.jvm.internal.i.e(kVar, "action");
                dVar.c(kVar);
                return;
            }
            k.d dVar2 = (k.d) kVar;
            if (dVar2.a().d()) {
                searchResultFragment.J2();
            }
            kotlin.jvm.internal.i.e(kVar, "action");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "499716257")) {
                iSurgeon2.surgeon$dispatch("499716257", new Object[]{searchResultFragment, dVar2});
            } else {
                SearchPageViewModel searchPageViewModel = searchResultFragment.a;
                if (searchPageViewModel == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                boolean zG1 = searchPageViewModel.g1();
                SearchPageViewModel searchPageViewModel2 = searchResultFragment.a;
                if (searchPageViewModel2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                boolean zF1 = searchPageViewModel2.f1();
                String strB = dVar2.a().b();
                if (strB == null) {
                    strB = InitSecurityBridge.BLANK_STRING;
                }
                searchEventBus.c(new v00.d(strB, dVar2.a().a(), zG1, zF1), "event_search_request_error");
            }
            dVar.c(kVar);
            return;
        }
        kotlin.jvm.internal.i.e(kVar, "action");
        k.c cVar = (k.c) kVar;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1916747563")) {
            iSurgeon3.surgeon$dispatch("1916747563", new Object[]{searchResultFragment, cVar});
        } else {
            if (cVar.h()) {
                List<wx.a> listB = cVar.b();
                if (!(listB instanceof Collection) || !listB.isEmpty()) {
                    Iterator<T> it = listB.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!(((wx.a) it.next()) instanceof p10.b)) {
                                z = false;
                            }
                        }
                    }
                }
                z = true;
            } else {
                z = false;
            }
            SearchPageViewModel searchPageViewModel3 = searchResultFragment.a;
            if (searchPageViewModel3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            long jE1 = searchPageViewModel3.e1();
            SearchPageViewModel searchPageViewModel4 = searchResultFragment.a;
            if (searchPageViewModel4 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            searchEventBus.c(new v00.c(jE1, searchPageViewModel4.i1(), z), "event_search_data_received");
        }
        searchEventBus.c(null, "event_appbar_render_start");
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "170830089")) {
            iSurgeon4.surgeon$dispatch("170830089", new Object[]{searchResultFragment});
        } else {
            SearchPageViewModel searchPageViewModel5 = searchResultFragment.a;
            if (searchPageViewModel5 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            fy.a aVarH1 = searchPageViewModel5.h1();
            if (aVarH1 != null && searchResultFragment.getArguments() != null) {
                try {
                    String str = searchResultFragment.f;
                    if (str != null && !w.E(str)) {
                        UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(searchResultFragment.f);
                    }
                } catch (Exception unused) {
                }
                SearchPageViewModel searchPageViewModel6 = searchResultFragment.a;
                if (searchPageViewModel6 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                boolean zX0 = searchPageViewModel6.X0();
                SearchPageViewModel searchPageViewModel7 = searchResultFragment.a;
                if (searchPageViewModel7 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                boolean zQ1 = searchPageViewModel7.q1();
                boolean z3 = !zQ1;
                SearchPageViewModel searchPageViewModel8 = searchResultFragment.a;
                if (searchPageViewModel8 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                Map<String, String> mapP1 = searchPageViewModel8.p1();
                SearchPageViewModel searchPageViewModel9 = searchResultFragment.a;
                if (searchPageViewModel9 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                Map<String, String> mapB = searchPageViewModel9.j1().b();
                SearchPageViewModel searchPageViewModel10 = searchResultFragment.a;
                if (searchPageViewModel10 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                Map mapW0 = searchPageViewModel8.W0(searchResultFragment, aVarH1, mapP1, mapB, searchPageViewModel10.Z0(), zX0, z3);
                try {
                    if (zX0) {
                        ke.i.B(searchResultFragment, false, mapW0);
                    } else {
                        ke.i.A(searchResultFragment, false);
                        ke.i.M(searchResultFragment.getSpmTracker().c(), searchResultFragment);
                        ke.i.z(searchResultFragment, false, mapW0);
                    }
                } catch (Exception unused2) {
                }
                if (!zQ1) {
                    SearchPageViewModel searchPageViewModel11 = searchResultFragment.a;
                    if (searchPageViewModel11 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    searchPageViewModel11.G1();
                }
            }
        }
        dVar.c(kVar);
        searchEventBus.c(null, "event_appbar_render_end");
    }

    public static void F2(SearchResultFragment searchResultFragment, Boolean bool) {
        r10.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1297618425")) {
            iSurgeon.surgeon$dispatch("-1297618425", new Object[]{searchResultFragment, bool});
            return;
        }
        kotlin.jvm.internal.i.e(bool, "loading");
        if (!bool.booleanValue() || (aVar = (r10.a) searchResultFragment.b.b("__skeleton__")) == null) {
            return;
        }
        aVar.q();
    }

    public static void G2(View view, FragmentActivity fragmentActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1516986813")) {
            iSurgeon.surgeon$dispatch("-1516986813", new Object[]{fragmentActivity, view});
        } else {
            fragmentActivity.startActivity(new Intent("android.settings.SETTINGS"));
        }
    }

    public static void H2(SearchResultFragment searchResultFragment, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129422170")) {
            iSurgeon.surgeon$dispatch("-129422170", new Object[]{searchResultFragment, bool});
            return;
        }
        a10.f fVar = (a10.f) searchResultFragment.b.b("__page_loading__");
        kotlin.jvm.internal.i.e(bool, "refreshing");
        if (bool.booleanValue()) {
            if (fVar != null) {
                fVar.q();
            }
        } else if (fVar != null) {
            fVar.p();
        }
    }

    public static void I2(SearchResultFragment searchResultFragment, a20.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "434291676")) {
            iSurgeon.surgeon$dispatch("434291676", new Object[]{searchResultFragment, bVar});
        } else {
            if (bVar == null || !bVar.d()) {
                return;
            }
            searchResultFragment.J2();
        }
    }

    public final void J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "446143685")) {
            iSurgeon.surgeon$dispatch("446143685", new Object[]{this});
            return;
        }
        try {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ej.a.c(activity, activity.getString(2131889843), 0, activity.getString(2131889825), new com.alibaba.global.payment.ui.viewholder2.a(activity, 2));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459964421")) {
            return (Map) iSurgeon.surgeon$dispatch("-459964421", new Object[]{this});
        }
        Map<String, String> kvMap = super.getKvMap();
        try {
            String strA = sc.c.a();
            if (strA != null && !w.E(strA)) {
                kotlin.jvm.internal.i.e(kvMap, "params");
                kvMap.put("_lang", strA);
            }
        } catch (Exception unused) {
        }
        Bundle arguments = getArguments();
        String str = "N";
        if (arguments != null) {
            String string = arguments.getString("isUsedCell", "N");
            kotlin.jvm.internal.i.e(kvMap, "params");
            if (string != null && !w.E(string)) {
                str = string;
            }
            kvMap.put("isUsedCell", str);
            String string2 = arguments.getString("is_AutoSuggest_Word", null);
            if (string2 != null && !w.E(string2)) {
                kvMap.put("is_AutoSuggest_Word", string2);
            }
        } else {
            kotlin.jvm.internal.i.e(kvMap, "params");
            kvMap.put("isUsedCell", "N");
        }
        try {
            SearchPageViewModel searchPageViewModel = this.a;
            if (searchPageViewModel != null) {
                fy.a aVarH1 = searchPageViewModel.h1();
                SearchPageViewModel searchPageViewModel2 = this.a;
                if (searchPageViewModel2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                Map<String, String> mapP1 = searchPageViewModel2.p1();
                SearchPageViewModel searchPageViewModel3 = this.a;
                if (searchPageViewModel3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                Map mapB = searchPageViewModel3.j1().b();
                SearchPageViewModel searchPageViewModel4 = this.a;
                if (searchPageViewModel4 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                int iZ0 = searchPageViewModel4.Z0();
                SearchPageViewModel searchPageViewModel5 = this.a;
                if (searchPageViewModel5 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                boolean zS1 = searchPageViewModel5.s1();
                SearchPageViewModel searchPageViewModel6 = this.a;
                if (searchPageViewModel6 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                kvMap.putAll(searchPageViewModel2.W0(this, aVarH1, mapP1, mapB, iZ0, zS1, !searchPageViewModel6.q1()));
            }
        } catch (Exception unused2) {
        }
        kotlin.jvm.internal.i.e(kvMap, "params");
        return kvMap;
    }

    @NotNull
    public final String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1537363260") ? (String) iSurgeon.surgeon$dispatch("1537363260", new Object[]{this}) : "ProductList";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1619147160")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1619147160", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1265586806")) {
            return (View) iSurgeon.surgeon$dispatch("1265586806", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        return layoutInflater.inflate(2131559394, viewGroup, false);
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "946432937")) {
            iSurgeon.surgeon$dispatch("946432937", new Object[]{this});
            return;
        }
        this.c.h(this);
        kotlinx.coroutines.internal.f fVar = this.e;
        if (fVar != null) {
            f0.b(fVar);
        }
        this.e = null;
        this.b.a();
        this.d = null;
        super.onDestroyView();
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757432914")) {
            iSurgeon.surgeon$dispatch("757432914", new Object[]{this});
            return;
        }
        super.onPause();
        gd0.e.a.a().i(getPage());
        this.b.e();
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-641596939")) {
            iSurgeon.surgeon$dispatch("-641596939", new Object[]{this});
            return;
        }
        super.onResume();
        gd0.e.a.a().j(getPage());
        this.b.f();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-325009500")) {
            iSurgeon2.surgeon$dispatch("-325009500", new Object[]{this});
            return;
        }
        try {
            if (this.f != null) {
                UTAnalytics.getInstance().getDefaultTracker().updatePageUtparam(getActivity(), this.f);
                return;
            }
            Map pageProperties = UTAnalytics.getInstance().getDefaultTracker().getPageProperties(getActivity());
            if (pageProperties != null) {
                String str = (String) pageProperties.get("utparam-url");
                this.f = str;
                if (str != null) {
                    UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(this.f);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void onSaveInstanceState(@NotNull Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324081035")) {
            iSurgeon.surgeon$dispatch("324081035", new Object[]{this, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(bundle, "outState");
        super.onSaveInstanceState(bundle);
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
        bundle.putString("keywords", ((com.aliexpress.android.aesearch.srp.module.searchbar.f) new z0(this, new com.aliexpress.android.aesearch.srp.module.searchbar.f.a(contextRequireContext)).a(com.aliexpress.android.aesearch.srp.module.searchbar.f.class)).P0());
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [com.aliexpress.android.aesearch.srp.page.SearchResultFragment$onViewCreated$5] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.aliexpress.android.aesearch.srp.page.SearchResultFragment$createAHEEngine$1] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.aliexpress.android.aesearch.srp.page.SearchResultFragment$onViewCreated$1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.aliexpress.android.aesearch.srp.page.SearchResultFragment$onViewCreated$2] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.aesearch.srp.page.SearchResultFragment$onViewCreated$3] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.aliexpress.android.aesearch.srp.page.SearchResultFragment$onViewCreated$4] */
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intent intent;
        Intent intent2;
        int dimensionPixelSize = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256807271")) {
            iSurgeon.surgeon$dispatch("256807271", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        WVPluginManager.registerPlugin("AESearchFilter", AESearchFilterPlugin.class);
        ISurgeon iSurgeon2 = $surgeonFlag;
        x0 x0VarA = InstrumentAPI.support(iSurgeon2, "1406190866") ? (x0) iSurgeon2.surgeon$dispatch("1406190866", new Object[]{this}) : kx.d.a(OrderSearchActivity.CLICK_CONTROL_SPM, new AHEJSContextConfig.Builder().registerJSModule(FilterSearchRapidProperty.class).build(), new l<AHEEngineConfig.c, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$createAHEEngine$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AHEEngineConfig.c) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull AHEEngineConfig.c cVar) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1773279997")) {
                    iSurgeon3.surgeon$dispatch("1773279997", new Object[]{this, cVar});
                    return;
                }
                kotlin.jvm.internal.i.f(cVar, "imageTraceData");
                String str = cVar.e;
                if (str == null) {
                    str = InitSecurityBridge.BLANK_STRING;
                }
                long j = cVar.a;
                long j2 = cVar.b;
                int i = cVar.c;
                int i2 = cVar.d;
                String name = Thread.currentThread().getName();
                kotlin.jvm.internal.i.e(name, "currentThread().name");
                this.this$0.c.c(new f10.b(str, j, j2, i, i2, name), "event_ahe_image_load_complete");
            }
        }, 4);
        this.d = x0VarA;
        this.a = (SearchPageViewModel) new z0(this, new SearchPageViewModel.a(new kx.b(x0VarA), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment.onViewCreated.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m567invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-897030212")) {
                    iSurgeon3.surgeon$dispatch("-897030212", new Object[]{this});
                } else {
                    SearchResultFragment.this.c.c(null, "event_search_parse_start");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m567invoke();
                return kotlin.l.a;
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment.onViewCreated.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m568invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-767947493")) {
                    iSurgeon3.surgeon$dispatch("-767947493", new Object[]{this});
                } else {
                    SearchResultFragment.this.c.c(null, "event_search_parse_end");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m568invoke();
                return kotlin.l.a;
            }
        }, new p<Object, String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment.onViewCreated.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public final void invoke(@Nullable Object obj, @NotNull String str) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1819072544")) {
                    iSurgeon3.surgeon$dispatch("1819072544", new Object[]{this, obj, str});
                } else {
                    kotlin.jvm.internal.i.f(str, "traceId");
                    SearchResultFragment.this.c.c(new f10.d(obj, str), "event_search_request_received");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(obj, (String) obj2);
                return kotlin.l.a;
            }
        }, new p<Object, String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment.onViewCreated.4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public final void invoke(@Nullable Object obj, @NotNull String str) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1506313729")) {
                    iSurgeon3.surgeon$dispatch("-1506313729", new Object[]{this, obj, str});
                } else {
                    kotlin.jvm.internal.i.f(str, "traceId");
                    SearchResultFragment.this.c.c(new f10.e(obj, str), "event_search_stream_chunk");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(obj, (String) obj2);
                return kotlin.l.a;
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment.onViewCreated.5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m569invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-380699336")) {
                    iSurgeon3.surgeon$dispatch("-380699336", new Object[]{this});
                } else {
                    SearchResultFragment.this.c.c(null, "event_search_stream_finish");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m569invoke();
                return kotlin.l.a;
            }
        })).a(SearchPageViewModel.class);
        Bundle arguments = getArguments();
        if (arguments == null) {
            FragmentActivity activity = getActivity();
            arguments = (activity == null || (intent2 = activity.getIntent()) == null) ? null : intent2.getExtras();
        }
        SearchPageViewModel searchPageViewModel = this.a;
        if (searchPageViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        FragmentActivity activity2 = getActivity();
        searchPageViewModel.r1((activity2 == null || (intent = activity2.getIntent()) == null) ? null : intent.getDataString(), arguments, bundle);
        ISurgeon iSurgeon3 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon3, "-1975111899");
        d dVar = this.b;
        if (zSupport) {
            iSurgeon3.surgeon$dispatch("-1975111899", new Object[]{this});
        } else {
            dVar.g("__appBar__", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m570invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-385949705") ? (j00.c) iSurgeon4.surgeon$dispatch("-385949705", new Object[]{this}) : new com.aliexpress.android.aesearch.srp.module.appbar.b();
                }
            });
            dVar.g("__skeleton__", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m581invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-372416904") ? (j00.c) iSurgeon4.surgeon$dispatch("-372416904", new Object[]{this}) : new r10.a();
                }
            });
            dVar.g("itemList", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m583invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-358884103") ? (j00.c) iSurgeon4.surgeon$dispatch("-358884103", new Object[]{this}) : new ItemListModule();
                }
            });
            dVar.g("__performance__", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m584invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-345351302") ? (j00.c) iSurgeon4.surgeon$dispatch("-345351302", new Object[]{this}) : new PerformanceOptimizationModule();
                }
            });
            dVar.g("bigSaleBanner", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m585invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-331818501") ? (j00.c) iSurgeon4.surgeon$dispatch("-331818501", new Object[]{this}) : new SearchBarModule();
                }
            });
            dVar.g("normalStoreChoice", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m586invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-318285700") ? (j00.c) iSurgeon4.surgeon$dispatch("-318285700", new Object[]{this}) : new BrandZoneBackgroundModule();
                }
            });
            dVar.g("pageError", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m587invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-304752899") ? (j00.c) iSurgeon4.surgeon$dispatch("-304752899", new Object[]{this}) : new com.aliexpress.android.aesearch.srp.module.waterfall.error.a();
                }
            });
            dVar.g("direct", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$8
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m588invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-291220098") ? (j00.c) iSurgeon4.surgeon$dispatch("-291220098", new Object[]{this}) : new DirectJumpModule();
                }
            });
            dVar.g("searchRefineFilters", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$9
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m589invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-277687297") ? (j00.c) iSurgeon4.surgeon$dispatch("-277687297", new Object[]{this}) : new BuildInFilterModule();
                }
            });
            dVar.g("deepInsight", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$10
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m571invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "1733407175") ? (j00.c) iSurgeon4.surgeon$dispatch("1733407175", new Object[]{this}) : new AiGuidePanelModule();
                }
            });
            dVar.g("userFeedBack", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$11
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m572invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "1746939976") ? (j00.c) iSurgeon4.surgeon$dispatch("1746939976", new Object[]{this}) : new FeedbackModule();
                }
            });
            dVar.g("shoppingCartFloating", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$12
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m573invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "1760472777") ? (j00.c) iSurgeon4.surgeon$dispatch("1760472777", new Object[]{this}) : new ShoppingCartFloatingModule();
                }
            });
            dVar.g("searchPopup", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$13
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m574invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "1774005578") ? (j00.c) iSurgeon4.surgeon$dispatch("1774005578", new Object[]{this}) : new p00.d();
                }
            });
            dVar.g("__page_loading__", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$14
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m575invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1787538379")) {
                        return (j00.c) iSurgeon4.surgeon$dispatch("1787538379", new Object[]{this});
                    }
                    FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
                    kotlin.jvm.internal.i.e(childFragmentManager, "childFragmentManager");
                    return new a10.f(childFragmentManager);
                }
            });
            dVar.g("popx", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$15
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m576invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "1801071180") ? (j00.c) iSurgeon4.surgeon$dispatch("1801071180", new Object[]{this}) : new POPxModule();
                }
            });
            dVar.g("__popRefresh__", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$16
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m577invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "1814603981") ? (j00.c) iSurgeon4.surgeon$dispatch("1814603981", new Object[]{this}) : new com.aliexpress.android.aesearch.srp.module.poprefresh.a();
                }
            });
            dVar.g("__loginRefresh__", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$17
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m578invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "1828136782") ? (j00.c) iSurgeon4.surgeon$dispatch("1828136782", new Object[]{this}) : new b10.a();
                }
            });
            dVar.g("experienceTrack", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$18
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m579invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "1841669583") ? (j00.c) iSurgeon4.surgeon$dispatch("1841669583", new Object[]{this}) : new com.aliexpress.android.aesearch.srp.module.experiencetrack.a();
                }
            });
            dVar.g("whiteScreenMonitor", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$19
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m580invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "1855202384") ? (j00.c) iSurgeon4.surgeon$dispatch("1855202384", new Object[]{this}) : new WhiteScreenMonitorModule();
                }
            });
            dVar.g("__perf_track__", new kv1.a<j00.c>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$registerModules$20
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final j00.c m582invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon4, "-2142043290") ? (j00.c) iSurgeon4.surgeon$dispatch("-2142043290", new Object[]{this}) : new com.aliexpress.android.aesearch.srp.module.perftrack.a();
                }
            });
        }
        x0 x0Var = this.d;
        SearchEventBus searchEventBus = this.c;
        dVar.d(view, this, x0Var, searchEventBus);
        searchEventBus.c(Long.valueOf(System.currentTimeMillis()), "event_search_page_create");
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "2085776995")) {
            iSurgeon4.surgeon$dispatch("2085776995", new Object[]{this});
        } else {
            SearchPageViewModel searchPageViewModel2 = this.a;
            if (searchPageViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            searchPageViewModel2.t1().f(getViewLifecycleOwner(), new com.aliexpress.android.aesearch.category.module.content.b(this, 1));
            SearchPageViewModel searchPageViewModel3 = this.a;
            if (searchPageViewModel3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            searchPageViewModel3.u1().f(getViewLifecycleOwner(), new i(this, 0));
            SearchPageViewModel searchPageViewModel4 = this.a;
            if (searchPageViewModel4 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            searchPageViewModel4.b1().f(getViewLifecycleOwner(), new com.aliexpress.android.aesearch.category.module.content.g(this, 1));
            SearchPageViewModel searchPageViewModel5 = this.a;
            if (searchPageViewModel5 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            searchPageViewModel5.o1().f(getViewLifecycleOwner(), new com.aliexpress.android.aesearch.category.module.content.h(this, 1));
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-518099162")) {
            iSurgeon5.surgeon$dispatch("-518099162", new Object[]{this});
        } else {
            a2 a2VarA = am1.d.a();
            ax1.b bVar = q0.a;
            kotlinx.coroutines.internal.f fVarA = f0.a(kotlin.coroutines.h.a.a.b(u.a.m0(), a2VarA));
            this.e = fVarA;
            searchEventBus.d("event_load_more", this, fVarA, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$subscribeEvents$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m590invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m590invoke() {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-1119663107")) {
                        iSurgeon6.surgeon$dispatch("-1119663107", new Object[]{this});
                        return;
                    }
                    this.this$0.c.c(new v00.e("ChangeFromNextPage", InitSecurityBridge.BLANK_STRING, System.currentTimeMillis()), "event_search_request_start");
                    SearchPageViewModel searchPageViewModel6 = this.this$0.a;
                    if (searchPageViewModel6 != null) {
                        SearchPageViewModel.v1(searchPageViewModel6);
                    } else {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }
            });
            searchEventBus.d("event_page_retry", this, fVarA, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$subscribeEvents$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m591invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m591invoke() {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-990580388")) {
                        iSurgeon6.surgeon$dispatch("-990580388", new Object[]{this});
                        return;
                    }
                    SearchPageViewModel searchPageViewModel6 = this.this$0.a;
                    if (searchPageViewModel6 != null) {
                        searchPageViewModel6.B1(new z10.i());
                    } else {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                }
            });
            searchEventBus.e("event_page_refresh", this, fVarA, new l<z10.i, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.page.SearchResultFragment$subscribeEvents$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((z10.i) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable z10.i iVar) {
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "-1510498319")) {
                        iSurgeon6.surgeon$dispatch("-1510498319", new Object[]{this, iVar});
                        return;
                    }
                    String strA = iVar != null ? iVar.a(AHEWrapperView.MODULE_NAME) : null;
                    if (strA == null) {
                        strA = InitSecurityBridge.BLANK_STRING;
                    }
                    this.this$0.c.c(new v00.e("ChangeFromSort", strA, System.currentTimeMillis()), "event_search_request_start");
                    this.this$0.b.h();
                    if (iVar != null && iVar.c()) {
                        SearchPageViewModel searchPageViewModel6 = this.this$0.a;
                        if (searchPageViewModel6 != null) {
                            searchPageViewModel6.C1(iVar);
                            return;
                        } else {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    }
                    if (iVar == null) {
                        SearchPageViewModel searchPageViewModel7 = this.this$0.a;
                        if (searchPageViewModel7 != null) {
                            searchPageViewModel7.B1(new z10.i());
                            return;
                        } else {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                    }
                    Set<String> setB = iVar.b();
                    SearchResultFragment searchResultFragment = this.this$0;
                    for (String str : setB) {
                        SearchPageViewModel searchPageViewModel8 = searchResultFragment.a;
                        if (searchPageViewModel8 == null) {
                            kotlin.jvm.internal.i.o("viewModel");
                            throw null;
                        }
                        searchPageViewModel8.A1(str);
                    }
                    SearchPageViewModel searchPageViewModel9 = this.this$0.a;
                    if (searchPageViewModel9 == null) {
                        kotlin.jvm.internal.i.o("viewModel");
                        throw null;
                    }
                    searchPageViewModel9.B1(iVar);
                }
            });
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-1839849726")) {
            dimensionPixelSize = ((Integer) iSurgeon6.surgeon$dispatch("-1839849726", new Object[]{this})).intValue();
        } else {
            int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                dimensionPixelSize = getResources().getDimensionPixelSize(identifier);
            }
        }
        if (dimensionPixelSize > 0) {
            SearchBarView searchBarView = (SearchBarView) view.findViewById(2131366230);
            ViewGroup.LayoutParams layoutParams = searchBarView != null ? searchBarView.getLayoutParams() : null;
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.topMargin = dimensionPixelSize;
                searchBarView.setLayoutParams(layoutParams2);
            }
        }
        searchEventBus.c(new v00.e("PageInit", InitSecurityBridge.BLANK_STRING, System.currentTimeMillis()), "event_search_request_start");
        SearchPageViewModel searchPageViewModel6 = this.a;
        if (searchPageViewModel6 != null) {
            SearchPageViewModel.D1(searchPageViewModel6);
        } else {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
    }
}
