package com.aliexpress.android.aesearch.srp.module.appbar;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.z0;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCAppbarHelper;
import com.aliexpress.anc.core.container.solution.AncAppBarLayout;
import com.aliexpress.android.aesearch.common.event.SearchEventBus;
import com.aliexpress.android.aesearch.srp.module.appbar.aifilter.e;
import com.aliexpress.android.aesearch.srp.module.appbar.banner.BigSaleBannerAHEFloorDelegate;
import com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.CategoryFilterAppBarDelegate;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.RapidFilterDelegate;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.g;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.SmartNavAppBarDelegate;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends j00.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "__appBar__";
    public d d;
    public SearchPageViewModel e;

    @Nullable
    public AncAppBarLayout f;

    @Nullable
    public x0 g;

    @Nullable
    public BigSaleBannerAHEFloorDelegate h;

    @Nullable
    public com.aliexpress.android.aesearch.srp.module.appbar.aifilter.c i;

    public static final void p(b bVar) {
        ANCAppbarHelper adapterHelper;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "226939158")) {
            iSurgeon.surgeon$dispatch("226939158", new Object[]{bVar});
            return;
        }
        AncAppBarLayout ancAppBarLayout = bVar.f;
        if (ancAppBarLayout == null || (adapterHelper = ancAppBarLayout.getAdapterHelper()) == null) {
            return;
        }
        d dVar = bVar.d;
        if (dVar == null) {
            i.o("viewModel");
            throw null;
        }
        wx.a aVarT0 = dVar.T0();
        if (aVarT0 != null) {
            adapterHelper.f(aVarT0);
        }
    }

    public static final void q(b bVar) {
        Map<String, String> mapW0;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971387661")) {
            iSurgeon.surgeon$dispatch("-971387661", new Object[]{bVar});
            return;
        }
        d dVar = bVar.d;
        if (dVar == null) {
            i.o("viewModel");
            throw null;
        }
        wx.a aVarT0 = dVar.T0();
        com.aliexpress.android.aesearch.srp.module.appbar.banner.a aVar = aVarT0 instanceof com.aliexpress.android.aesearch.srp.module.appbar.banner.a ? (com.aliexpress.android.aesearch.srp.module.appbar.banner.a) aVarT0 : null;
        if (aVar == null || !aVar.X0() || (mapW0 = aVar.W0()) == null) {
            return;
        }
        IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
        if (serviceInstance == null) {
            aVar.V0();
            return;
        }
        AncAppBarLayout ancAppBarLayout = bVar.f;
        Context context = ancAppBarLayout != null ? ancAppBarLayout.getContext() : null;
        if (context == null) {
            return;
        }
        serviceInstance.setAddonProgress(context, mapW0, new a(aVar, bVar));
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1051714591") ? (String) iSurgeon.surgeon$dispatch("-1051714591", new Object[]{this}) : this.c;
    }

    /* JADX WARN: Type inference failed for: r5v7, types: [com.aliexpress.android.aesearch.srp.module.appbar.AppBarModule$registerDelegates$1] */
    @Override // j00.c
    public final void f(@NotNull final j00.d dVar) {
        ANCAppbarHelper adapterHelper;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1031312875")) {
            iSurgeon.surgeon$dispatch("1031312875", new Object[]{this, dVar});
            return;
        }
        this.d = (d) new z0(dVar.c()).a(d.class);
        this.e = (SearchPageViewModel) new z0(dVar.c()).a(SearchPageViewModel.class);
        this.f = (AncAppBarLayout) new iy.a(dVar.d()).b(2131362217);
        this.g = dVar.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-41273241")) {
            iSurgeon2.surgeon$dispatch("-41273241", new Object[]{this, dVar});
        } else {
            AncAppBarLayout ancAppBarLayout = this.f;
            if (ancAppBarLayout != null && (adapterHelper = ancAppBarLayout.getAdapterHelper()) != null) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                l<String, kotlin.l> lVar = InstrumentAPI.support(iSurgeon3, "867149771") ? (l) iSurgeon3.surgeon$dispatch("867149771", new Object[]{this, dVar}) : new l<String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.AppBarModule$createRefreshWhenNextPageAppearCallback$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@Nullable String str) {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-224312497")) {
                            iSurgeon4.surgeon$dispatch("-224312497", new Object[]{this, str});
                            return;
                        }
                        d dVar2 = this.this$0.d;
                        if (dVar2 == null) {
                            i.o("viewModel");
                            throw null;
                        }
                        dVar2.b1(true);
                        if (str == null || w.E(str)) {
                            return;
                        }
                        Context context = dVar.d().getContext();
                        Activity activity = context instanceof Activity ? (Activity) context : null;
                        if (activity != null) {
                            Nav.d(activity).z(str);
                        }
                    }
                };
                ISurgeon iSurgeon4 = $surgeonFlag;
                l<JSONObject, kotlin.l> lVar2 = InstrumentAPI.support(iSurgeon4, "1680366457") ? (l) iSurgeon4.surgeon$dispatch("1680366457", new Object[]{this}) : new l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.AppBarModule$createFilterRefreshCallback$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((JSONObject) obj);
                        return kotlin.l.a;
                    }

                    public final void invoke(@Nullable JSONObject jSONObject) {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "50142434")) {
                            iSurgeon5.surgeon$dispatch("50142434", new Object[]{this, jSONObject});
                            return;
                        }
                        z10.i iVar = new z10.i();
                        if (jSONObject != null) {
                            for (Map.Entry entry : jSONObject.entrySet()) {
                                String str = (String) entry.getKey();
                                Object value = entry.getValue();
                                if (value != null) {
                                    i.e(str, "key");
                                    iVar.h(str, value.toString());
                                }
                            }
                        }
                        iVar.d("pinPids");
                        this.this$0.k(iVar, "event_page_refresh");
                    }
                };
                sz.a aVar = new sz.a(this.g, lVar, lVar2);
                x0 x0Var = this.g;
                SearchEventBus searchEventBusB = dVar.b();
                Context applicationContext = dVar.c().requireContext().getApplicationContext();
                i.e(applicationContext, "context.fragment.require…text().applicationContext");
                this.h = new BigSaleBannerAHEFloorDelegate(x0Var, searchEventBusB, applicationContext, lVar, lVar2);
                adapterHelper.g(g.class, new RapidFilterDelegate(dVar.b(), new e00.c(new oz.a(0))));
                BigSaleBannerAHEFloorDelegate bigSaleBannerAHEFloorDelegate = this.h;
                i.c(bigSaleBannerAHEFloorDelegate);
                adapterHelper.g(com.aliexpress.android.aesearch.srp.module.appbar.banner.a.class, bigSaleBannerAHEFloorDelegate);
                adapterHelper.g(sz.b.class, aVar);
                com.aliexpress.android.aesearch.srp.module.appbar.aifilter.c cVar = new com.aliexpress.android.aesearch.srp.module.appbar.aifilter.c(dVar.b(), new kv1.a<Pair<? extends String, ? extends String>>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.AppBarModule$registerDelegates$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    public final Pair<String, String> invoke() {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "-563215304")) {
                            return (Pair) iSurgeon5.surgeon$dispatch("-563215304", new Object[]{this});
                        }
                        SearchPageViewModel searchPageViewModel = this.this$0.e;
                        if (searchPageViewModel == null) {
                            i.o("pageViewModel");
                            throw null;
                        }
                        String strN1 = searchPageViewModel.n1();
                        SearchPageViewModel searchPageViewModel2 = this.this$0.e;
                        if (searchPageViewModel2 != null) {
                            return new Pair<>(strN1, searchPageViewModel2.a1());
                        }
                        i.o("pageViewModel");
                        throw null;
                    }
                });
                this.i = cVar;
                adapterHelper.g(e.class, cVar);
                adapterHelper.g(com.aliexpress.android.aesearch.srp.module.appbar.sortbar.b.class, new com.aliexpress.android.aesearch.srp.module.appbar.sortbar.a(dVar.b()));
                adapterHelper.g(com.aliexpress.android.aesearch.srp.module.appbar.suggestbar.b.class, new com.aliexpress.android.aesearch.srp.module.appbar.suggestbar.a(dVar.b()));
                SearchEventBus searchEventBusB2 = dVar.b();
                SearchPageViewModel searchPageViewModel = this.e;
                if (searchPageViewModel == null) {
                    i.o("pageViewModel");
                    throw null;
                }
                adapterHelper.g(com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.d.class, new CategoryFilterAppBarDelegate(searchEventBusB2, searchPageViewModel));
                adapterHelper.g(com.aliexpress.android.aesearch.srp.module.appbar.smartnav.c.class, new SmartNavAppBarDelegate(dVar.b()));
            }
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1119347795")) {
            iSurgeon5.surgeon$dispatch("1119347795", new Object[]{this});
        } else {
            d dVar2 = this.d;
            if (dVar2 == null) {
                i.o("viewModel");
                throw null;
            }
            FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r3 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(dVar2.N0(), new AppBarModule$observeViewModel$1(this, null));
            e0 e0VarD = d();
            i.c(e0VarD);
            kotlinx.coroutines.flow.e.d(r3, e0VarD);
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1875313964")) {
            iSurgeon6.surgeon$dispatch("1875313964", new Object[]{this});
            return;
        }
        o("event_ai_panel_state_changed", new l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.AppBarModule$subscribeEvents$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable Boolean bool) {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-333024970")) {
                    iSurgeon7.surgeon$dispatch("-333024970", new Object[]{this, bool});
                } else {
                    this.this$0.s(bool != null ? bool.booleanValue() : true);
                }
            }
        });
        n("event_banner_data_changed", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.AppBarModule$subscribeEvents$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m488invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m488invoke() {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-179453418")) {
                    iSurgeon7.surgeon$dispatch("-179453418", new Object[]{this});
                } else {
                    b.p(this.this$0);
                }
            }
        });
        n("event_first_render_complete", new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.module.appbar.AppBarModule$subscribeEvents$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m489invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m489invoke() {
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-50370699")) {
                    iSurgeon7.surgeon$dispatch("-50370699", new Object[]{this});
                } else {
                    b.q(this.this$0);
                }
            }
        });
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1560859540")) {
            iSurgeon.surgeon$dispatch("1560859540", new Object[]{this});
            return;
        }
        com.aliexpress.android.aesearch.srp.module.appbar.aifilter.c cVar = this.i;
        if (cVar != null) {
            cVar.t();
        }
        this.i = null;
        BigSaleBannerAHEFloorDelegate bigSaleBannerAHEFloorDelegate = this.h;
        if (bigSaleBannerAHEFloorDelegate != null) {
            bigSaleBannerAHEFloorDelegate.v();
        }
        this.h = null;
        this.f = null;
    }

    @Override // j00.c
    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1647806127")) {
            iSurgeon.surgeon$dispatch("1647806127", new Object[]{this});
            return;
        }
        d dVar = this.d;
        if (dVar == null) {
            i.o("viewModel");
            throw null;
        }
        if (dVar.W0()) {
            d dVar2 = this.d;
            if (dVar2 == null) {
                i.o("viewModel");
                throw null;
            }
            dVar2.b1(false);
            k(null, "event_page_refresh");
        }
    }

    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-484599505")) {
            iSurgeon.surgeon$dispatch("-484599505", new Object[]{this});
            return;
        }
        AncAppBarLayout ancAppBarLayout = this.f;
        if (ancAppBarLayout != null) {
            ancAppBarLayout.setExpand();
        }
    }

    public final void s(boolean z) {
        ANCAppbarHelper adapterHelper;
        AncAppBarLayout ancAppBarLayout;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324776198")) {
            iSurgeon.surgeon$dispatch("324776198", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        d dVar = this.d;
        if (dVar == null) {
            i.o("viewModel");
            throw null;
        }
        dVar.Z0(z);
        AncAppBarLayout ancAppBarLayout2 = this.f;
        if (ancAppBarLayout2 == null || (adapterHelper = ancAppBarLayout2.getAdapterHelper()) == null) {
            return;
        }
        d dVar2 = this.d;
        if (dVar2 == null) {
            i.o("viewModel");
            throw null;
        }
        List<wx.a> listY0 = dVar2.Y0();
        d dVar3 = this.d;
        if (dVar3 == null) {
            i.o("viewModel");
            throw null;
        }
        ArrayList arrayListV = y.V(listY0, dVar3.X0());
        d dVar4 = this.d;
        if (dVar4 == null) {
            i.o("viewModel");
            throw null;
        }
        Iterator it = y.V(arrayListV, r.h(dVar4.V0())).iterator();
        while (it.hasNext()) {
            adapterHelper.f((wx.a) it.next());
        }
        if (!z || (ancAppBarLayout = this.f) == null) {
            return;
        }
        ancAppBarLayout.setExpand();
    }

    public final void t(@NotNull LinkedHashMap<String, wx.a> linkedHashMap) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2094880315")) {
            iSurgeon.surgeon$dispatch("-2094880315", new Object[]{this, linkedHashMap});
            return;
        }
        i.f(linkedHashMap, "floorModels");
        d dVar = this.d;
        if (dVar == null) {
            i.o("viewModel");
            throw null;
        }
        dVar.a1(linkedHashMap);
        d dVar2 = this.d;
        if (dVar2 == null) {
            i.o("viewModel");
            throw null;
        }
        String strU0 = dVar2.U0();
        if (strU0 != null) {
            k(strU0, "event_category_attr_id_updated");
        }
        d dVar3 = this.d;
        if (dVar3 == null) {
            i.o("viewModel");
            throw null;
        }
        Iterator<wx.a> it = dVar3.X0().iterator();
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            JSONObject jSONObjectY0 = it.next().y0();
            if (i.a(jSONObjectY0 != null ? jSONObjectY0.getString("tItemType") : null, "ahe_search_store_struct")) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            k(Integer.valueOf(i), "event_brandzone_slide_index");
        }
    }
}
