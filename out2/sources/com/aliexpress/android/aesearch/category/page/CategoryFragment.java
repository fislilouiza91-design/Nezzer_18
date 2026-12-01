package com.aliexpress.android.aesearch.category.page;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import androidx.lifecycle.z0;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.aesearch.category.module.categorynav.CategoryNavModule;
import com.aliexpress.android.aesearch.category.module.content.CategoryContentModule;
import com.aliexpress.android.aesearch.category.module.promisebar.CategoryPromiseBarModule;
import com.aliexpress.android.aesearch.category.module.searchbar.CategorySearchBarModule;
import com.aliexpress.android.aesearch.category.usecase.CategoryPreRequestManager;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.service.searchbar.SearchBarOptions;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/category/page/CategoryFragment;", "Lcom/aliexpress/framework/base/AEBasicFragment;", "<init>", "()V", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class CategoryFragment extends AEBasicFragment {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public CategoryPageViewModel a;

    @Nullable
    public xw.b e;

    @NotNull
    public final d b = new d();

    @NotNull
    public final SearchEventBus c = new SearchEventBus();

    @NotNull
    public String d = InitSecurityBridge.BLANK_STRING;

    @NotNull
    public final kotlin.e f = kotlin.f.b(new kv1.a<x0>() { // from class: com.aliexpress.android.aesearch.category.page.CategoryFragment$aheEngineRouter$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x0 m346invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "89355221")) {
                return (x0) iSurgeon.surgeon$dispatch("89355221", new Object[]{this});
            }
            x0 x0VarA = kx.d.a("category", null, null, 14);
            x0VarA.n(-821941596715202724L, new CategoryAheDispatchEventHandler());
            return x0VarA;
        }
    });

    public static void E2(CategoryFragment categoryFragment, hx.n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1242671196")) {
            iSurgeon.surgeon$dispatch("-1242671196", new Object[]{categoryFragment, nVar});
        } else {
            kotlin.jvm.internal.i.e(nVar, "it");
            categoryFragment.I2(ManifestProperty.FetchType.NETWORK, nVar);
        }
    }

    public static void F2(CategoryFragment categoryFragment, hx.n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1113756803")) {
            iSurgeon.surgeon$dispatch("1113756803", new Object[]{categoryFragment, nVar});
        } else {
            kotlin.jvm.internal.i.e(nVar, "it");
            categoryFragment.I2("refresh", nVar);
        }
    }

    public static void G2(CategoryFragment categoryFragment, hx.n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "695868101")) {
            iSurgeon.surgeon$dispatch("695868101", new Object[]{categoryFragment, nVar});
        } else {
            kotlin.jvm.internal.i.e(nVar, "it");
            categoryFragment.I2(ManifestProperty.FetchType.CACHE, nVar);
        }
    }

    @NotNull
    public a H2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-906027385") ? (a) iSurgeon.surgeon$dispatch("-906027385", new Object[]{this}) : new m(0);
    }

    public final void I2(String str, hx.n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-983931199")) {
            iSurgeon.surgeon$dispatch("-983931199", new Object[]{this, str, nVar});
            return;
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            sb.append(ky.b.a("CategoryFragment"));
            sb.append(": ");
            sb.append("[page/dispatch] channel=" + str + " publish TABS_READY, items=" + nVar.b().e().size() + " isEmpty=" + nVar.b().l() + " selectedTab=" + nVar.d());
            System.out.println((Object) sb.toString());
        }
        this.c.c(new xw.h(nVar), "category_tabs_ready");
    }

    @NotNull
    public Map<String, String> J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1581397258") ? (Map) iSurgeon.surgeon$dispatch("-1581397258", new Object[]{this}) : i0.e();
    }

    @NotNull
    public String K2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1727788157")) {
            return (String) iSurgeon.surgeon$dispatch("-1727788157", new Object[]{this});
        }
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("selectedTab") : null;
        return string == null ? InitSecurityBridge.BLANK_STRING : string;
    }

    @Nullable
    public String L2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "932560345")) {
            return (String) iSurgeon.surgeon$dispatch("932560345", new Object[]{this});
        }
        return null;
    }

    public boolean M2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1532339676")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1532339676", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void N2(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1604843734")) {
            iSurgeon.surgeon$dispatch("1604843734", new Object[]{this, map});
            return;
        }
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("CategoryFragment", ": ", "[page/refresh] force refresh selectedTab=", sb);
            sbA.append(this.d);
            sbA.append(" extra=");
            sbA.append(map);
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        CategoryPageViewModel categoryPageViewModel = this.a;
        if (categoryPageViewModel == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        categoryPageViewModel.W0("Page_Category" + this.d, this.d, L2(), i0.m(J2(), map), true);
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1189305874") ? (String) iSurgeon.surgeon$dispatch("-1189305874", new Object[]{this}) : "Page_Category_MainPage";
    }

    @NotNull
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "938298154") ? (String) iSurgeon.surgeon$dispatch("938298154", new Object[]{this}) : "categorymp";
    }

    public final boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1208789210")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1208789210", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538179496")) {
            return (View) iSurgeon.surgeon$dispatch("538179496", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559365, viewGroup, false);
        kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…tegory, container, false)");
        return viewInflate;
    }

    public final void onDestroyView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "265622071")) {
            iSurgeon.surgeon$dispatch("265622071", new Object[]{this});
            return;
        }
        this.c.h(this);
        this.b.a();
        super.onDestroyView();
    }

    public final void onHiddenChanged(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1782321624")) {
            iSurgeon.surgeon$dispatch("-1782321624", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super/*tf0.b*/.onHiddenChanged(z);
        d dVar = this.b;
        if (z) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2032652802")) {
                iSurgeon2.surgeon$dispatch("2032652802", new Object[]{this});
                return;
            }
            CategorySearchBarModule categorySearchBarModule = (CategorySearchBarModule) dVar.b();
            if (categorySearchBarModule != null) {
                categorySearchBarModule.h();
                return;
            }
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1560213351")) {
            iSurgeon3.surgeon$dispatch("1560213351", new Object[]{this});
            return;
        }
        CategorySearchBarModule categorySearchBarModule2 = (CategorySearchBarModule) dVar.b();
        if (categorySearchBarModule2 != null) {
            categorySearchBarModule2.j();
        }
    }

    public final void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1304210272")) {
            iSurgeon.surgeon$dispatch("1304210272", new Object[]{this});
        } else {
            super.onPause();
            this.b.d();
        }
    }

    public final void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-871368025")) {
            iSurgeon.surgeon$dispatch("-871368025", new Object[]{this});
            return;
        }
        super.onResume();
        this.b.e();
        xw.b bVar = this.e;
        if (bVar != null) {
            this.e = null;
            N2(bVar.b());
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "492232053")) {
            iSurgeon.surgeon$dispatch("492232053", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super/*tf0.b*/.onViewCreated(view, bundle);
        this.a = (CategoryPageViewModel) new z0(this).a(CategoryPageViewModel.class);
        if (!M2()) {
            CategoryPreRequestManager.h.a().d();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "895642163");
        d dVar = this.b;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("895642163", new Object[]{this});
        } else {
            dVar.f("category_searchbar", new kv1.a<ey.b>() { // from class: com.aliexpress.android.aesearch.category.page.CategoryFragment$registerModules$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final ey.b m347invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-385051281")) {
                        return (ey.b) iSurgeon3.surgeon$dispatch("-385051281", new Object[]{this});
                    }
                    final CategoryFragment categoryFragment = this.this$0;
                    return new CategorySearchBarModule(new kv1.a<SearchBarOptions>() { // from class: com.aliexpress.android.aesearch.category.page.CategoryFragment$registerModules$1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        @NotNull
                        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                        public final SearchBarOptions m348invoke() {
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            return InstrumentAPI.support(iSurgeon4, "-1852780353") ? (SearchBarOptions) iSurgeon4.surgeon$dispatch("-1852780353", new Object[]{this}) : com.aliexpress.android.aesearch.category.module.searchbar.a.a.b(categoryFragment.M2());
                        }
                    });
                }
            });
            dVar.f("categories", new kv1.a<ey.b>() { // from class: com.aliexpress.android.aesearch.category.page.CategoryFragment$registerModules$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final ey.b m349invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon3, "-956302514") ? (ey.b) iSurgeon3.surgeon$dispatch("-956302514", new Object[]{this}) : new CategoryNavModule();
                }
            });
            dVar.f("category_promise_bar", new kv1.a<ey.b>() { // from class: com.aliexpress.android.aesearch.category.page.CategoryFragment$registerModules$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final ey.b m350invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon3, "-1527553747") ? (ey.b) iSurgeon3.surgeon$dispatch("-1527553747", new Object[]{this}) : new CategoryPromiseBarModule();
                }
            });
            dVar.f("searchList", new kv1.a<ey.b>() { // from class: com.aliexpress.android.aesearch.category.page.CategoryFragment$registerModules$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final ey.b m351invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon3, "-2098804980") ? (ey.b) iSurgeon3.surgeon$dispatch("-2098804980", new Object[]{this}) : new CategoryContentModule(this.this$0.M2());
                }
            });
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        x0 x0Var = InstrumentAPI.support(iSurgeon3, "2120362477") ? (x0) iSurgeon3.surgeon$dispatch("2120362477", new Object[]{this}) : (x0) this.f.getValue();
        SearchEventBus searchEventBus = this.c;
        dVar.c(view, this, x0Var, searchEventBus);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1503850210")) {
            iSurgeon4.surgeon$dispatch("-1503850210", new Object[]{this});
        } else {
            CategoryPageViewModel categoryPageViewModel = this.a;
            if (categoryPageViewModel == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            categoryPageViewModel.T0().f(getViewLifecycleOwner(), new com.aliexpress.adc.ui.impl.page.e(this, 1));
            CategoryPageViewModel categoryPageViewModel2 = this.a;
            if (categoryPageViewModel2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            categoryPageViewModel2.V0().f(getViewLifecycleOwner(), new b(this, 0));
            CategoryPageViewModel categoryPageViewModel3 = this.a;
            if (categoryPageViewModel3 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            categoryPageViewModel3.U0().f(getViewLifecycleOwner(), new c(this, 0));
            x viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner, "viewLifecycleOwner");
            searchEventBus.e("category_tab_selected", this, y.a(viewLifecycleOwner), new kv1.l<xw.g, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.page.CategoryFragment$observeState$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((xw.g) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable xw.g gVar) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-1445744559")) {
                        iSurgeon5.surgeon$dispatch("-1445744559", new Object[]{this, gVar});
                    } else if (gVar != null) {
                        this.this$0.d = gVar.b();
                    }
                }
            });
            x viewLifecycleOwner2 = getViewLifecycleOwner();
            kotlin.jvm.internal.i.e(viewLifecycleOwner2, "viewLifecycleOwner");
            searchEventBus.e("category_page_force_refresh", this, y.a(viewLifecycleOwner2), new kv1.l<xw.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.page.CategoryFragment$observeState$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((xw.b) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable xw.b bVar) {
                    Object obj;
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "72532409")) {
                        iSurgeon5.surgeon$dispatch("72532409", new Object[]{this, bVar});
                        return;
                    }
                    if (bVar == null) {
                        return;
                    }
                    if (!bVar.a()) {
                        this.this$0.N2(bVar.b());
                        return;
                    }
                    this.this$0.e = bVar;
                    String strC = bVar.c();
                    if (strC != null) {
                        try {
                            obj = Result.constructor-impl(Boolean.valueOf(Nav.d(this.this$0.requireContext()).z(strC)));
                        } catch (Throwable th) {
                            obj = Result.constructor-impl(kotlin.g.a(th));
                        }
                        Result.box-impl(obj);
                    }
                }
            });
        }
        this.d = K2();
        if (ky.b.a.b()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sbA = com.aliexpress.android.aesearch.category.module.categorynav.d.a("CategoryFragment", ": ", "[page/request] startRequest selectedTab=", sb);
            sbA.append(this.d);
            sb.append(sbA.toString());
            System.out.println((Object) sb.toString());
        }
        CategoryPageViewModel categoryPageViewModel4 = this.a;
        if (categoryPageViewModel4 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        categoryPageViewModel4.S0(H2());
        CategoryPageViewModel categoryPageViewModel5 = this.a;
        if (categoryPageViewModel5 == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        categoryPageViewModel5.W0("Page_Category" + this.d, this.d, L2(), J2(), false);
    }
}
