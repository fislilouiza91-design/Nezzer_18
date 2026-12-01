package com.aliexpress.android.aesearch.srp.share;

import aa0.z0;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.bridge.api.NavigatorApi;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.recyclerview.loadmore.LoadMoreState;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.aesearch.srp.share.viewmodel.SearchListViewModel;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.text.w;
import kv1.l;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/share/SearchListCoordinator;", "Landroidx/lifecycle/i;", "Lnz/a;", "a", "b", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SearchListCoordinator implements androidx.lifecycle.i, nz.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final AEBasicFragment a;

    @NotNull
    public final nz.b b;

    @NotNull
    public final nz.c c;

    @NotNull
    public final com.aliexpress.android.aesearch.srp.share.b d;

    @NotNull
    public final f e;

    @NotNull
    public final a f;

    @NotNull
    public final Lifecycle g;

    @Nullable
    public final x0 h;

    @NotNull
    public final kx.b i;

    @NotNull
    public final b j;

    @NotNull
    public final cy.b k;

    @NotNull
    public final SearchListViewModel l;

    @Nullable
    public j m;
    public boolean n;

    @Nullable
    public SearchListViewModel.c o;

    @NotNull
    public List<? extends IAncItemModel> p;
    public boolean q;

    @NotNull
    public List<? extends IAncItemModel> r;
    public boolean s;

    @NotNull
    public Map<String, String> t;

    @NotNull
    public final com.alibaba.global.payment.ui.viewholder2.b u;

    @NotNull
    public final com.aliexpress.android.aesearch.category.module.content.j v;

    @NotNull
    public final com.alibaba.global.payment.ui.viewholder2.d w;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b20.b a;

        @NotNull
        public final b20.d b;

        @NotNull
        public final l<Runnable, kotlin.l> c;

        @NotNull
        public final l<Runnable, kotlin.l> d;

        public a(int i) {
            z10.l lVar = new z10.l(0);
            b20.b bVar = new b20.b(null);
            b20.d dVar = new b20.d(lVar);
            SearchListViewModel.a aVar = SearchListViewModel.w;
            l<Runnable, kotlin.l> lVarA = aVar.a();
            l<Runnable, kotlin.l> lVarB = aVar.b();
            kotlin.jvm.internal.i.f(lVarA, "backgroundSubmit");
            kotlin.jvm.internal.i.f(lVarB, "mainPost");
            this.a = bVar;
            this.b = dVar;
            this.c = lVarA;
            this.d = lVarB;
        }

        @NotNull
        public final l<Runnable, kotlin.l> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1629688337") ? (l) iSurgeon.surgeon$dispatch("-1629688337", new Object[]{this}) : this.c;
        }

        @NotNull
        public final l<Runnable, kotlin.l> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-737414590") ? (l) iSurgeon.surgeon$dispatch("-737414590", new Object[]{this}) : this.d;
        }

        @NotNull
        public final b20.b c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1629811558") ? (b20.b) iSurgeon.surgeon$dispatch("1629811558", new Object[]{this}) : this.a;
        }

        @NotNull
        public final b20.d d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1906806446") ? (b20.d) iSurgeon.surgeon$dispatch("-1906806446", new Object[]{this}) : this.b;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        public b(@NotNull String str, @NotNull String str2) {
            kotlin.jvm.internal.i.f(str, "spmB");
            kotlin.jvm.internal.i.f(str2, "pageName");
            this.a = str;
            this.b = str2;
        }

        @NotNull
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-653604116") ? (String) iSurgeon.surgeon$dispatch("-653604116", new Object[]{this}) : this.b;
        }

        @NotNull
        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "611565892") ? (String) iSurgeon.surgeon$dispatch("611565892", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1128810457")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1128810457", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1710152158") ? ((Integer) iSurgeon.surgeon$dispatch("1710152158", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "478290406")) {
                return (String) iSurgeon.surgeon$dispatch("478290406", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("TrackContext(spmB=");
            sb.append(this.a);
            sb.append(", pageName=");
            return z0.b(sb, this.b, ')');
        }
    }

    public SearchListCoordinator() {
        throw null;
    }

    public SearchListCoordinator(AEBasicFragment aEBasicFragment, nz.b bVar, nz.c cVar) {
        Object obj;
        b bVar2;
        AnonymousClass1 anonymousClass1 = new kv1.a<x0>() { // from class: com.aliexpress.android.aesearch.srp.share.SearchListCoordinator.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x0 m596invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1277554046") ? (x0) iSurgeon.surgeon$dispatch("-1277554046", new Object[]{this}) : kx.d.a(OrderSearchActivity.CLICK_CONTROL_SPM, null, null, 14);
            }
        };
        com.aliexpress.android.aesearch.srp.share.b bVar3 = com.aliexpress.android.aesearch.srp.share.b.a;
        com.aliexpress.android.aesearch.srp.share.a aVar = com.aliexpress.android.aesearch.srp.share.a.a;
        a aVar2 = new a(0);
        kotlin.jvm.internal.i.f(anonymousClass1, "aheEngineFactory");
        kotlin.jvm.internal.i.f(aVar, NavigatorApi.NAME);
        this.a = aEBasicFragment;
        this.b = bVar;
        this.c = cVar;
        this.d = bVar3;
        this.e = aVar;
        this.f = aVar2;
        Lifecycle lifecycle = aEBasicFragment.getLifecycle();
        kotlin.jvm.internal.i.e(lifecycle, "fragment.lifecycle");
        this.g = lifecycle;
        x0 x0Var = (x0) anonymousClass1.invoke();
        this.h = x0Var;
        this.i = new kx.b(x0Var);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1468641445")) {
            bVar2 = (b) iSurgeon.surgeon$dispatch("1468641445", new Object[]{this});
        } else {
            try {
                String strJ = bVar.j();
                int length = strJ.length();
                String str = InitSecurityBridge.BLANK_STRING;
                if (length == 0 && (strJ = aEBasicFragment.getSPM_B()) == null) {
                    strJ = InitSecurityBridge.BLANK_STRING;
                }
                String strF = bVar.f();
                if (strF.length() == 0) {
                    String page = aEBasicFragment.getPage();
                    if (page != null) {
                        str = page;
                    }
                    strF = str;
                }
                obj = Result.constructor-impl(new b(strJ, strF));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
            bVar2 = (b) (Result.exceptionOrNull-impl(obj) != null ? new b(bVar.j(), bVar.f()) : obj);
        }
        this.j = bVar2;
        this.k = new cy.b();
        SearchListViewModel searchListViewModel = new SearchListViewModel(this.b, this.f.c(), this.f.d(), this.i, this.f.a(), this.f.b());
        this.l = searchListViewModel;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.p = emptyList;
        this.r = emptyList;
        this.t = i0.e();
        com.alibaba.global.payment.ui.viewholder2.b bVar4 = new com.alibaba.global.payment.ui.viewholder2.b(this, 2);
        this.u = bVar4;
        com.aliexpress.android.aesearch.category.module.content.j jVar = new com.aliexpress.android.aesearch.category.module.content.j(this, 1);
        this.v = jVar;
        com.alibaba.global.payment.ui.viewholder2.d dVar = new com.alibaba.global.payment.ui.viewholder2.d(this, 1);
        this.w = dVar;
        searchListViewModel.W0().g(bVar4);
        searchListViewModel.getState().g(jVar);
        searchListViewModel.V0().g(dVar);
        this.g.a(this);
    }

    public static void a(SearchListCoordinator searchListCoordinator, nz.d dVar) {
        LoadMoreState loadMoreState;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-778427610")) {
            iSurgeon.surgeon$dispatch("-778427610", new Object[]{searchListCoordinator, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(searchListCoordinator, "this$0");
        SearchListViewModel.c cVar = searchListCoordinator.o;
        searchListCoordinator.o = null;
        if (cVar != null) {
            searchListCoordinator.p = cVar.a();
            searchListCoordinator.q = dVar.a();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-454984567")) {
                iSurgeon2.surgeon$dispatch("-454984567", new Object[]{searchListCoordinator});
            } else {
                searchListCoordinator.s = false;
                searchListCoordinator.r = EmptyList.INSTANCE;
            }
            j jVar = searchListCoordinator.m;
            if (jVar != null) {
                jVar.b(searchListCoordinator.p, searchListCoordinator.q);
            }
        }
        j jVar2 = searchListCoordinator.m;
        if (jVar2 != null) {
            kotlin.jvm.internal.i.e(dVar, "state");
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1604945777")) {
                loadMoreState = (LoadMoreState) iSurgeon3.surgeon$dispatch("1604945777", new Object[]{searchListCoordinator, dVar});
            } else if (!searchListCoordinator.b.a()) {
                loadMoreState = LoadMoreState.STATE_DISABLE;
            } else if (dVar.g()) {
                loadMoreState = LoadMoreState.STATE_LOADING;
            } else {
                loadMoreState = (!dVar.a() && dVar.c() > 0) ? LoadMoreState.STATE_NO_MORE : LoadMoreState.STATE_COMPLETE;
            }
            jVar2.a(loadMoreState);
        }
        if (cVar != null && !searchListCoordinator.n) {
            kotlin.jvm.internal.i.e(dVar, "state");
            searchListCoordinator.c.o(dVar, cVar.b());
        }
        if (cVar != null) {
            if (cVar.b()) {
                kotlin.jvm.internal.i.e(dVar, "state");
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-472296213")) {
                    iSurgeon4.surgeon$dispatch("-472296213", new Object[]{searchListCoordinator, Boolean.TRUE, dVar});
                    return;
                }
                return;
            }
            return;
        }
        if (dVar.g()) {
            return;
        }
        searchListCoordinator.g();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-472296213")) {
            iSurgeon5.surgeon$dispatch("-472296213", new Object[]{searchListCoordinator, Boolean.FALSE, dVar});
        }
    }

    public static void d(SearchListCoordinator searchListCoordinator, SearchListViewModel.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2096371463")) {
            iSurgeon.surgeon$dispatch("2096371463", new Object[]{searchListCoordinator, bVar});
            return;
        }
        kotlin.jvm.internal.i.f(searchListCoordinator, "this$0");
        if (bVar == null || searchListCoordinator.n) {
            return;
        }
        if (bVar.c()) {
            searchListCoordinator.g();
        } else {
            j jVar = searchListCoordinator.m;
            if (jVar != null) {
                jVar.a(LoadMoreState.STATE_FAILURE);
            }
        }
        searchListCoordinator.c.b(bVar.a(), bVar.b(), bVar.c());
    }

    public static void e(SearchListCoordinator searchListCoordinator, SearchListViewModel.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "491039463")) {
            iSurgeon.surgeon$dispatch("491039463", new Object[]{searchListCoordinator, cVar});
        } else {
            kotlin.jvm.internal.i.f(searchListCoordinator, "this$0");
            searchListCoordinator.o = cVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    public static final void f(SearchListCoordinator searchListCoordinator, JSONObject jSONObject, com.aliexpress.android.aesearch.common.floor.product.d dVar) {
        kotlin.l lVar;
        Object obj;
        String str;
        ke.g spmTracker;
        searchListCoordinator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "264463464")) {
            iSurgeon.surgeon$dispatch("264463464", new Object[]{searchListCoordinator, jSONObject, dVar});
            return;
        }
        if (searchListCoordinator.n) {
            return;
        }
        String string = jSONObject.getString("productId");
        if (string == null) {
            string = dVar.h1();
        }
        String strC = searchListCoordinator.k.c(jSONObject.getString("redirectedId"), string);
        if (strC.length() == 0) {
            return;
        }
        String strValueOf = String.valueOf(dVar.g1());
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1104920548");
        ke.f fVar = searchListCoordinator.a;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1104920548", new Object[]{searchListCoordinator, "itemlist", strValueOf});
        } else if (!w.E(strValueOf)) {
            ke.f fVar2 = fVar != null ? fVar : null;
            if (fVar2 != null) {
                try {
                    ke.f fVarA = ke.g.a(fVar2);
                    if (fVarA != null) {
                        ke.g.h(fVarA, "itemlist", strValueOf);
                        lVar = kotlin.l.a;
                    } else {
                        lVar = null;
                    }
                    Result.constructor-impl(lVar);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            } else {
                lVar = null;
                Result.constructor-impl(lVar);
            }
        }
        if (searchListCoordinator.c.k(dVar.g1(), strC)) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-895712069")) {
            iSurgeon3.surgeon$dispatch("-895712069", new Object[]{searchListCoordinator, jSONObject, dVar, strC});
            return;
        }
        FragmentActivity activity = fVar.getActivity();
        nz.d dVar2 = (nz.d) searchListCoordinator.l.getState().d();
        int iC = dVar2 != null ? dVar2.c() : 1;
        int iG = searchListCoordinator.b.g();
        int iG1 = dVar.g1();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "787754376")) {
            str = (String) iSurgeon4.surgeon$dispatch("787754376", new Object[]{searchListCoordinator, Integer.valueOf(iG1)});
        } else {
            try {
                ke.f fVarA2 = ke.g.a(fVar);
                obj = Result.constructor-impl((fVarA2 == null || (spmTracker = fVarA2.getSpmTracker()) == null) ? null : spmTracker.e("itemlist", String.valueOf(iG1), false));
            } catch (Throwable th2) {
                obj = Result.constructor-impl(kotlin.g.a(th2));
            }
            str = (String) (Result.isFailure-impl(obj) ? null : obj);
        }
        searchListCoordinator.e.a(activity, new c(jSONObject, dVar, strC, iC, iG, str));
    }

    @Override // nz.a
    public final boolean b(@NotNull Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1060799836")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1060799836", new Object[]{this, map, null})).booleanValue();
        }
        kotlin.jvm.internal.i.f(map, "extraParams");
        if (this.n) {
            return false;
        }
        this.t = map;
        j jVar = this.m;
        if (jVar != null) {
            jVar.a(LoadMoreState.STATE_LOADING);
        }
        SearchListViewModel searchListViewModel = this.l;
        boolean zA1 = searchListViewModel.a1(map);
        if (zA1) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1997987376")) {
                iSurgeon2.surgeon$dispatch("-1997987376", new Object[]{this});
                return zA1;
            }
            if (this.b.c()) {
                List<wx.a> listT0 = searchListViewModel.T0();
                if (!listT0.isEmpty()) {
                    this.r = listT0;
                    this.s = true;
                    this.p = EmptyList.INSTANCE;
                    this.q = false;
                    j jVar2 = this.m;
                    if (jVar2 != null) {
                        jVar2.b(listT0, false);
                    }
                }
            }
        }
        return zA1;
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [com.aliexpress.android.aesearch.srp.share.SearchListCoordinator$buildViewSpec$1] */
    /* JADX WARN: Type inference failed for: r12v2, types: [com.aliexpress.android.aesearch.srp.share.SearchListCoordinator$buildViewSpec$2] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.aliexpress.android.aesearch.srp.share.SearchListCoordinator$buildItemDelegate$delegate$1] */
    @Override // nz.a
    @NotNull
    public final View c(@NotNull Context context) {
        e eVar;
        k kVar;
        j jVarA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1768014664")) {
            return (View) iSurgeon.surgeon$dispatch("-1768014664", new Object[]{this, context});
        }
        boolean z = this.n;
        com.aliexpress.android.aesearch.srp.share.b bVar = this.d;
        if (z) {
            return bVar.b(context);
        }
        j jVar = this.m;
        if (jVar == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2143139587")) {
                jVarA = (j) iSurgeon2.surgeon$dispatch("2143139587", new Object[]{this, context});
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1763268869")) {
                    kVar = (k) iSurgeon3.surgeon$dispatch("-1763268869", new Object[]{this});
                } else {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    boolean zSupport = InstrumentAPI.support(iSurgeon4, "1126613115");
                    nz.b bVar2 = this.b;
                    if (zSupport) {
                        eVar = (e) iSurgeon4.surgeon$dispatch("1126613115", new Object[]{this});
                    } else {
                        b bVar3 = this.j;
                        e eVar2 = new e(this.h, bVar3.b(), bVar3.a(), bVar2.i(), new l<Integer, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.share.SearchListCoordinator$buildItemDelegate$delegate$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(1);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke(((Number) obj).intValue());
                                return kotlin.l.a;
                            }

                            public final void invoke(int i) {
                                ISurgeon iSurgeon5 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon5, "1989008641")) {
                                    iSurgeon5.surgeon$dispatch("1989008641", new Object[]{this, Integer.valueOf(i)});
                                    return;
                                }
                                SearchListCoordinator searchListCoordinator = this.this$0;
                                if (searchListCoordinator.n) {
                                    return;
                                }
                                searchListCoordinator.l.Y0(i);
                            }
                        });
                        eVar2.v(new com.aliexpress.android.aesearch.common.floor.product.a(null, null, null, null, new p<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.share.SearchListCoordinator$buildItemDelegate$1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                                return kotlin.l.a;
                            }

                            public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar) {
                                ISurgeon iSurgeon5 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon5, "-1876637992")) {
                                    iSurgeon5.surgeon$dispatch("-1876637992", new Object[]{this, jSONObject, dVar});
                                    return;
                                }
                                kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                                kotlin.jvm.internal.i.f(dVar, "itemViewModel");
                                SearchListCoordinator.f(this.this$0, jSONObject, dVar);
                            }
                        }, null, null, null, null, null, null, null, 4079));
                        eVar = eVar2;
                    }
                    kVar = new k(this.g, eVar, bVar2.a(), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.share.SearchListCoordinator$buildViewSpec$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m597invoke();
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m597invoke() {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "-475202709")) {
                                iSurgeon5.surgeon$dispatch("-475202709", new Object[]{this});
                            } else {
                                this.this$0.h();
                            }
                        }
                    }, new p<Integer, Boolean, kotlin.l>() { // from class: com.aliexpress.android.aesearch.srp.share.SearchListCoordinator$buildViewSpec$2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
                            return kotlin.l.a;
                        }

                        public final void invoke(int i, boolean z2) {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "-1907870085")) {
                                iSurgeon5.surgeon$dispatch("-1907870085", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z2)});
                                return;
                            }
                            SearchListCoordinator searchListCoordinator = this.this$0;
                            if (searchListCoordinator.n) {
                                return;
                            }
                            searchListCoordinator.c.f(i, z2);
                        }
                    });
                }
                jVarA = bVar.a(context, kVar);
                this.m = jVarA;
                if (!this.p.isEmpty()) {
                    jVarA.b(this.p, this.q);
                } else if (this.s) {
                    jVarA.b(this.r, false);
                }
            }
            jVar = jVarA;
        }
        return jVar.getView();
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1002802581")) {
            iSurgeon.surgeon$dispatch("-1002802581", new Object[]{this});
            return;
        }
        if (this.s) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-454984567")) {
                iSurgeon2.surgeon$dispatch("-454984567", new Object[]{this});
            } else {
                this.s = false;
                this.r = EmptyList.INSTANCE;
            }
            j jVar = this.m;
            if (jVar != null) {
                jVar.b(EmptyList.INSTANCE, false);
            }
        }
    }

    public final boolean h() {
        j jVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1078891459")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1078891459", new Object[]{this})).booleanValue();
        }
        if (this.n) {
            return false;
        }
        boolean zX0 = this.l.X0();
        if (zX0 && (jVar = this.m) != null) {
            jVar.a(LoadMoreState.STATE_LOADING);
        }
        return zX0;
    }

    public final void onCreate(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "357029134")) {
            iSurgeon.surgeon$dispatch("357029134", new Object[]{this, xVar});
        }
    }

    public final void onDestroy(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828998936")) {
            iSurgeon.surgeon$dispatch("828998936", new Object[]{this, xVar});
            return;
        }
        if (this.n) {
            return;
        }
        this.n = true;
        SearchListViewModel searchListViewModel = this.l;
        searchListViewModel.W0().k(this.u);
        searchListViewModel.getState().k(this.v);
        searchListViewModel.V0().k(this.w);
        this.m = null;
        this.o = null;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.p = emptyList;
        this.r = emptyList;
        this.s = false;
    }

    public final void onPause(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1359622252")) {
            iSurgeon.surgeon$dispatch("-1359622252", new Object[]{this, xVar});
        }
    }

    public final void onResume(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-552988801")) {
            iSurgeon.surgeon$dispatch("-552988801", new Object[]{this, xVar});
        }
    }

    public final void onStart(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588215040")) {
            iSurgeon.surgeon$dispatch("1588215040", new Object[]{this, xVar});
        }
    }

    public final void onStop(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-860981740")) {
            iSurgeon.surgeon$dispatch("-860981740", new Object[]{this, xVar});
        }
    }
}
