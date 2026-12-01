package com.aliexpress.android.aesearch.category.module.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.anc.core.container.ANCAdapterHelper;
import com.aliexpress.anc.core.container.ANCAppbarHelper;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.anc.core.container.solution.AncAppBarLayout;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.aesearch.category.module.content.floor.ahe.CategoryCommonAHEViewDelegate;
import com.aliexpress.android.aesearch.category.module.content.loadmore.CategoryLoadMoreImpl;
import com.aliexpress.android.aesearch.category.page.DefaultCategoryAheTemplateSeam;
import com.aliexpress.android.aesearch.category.page.r;
import com.aliexpress.android.aesearch.category.types.CategoryLoadMoreStatus;
import com.aliexpress.android.aesearch.category.types.CategoryLoadStatus;
import com.aliexpress.android.aesearch.category.usecase.v0;
import com.aliexpress.android.aesearch.category.usecase.w0;
import com.aliexpress.android.aesearch.category.usecase.x0;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.global.payment.floor.viewhoder2.AEPaymentBillingAddressViewHolder;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.counter.signup.WSignUpCounterMainViewModel2;
import com.aliexpress.w.library.page.bonus.fragment.BonusHistoryFragment;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.collections.y;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/content/CategoryFeedFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/service/eventcenter/a;", "<init>", "()V", "Lcom/aliexpress/service/eventcenter/EventBean;", "event", "Lkotlin/l;", "onEventHandler", "(Lcom/aliexpress/service/eventcenter/EventBean;)V", "a", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CategoryFeedFragment extends Fragment implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a p = new a();

    @NotNull
    public final kotlin.e a = kotlin.f.b(new kv1.a<CategorySubPageViewModel>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$subPageViewModel$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final CategorySubPageViewModel m324invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-953799702") ? (CategorySubPageViewModel) iSurgeon.surgeon$dispatch("-953799702", new Object[]{this}) : (CategorySubPageViewModel) new z0(this.this$0).a(CategorySubPageViewModel.class);
        }
    });

    @NotNull
    public final kotlin.e b = kotlin.f.b(new kv1.a<f>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$contentViewModel$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final f m308invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1203900458") ? (f) iSurgeon.surgeon$dispatch("1203900458", new Object[]{this}) : (f) new z0(this.this$0.requireParentFragment()).a(f.class);
        }
    });

    @NotNull
    public final n c = new n(new CategoryFeedFragment$source$1(this), new CategoryFeedFragment$source$2(this));

    @Nullable
    public iy.a d;

    @Nullable
    public ANCContainerView e;

    @Nullable
    public AncAppBarLayout f;

    @Nullable
    public CategoryLoadMoreImpl g;

    @Nullable
    public CategoryFeedFragment$registerDelegates$3.AnonymousClass1 h;

    @Nullable
    public com.aliexpress.android.aesearch.category.module.content.floor.filter.d i;

    @Nullable
    public CategoryFeedFragment$registerCouponRefresh$receiver$1 j;
    public boolean k;

    @Nullable
    public JSONObject l;

    @Nullable
    public hx.k m;
    public boolean n;
    public boolean o;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final CategoryFeedFragment a(int i, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-829918260")) {
                return (CategoryFeedFragment) iSurgeon.surgeon$dispatch("-829918260", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            }
            CategoryFeedFragment categoryFeedFragment = new CategoryFeedFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("arg_position", i);
            bundle.putBoolean("arg_is_view_more_page", z);
            categoryFeedFragment.setArguments(bundle);
            return categoryFeedFragment;
        }
    }

    public static void E2(CategoryFeedFragment categoryFeedFragment, CategoryLoadMoreStatus categoryLoadMoreStatus) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "30067909")) {
            iSurgeon.surgeon$dispatch("30067909", new Object[]{categoryFeedFragment, categoryLoadMoreStatus});
            return;
        }
        CategoryLoadMoreImpl categoryLoadMoreImpl = categoryFeedFragment.g;
        if (categoryLoadMoreImpl != null) {
            kotlin.jvm.internal.i.e(categoryLoadMoreStatus, INoCaptchaComponent.status);
            categoryLoadMoreImpl.b(m.d(categoryLoadMoreStatus), null);
        }
    }

    public static void F2(CategoryFeedFragment categoryFeedFragment, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-536659541")) {
            iSurgeon.surgeon$dispatch("-536659541", new Object[]{categoryFeedFragment, view});
        } else {
            categoryFeedFragment.e3();
        }
    }

    public static void G2(CategoryFeedFragment categoryFeedFragment, hx.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-798736092")) {
            iSurgeon.surgeon$dispatch("-798736092", new Object[]{categoryFeedFragment, kVar});
            return;
        }
        if (kVar == null || kVar == categoryFeedFragment.m) {
            return;
        }
        categoryFeedFragment.m = kVar;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "580460635")) {
            iSurgeon2.surgeon$dispatch("580460635", new Object[]{categoryFeedFragment, kVar});
        } else {
            if (kVar.c() != categoryFeedFragment.Z2()) {
                return;
            }
            if (kVar.b()) {
                categoryFeedFragment.n = true;
            } else {
                categoryFeedFragment.W2(kVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$observeAll$1$3$2] */
    public static void H2(final CategoryFeedFragment categoryFeedFragment, hx.n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1921674926")) {
            iSurgeon.surgeon$dispatch("1921674926", new Object[]{categoryFeedFragment, nVar});
            return;
        }
        if (nVar == null) {
            return;
        }
        categoryFeedFragment.a3().F1(nVar.b().g());
        v0 v0VarW0 = categoryFeedFragment.Y2().W0();
        hx.n nVarB = v0VarW0.b(categoryFeedFragment.Z2(), nVar);
        if (nVarB != null) {
            categoryFeedFragment.a3().U0(nVarB.d());
            categoryFeedFragment.a3().m1(nVarB.b(), nVarB.c(), new CategoryFeedFragment$observeAll$1$1(categoryFeedFragment), new CategoryFeedFragment$observeAll$1$2(categoryFeedFragment));
            return;
        }
        final hx.n nVarC = v0VarW0.c(categoryFeedFragment.Z2(), nVar);
        if (nVarC != null) {
            categoryFeedFragment.a3().U0(nVarC.d());
            categoryFeedFragment.a3().o1(nVarC.b(), nVarC.c(), new CategoryFeedFragment$observeAll$1$3$1(categoryFeedFragment), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$observeAll$1$3$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m311invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m311invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-503371040")) {
                        iSurgeon2.surgeon$dispatch("-503371040", new Object[]{this});
                    } else {
                        CategoryFeedFragment.P2(this.this$0, nVarC.b());
                    }
                }
            });
        }
    }

    public static void I2(CategoryFeedFragment categoryFeedFragment, CategoryLoadStatus categoryLoadStatus) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2031604650")) {
            iSurgeon.surgeon$dispatch("-2031604650", new Object[]{categoryFeedFragment, categoryLoadStatus});
            return;
        }
        kotlin.jvm.internal.i.e(categoryLoadStatus, INoCaptchaComponent.status);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2097932337")) {
            iSurgeon2.surgeon$dispatch("2097932337", new Object[]{categoryFeedFragment, categoryLoadStatus});
            return;
        }
        iy.a aVar = categoryFeedFragment.d;
        if (aVar == null) {
            return;
        }
        boolean z = categoryLoadStatus == CategoryLoadStatus.LOADING;
        boolean z2 = categoryLoadStatus == CategoryLoadStatus.ERROR;
        aVar.t(2131362659, z);
        aVar.t(2131362656, z2);
        m.c(aVar, z);
        if (z2) {
            m.b(aVar);
            categoryFeedFragment.Y2().X0().b("error");
        }
    }

    public static void J2(CategoryFeedFragment categoryFeedFragment, kotlin.l lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277146162")) {
            iSurgeon.surgeon$dispatch("277146162", new Object[]{categoryFeedFragment, lVar});
            return;
        }
        com.aliexpress.android.aesearch.category.module.content.floor.filter.d dVar = categoryFeedFragment.i;
        if (dVar != null) {
            dVar.s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$appendFeedToSource$1] */
    public static final void K2(final CategoryFeedFragment categoryFeedFragment, final JSONObject jSONObject) {
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-229631487")) {
            iSurgeon.surgeon$dispatch("-229631487", new Object[]{categoryFeedFragment, jSONObject});
        } else {
            categoryFeedFragment.a3().T0(jSONObject, new kv1.l<List<? extends IAncItemModel>, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$appendFeedToSource$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((List<? extends IAncItemModel>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull List<? extends IAncItemModel> list) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1038767643")) {
                        iSurgeon2.surgeon$dispatch("-1038767643", new Object[]{this, list});
                        return;
                    }
                    kotlin.jvm.internal.i.f(list, "feed");
                    if (this.this$0.isAdded()) {
                        this.this$0.c.D(q.b(list));
                        CategoryFeedFragment categoryFeedFragment2 = this.this$0;
                        categoryFeedFragment2.c.A(categoryFeedFragment2.a3().i1(jSONObject));
                        this.this$0.a3().u1();
                    }
                }
            });
        }
    }

    public static final String L2(CategoryFeedFragment categoryFeedFragment) {
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-135064620")) {
            return (String) iSurgeon.surgeon$dispatch("-135064620", new Object[]{categoryFeedFragment});
        }
        Context context = categoryFeedFragment.getContext();
        String strC = context != null ? ne.a.c(context) : null;
        return strC == null ? InitSecurityBridge.BLANK_STRING : strC;
    }

    public static final void M2(CategoryFeedFragment categoryFeedFragment, String str, String str2) {
        ke.f fVarA;
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1515657343")) {
            iSurgeon.surgeon$dispatch("-1515657343", new Object[]{categoryFeedFragment, str, str2});
            return;
        }
        if (str == null || w.E(str) || w.E(str2)) {
            return;
        }
        ke.f parentFragment = categoryFeedFragment.getParentFragment();
        ke.f fVar = parentFragment instanceof ke.f ? parentFragment : null;
        if (fVar == null || (fVarA = ke.g.a(fVar)) == null) {
            return;
        }
        ke.g.h(fVarA, str, str2);
    }

    public static final boolean N2(CategoryFeedFragment categoryFeedFragment, String str) {
        Object obj;
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1346958744")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1346958744", new Object[]{categoryFeedFragment, str})).booleanValue();
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            obj = Result.constructor-impl(JSON.parseObject(str));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        return kotlin.jvm.internal.i.a(jSONObject != null ? jSONObject.getString("eventId") : null, "1001");
    }

    public static final void O2(CategoryFeedFragment categoryFeedFragment) {
        JSONObject jSONObject;
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1296242710")) {
            iSurgeon.surgeon$dispatch("1296242710", new Object[]{categoryFeedFragment});
            return;
        }
        categoryFeedFragment.a3().F1(null);
        if (categoryFeedFragment.o || (jSONObject = categoryFeedFragment.l) == null) {
            return;
        }
        categoryFeedFragment.g3(jSONObject);
    }

    public static final void P2(CategoryFeedFragment categoryFeedFragment, hx.b bVar) {
        JSONObject jSONObject;
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1090153232")) {
            iSurgeon.surgeon$dispatch("1090153232", new Object[]{categoryFeedFragment, bVar});
            return;
        }
        categoryFeedFragment.a3().F1(bVar.g());
        if (categoryFeedFragment.o || (jSONObject = categoryFeedFragment.l) == null) {
            return;
        }
        categoryFeedFragment.g3(jSONObject);
    }

    public static final void Q2(final CategoryFeedFragment categoryFeedFragment, String str, String str2, JSONObject jSONObject) {
        JSONObject jSONObjectB;
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "232692019")) {
            iSurgeon.surgeon$dispatch("232692019", new Object[]{categoryFeedFragment, str, str2, jSONObject});
            return;
        }
        hx.n nVarE = categoryFeedFragment.Y2().W0().e(categoryFeedFragment.Z2());
        if (nVarE == null) {
            return;
        }
        String strH3 = categoryFeedFragment.h3();
        categoryFeedFragment.a3().I1(w.E(str) ? i0.e() : i0.i(new Pair[]{new Pair("itemTabId", str), new Pair("filterLabel", str2)}));
        if (w.E(str)) {
            jSONObjectB = null;
        } else {
            jSONObjectB = android.taobao.windvane.jsbridge.api.b.b("itemTabId", str, "filterLabel", str2);
            if (jSONObject != null) {
                jSONObjectB.put("appUrlParams", jSONObject);
            }
        }
        categoryFeedFragment.X2();
        categoryFeedFragment.i3();
        CategorySubPageViewModel categorySubPageViewModelA3 = categoryFeedFragment.a3();
        String strC = android.taobao.windvane.embed.a.c("Page_Category", strH3);
        if (jSONObjectB == null) {
            jSONObjectB = nVarE.b().m();
        }
        CategorySubPageViewModel.x1(categorySubPageViewModelA3, strC, strH3, jSONObjectB, nVarE.c(), new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$onFilterRefresh$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable JSONObject jSONObject2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1059974056")) {
                    iSurgeon2.surgeon$dispatch("-1059974056", new Object[]{this, jSONObject2});
                } else {
                    this.this$0.g3(jSONObject2);
                    CategoryFeedFragment.V2(this.this$0);
                }
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$onFilterRefresh$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m312invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m312invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-75145481")) {
                    iSurgeon2.surgeon$dispatch("-75145481", new Object[]{this});
                } else {
                    CategoryFeedFragment.S2(this.this$0);
                    CategoryFeedFragment.V2(this.this$0);
                }
            }
        }, new CategoryFeedFragment$onFilterRefresh$3(categoryFeedFragment), null, null, 896);
    }

    public static final void R2(final CategoryFeedFragment categoryFeedFragment) {
        hx.n nVarE;
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2004940054")) {
            iSurgeon.surgeon$dispatch("2004940054", new Object[]{categoryFeedFragment});
            return;
        }
        if (categoryFeedFragment.isResumed() && (nVarE = categoryFeedFragment.Y2().W0().e(categoryFeedFragment.Z2())) != null) {
            String strH3 = categoryFeedFragment.h3();
            categoryFeedFragment.Y2().c1();
            categoryFeedFragment.X2();
            CategorySubPageViewModel.x1(categoryFeedFragment.a3(), android.taobao.windvane.embed.a.c("Page_Category", strH3), strH3, nVarE.b().m(), nVarE.c(), new CategoryFeedFragment$onPullRefresh$1(categoryFeedFragment), new CategoryFeedFragment$onPullRefresh$2(categoryFeedFragment), new CategoryFeedFragment$onPullRefresh$3(categoryFeedFragment), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$onPullRefresh$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m315invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m315invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1705213182")) {
                        iSurgeon2.surgeon$dispatch("-1705213182", new Object[]{this});
                        return;
                    }
                    n nVar = this.this$0.c;
                    com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
                    nVar.L(com.alibaba.arch.h.d);
                }
            }, new CategoryFeedFragment$onPullRefresh$5(categoryFeedFragment), 512);
        }
    }

    public static final void S2(CategoryFeedFragment categoryFeedFragment) {
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "854845430")) {
            iSurgeon.surgeon$dispatch("854845430", new Object[]{categoryFeedFragment});
            return;
        }
        categoryFeedFragment.o = true;
        if (categoryFeedFragment.k) {
            return;
        }
        categoryFeedFragment.a3().q1();
    }

    public static final void T2(CategoryFeedFragment categoryFeedFragment) {
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-510942410")) {
            iSurgeon.surgeon$dispatch("-510942410", new Object[]{categoryFeedFragment});
            return;
        }
        n nVar = categoryFeedFragment.c;
        nVar.A(false);
        nVar.D(q.b(EmptyList.INSTANCE));
        categoryFeedFragment.a3().p1();
    }

    public static final void U2(CategoryFeedFragment categoryFeedFragment) {
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1884899199")) {
            iSurgeon.surgeon$dispatch("1884899199", new Object[]{categoryFeedFragment});
        } else {
            categoryFeedFragment.a3().s1();
            categoryFeedFragment.W2(new hx.k(categoryFeedFragment.Z2(), null, null, 14));
        }
    }

    public static final void V2(CategoryFeedFragment categoryFeedFragment) {
        categoryFeedFragment.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-832257383")) {
            iSurgeon.surgeon$dispatch("-832257383", new Object[]{categoryFeedFragment});
            return;
        }
        CategoryFeedFragment$registerDelegates$3.AnonymousClass1 anonymousClass1 = categoryFeedFragment.h;
        if (anonymousClass1 != null) {
            anonymousClass1.invoke();
        }
        categoryFeedFragment.h = null;
    }

    public static final CategoryCommonAHEViewDelegate f3(CategoryFeedFragment categoryFeedFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-620137737")) {
            return (CategoryCommonAHEViewDelegate) iSurgeon.surgeon$dispatch("-620137737", new Object[]{categoryFeedFragment});
        }
        Context contextRequireContext = categoryFeedFragment.requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
        return new CategoryCommonAHEViewDelegate(contextRequireContext, categoryFeedFragment.Y2().N0(), categoryFeedFragment.Y2().O0());
    }

    public final void W2(hx.k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1886718897")) {
            iSurgeon.surgeon$dispatch("1886718897", new Object[]{this, kVar});
            return;
        }
        hx.n nVarE = Y2().W0().e(Z2());
        if (nVarE == null) {
            return;
        }
        String strH3 = h3();
        Map<String, String> mapD = kVar.d();
        Map<String, String> mapC = mapD.isEmpty() ? nVarE.c() : i0.m(nVarE.c(), mapD);
        X2();
        i3();
        CategorySubPageViewModel categorySubPageViewModelA3 = a3();
        String strC = android.taobao.windvane.embed.a.c("Page_Category", strH3);
        JSONObject jSONObjectA = kVar.a();
        if (jSONObjectA == null) {
            jSONObjectA = nVarE.b().m();
        }
        CategorySubPageViewModel.x1(categorySubPageViewModelA3, strC, strH3, jSONObjectA, mapC, new CategoryFeedFragment$applyRefreshCommand$1(this), new CategoryFeedFragment$applyRefreshCommand$2(this), new CategoryFeedFragment$applyRefreshCommand$3(this), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$applyRefreshCommand$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m306invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m306invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-229625061")) {
                    iSurgeon2.surgeon$dispatch("-229625061", new Object[]{this});
                    return;
                }
                n nVar = this.this$0.c;
                com.alibaba.arch.h hVar = com.alibaba.arch.h.d;
                nVar.L(com.alibaba.arch.h.d);
            }
        }, new CategoryFeedFragment$applyRefreshCommand$5(this), 512);
    }

    public final void X2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1764644812")) {
            iSurgeon.surgeon$dispatch("1764644812", new Object[]{this});
        } else {
            this.o = false;
            this.l = null;
        }
    }

    public final f Y2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1450461516") ? (f) iSurgeon.surgeon$dispatch("-1450461516", new Object[]{this}) : (f) this.b.getValue();
    }

    public final int Z2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-634697503")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-634697503", new Object[]{this})).intValue();
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt("arg_position");
        }
        return 0;
    }

    public final CategorySubPageViewModel a3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-943331596") ? (CategorySubPageViewModel) iSurgeon.surgeon$dispatch("-943331596", new Object[]{this}) : (CategorySubPageViewModel) this.a.getValue();
    }

    public final void b3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "959601688")) {
            iSurgeon.surgeon$dispatch("959601688", new Object[]{this});
        } else {
            c3(i0.e());
        }
    }

    public final void c3(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328529105")) {
            iSurgeon.surgeon$dispatch("1328529105", new Object[]{this, map});
            return;
        }
        if (isResumed()) {
            Y2().W0().d(Z2(), map);
            hx.n nVarE = Y2().W0().e(Z2());
            if (nVarE == null) {
                return;
            }
            String strH3 = h3();
            i3();
            CategorySubPageViewModel.x1(a3(), android.taobao.windvane.embed.a.c("Page_Category", strH3), strH3, nVarE.b().m(), nVarE.c(), new CategoryFeedFragment$handleEventRefresh$1(this), new CategoryFeedFragment$handleEventRefresh$2(this), new CategoryFeedFragment$handleEventRefresh$3(this), null, null, 896);
        }
    }

    public final boolean d3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "703079310")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("703079310", new Object[]{this})).booleanValue();
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("arg_is_view_more_page");
        }
        return false;
    }

    public final void e3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-590355101")) {
            iSurgeon.surgeon$dispatch("-590355101", new Object[]{this});
            return;
        }
        hx.n nVarE = Y2().W0().e(Z2());
        if (nVarE == null) {
            return;
        }
        a3().n1(h3(), nVarE.b().m(), nVarE.c(), !this.k, new CategoryFeedFragment$onLoadMore$1(this), CategoryFeedFragment$onLoadMore$2.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$renderFeed$1] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$renderFeed$2] */
    public final void g3(final JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "158336231")) {
            iSurgeon.surgeon$dispatch("158336231", new Object[]{this, jSONObject});
        } else {
            this.l = jSONObject;
            a3().W0(jSONObject, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$renderFeed$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m321invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m321invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2016219186")) {
                        iSurgeon2.surgeon$dispatch("-2016219186", new Object[]{this});
                    } else {
                        w0.c(this.this$0.Y2().X0());
                    }
                }
            }, new kv1.l<List<? extends IAncItemModel>, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$renderFeed$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((List<? extends IAncItemModel>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull List<? extends IAncItemModel> list) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1098569698")) {
                        iSurgeon2.surgeon$dispatch("-1098569698", new Object[]{this, list});
                        return;
                    }
                    kotlin.jvm.internal.i.f(list, "feed");
                    if (this.this$0.isAdded()) {
                        CategoryFeedFragment categoryFeedFragment = this.this$0;
                        AncAppBarLayout ancAppBarLayout = categoryFeedFragment.f;
                        if (ancAppBarLayout != null) {
                            ancAppBarLayout.setData(categoryFeedFragment.a3().b1(), this.this$0.a3().a1(), null);
                        }
                        this.this$0.c.D(q.b(list));
                        CategoryFeedFragment categoryFeedFragment2 = this.this$0;
                        categoryFeedFragment2.c.A(categoryFeedFragment2.a3().i1(jSONObject));
                        this.this$0.a3().p1();
                        CategoryFeedFragment categoryFeedFragment3 = this.this$0;
                        categoryFeedFragment3.k = true;
                        JSONObject jSONObjectZ0 = categoryFeedFragment3.a3().Z0(jSONObject);
                        if (jSONObjectZ0 != null) {
                            this.this$0.Y2().a1(jSONObjectZ0);
                        }
                        this.this$0.a3().X0(jSONObject);
                        this.this$0.a3().u1();
                        w0.d(this.this$0.Y2().X0());
                        this.this$0.Y2().X0().b("success");
                    }
                }
            });
        }
    }

    public final String h3() {
        String strD;
        hx.b bVarB;
        JSONArray jSONArrayE;
        hx.m mVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-221599567")) {
            return (String) iSurgeon.surgeon$dispatch("-221599567", new Object[]{this});
        }
        hx.n nVarE = Y2().W0().e(Z2());
        String strC = null;
        if (nVarE == null || (strD = nVarE.d()) == null || strD.length() <= 0) {
            strD = null;
        }
        hx.n nVar = (hx.n) Y2().T0().d();
        if (nVar != null && (bVarB = nVar.b()) != null && (jSONArrayE = bVarB.e()) != null && (mVar = (hx.m) y.J(Z2(), new x0().a(jSONArrayE))) != null) {
            strC = mVar.c();
        }
        if (strD == null) {
            return strC == null ? InitSecurityBridge.BLANK_STRING : strC;
        }
        return strD;
    }

    public final void i3() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "505840576")) {
            iSurgeon.surgeon$dispatch("505840576", new Object[]{this});
        } else {
            a3().s1();
            this.k = false;
        }
    }

    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "758534930")) {
            return (View) iSurgeon.surgeon$dispatch("758534930", new Object[]{this, layoutInflater, viewGroup, bundle});
        }
        kotlin.jvm.internal.i.f(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559366, viewGroup, false);
        kotlin.jvm.internal.i.e(viewInflate, "inflater.inflate(R.layou…y_feed, container, false)");
        return viewInflate;
    }

    public final void onDestroyView() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "476279693")) {
            iSurgeon.surgeon$dispatch("476279693", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1539146668")) {
            iSurgeon2.surgeon$dispatch("-1539146668", new Object[]{this});
        } else {
            try {
                EventCenter.b().f(this);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            CategoryFeedFragment$registerCouponRefresh$receiver$1 categoryFeedFragment$registerCouponRefresh$receiver$1 = this.j;
            if (categoryFeedFragment$registerCouponRefresh$receiver$1 != null) {
                Context context = getContext();
                if (context != null) {
                    try {
                        l2.a.b(context).e(categoryFeedFragment$registerCouponRefresh$receiver$1);
                        obj = Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th2) {
                        obj = Result.constructor-impl(kotlin.g.a(th2));
                    }
                    Result.box-impl(obj);
                }
                this.j = null;
            }
        }
        zw.a.a.a();
        this.e = null;
        this.f = null;
        this.g = null;
        this.d = null;
        super.onDestroyView();
    }

    public void onEventHandler(@Nullable EventBean event) {
        Map<String, String> mapA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "946861756")) {
            iSurgeon.surgeon$dispatch("946861756", new Object[]{this, event});
            return;
        }
        Object obj = event != null ? event.object : null;
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject == null) {
            return;
        }
        String string = jSONObject.getString("eventId");
        if (kotlin.jvm.internal.i.a(string, "1001")) {
            b3();
        } else {
            if (!kotlin.jvm.internal.i.a(string, "1002") || (mapA = com.aliexpress.android.aesearch.category.usecase.i.a.a(jSONObject)) == null) {
                return;
            }
            c3(mapA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$onResume$1] */
    public final void onResume() {
        hx.m mVar;
        final String strC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1611897745")) {
            iSurgeon.surgeon$dispatch("1611897745", new Object[]{this});
            return;
        }
        super.onResume();
        if (this.n) {
            this.n = false;
            W2(new hx.k(Z2(), null, null, 14));
        }
        final hx.n nVar = (hx.n) Y2().T0().d();
        if (Y2().W0().e(Z2()) != null || nVar == null || (mVar = (hx.m) y.J(Z2(), new x0().a(nVar.b().e()))) == null || (strC = mVar.c()) == null) {
            return;
        }
        String strConcat = "Page_Category".concat(strC);
        a3().s1();
        a3().z1(strConcat, strC, d3(), new kv1.l<hx.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment.onResume.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((hx.b) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable hx.b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1376759406")) {
                    iSurgeon2.surgeon$dispatch("1376759406", new Object[]{this, bVar});
                } else if (bVar != null) {
                    CategoryFeedFragment categoryFeedFragment = CategoryFeedFragment.this;
                    hx.n nVar2 = nVar;
                    categoryFeedFragment.Y2().Z0(m.e(bVar, nVar2.b().e(), strC, nVar2.c()));
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.view.View, com.aliexpress.anc.core.container.ANCContainerView] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.content.BroadcastReceiver, com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerCouponRefresh$receiver$1] */
    /* JADX WARN: Type inference failed for: r8v3, types: [com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$3] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "862424651")) {
            iSurgeon.surgeon$dispatch("862424651", new Object[]{this, view, bundle});
            return;
        }
        kotlin.jvm.internal.i.f(view, "view");
        super.onViewCreated(view, bundle);
        iy.a aVar = new iy.a(view);
        this.d = aVar;
        a3().D1(new com.aliexpress.android.aesearch.category.usecase.q(new com.aliexpress.android.aesearch.category.page.f()));
        a3().B1(d3());
        a3().C1(new r(com.aliexpress.android.aesearch.category.usecase.g.a.b(d3()), 30));
        a3().H1(new DefaultCategoryAheTemplateSeam(Y2().N0()));
        a3().E1(new com.aliexpress.android.aesearch.category.page.n());
        a3().A1(new com.aliexpress.android.aesearch.category.page.e());
        a3().G1(new com.aliexpress.android.aesearch.category.page.o());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1720193806")) {
            iSurgeon2.surgeon$dispatch("1720193806", new Object[]{this, aVar});
        } else {
            ?? r0 = (ANCContainerView) aVar.b(2131362651);
            if (r0 != 0) {
                this.e = r0;
                AncAppBarLayout ancAppBarLayout = (AncAppBarLayout) aVar.b(2131362652);
                this.f = ancAppBarLayout;
                if (ancAppBarLayout != null) {
                    ancAppBarLayout.setDiffEnable(true);
                }
                Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
                kotlin.jvm.internal.i.e(lifecycle, "viewLifecycleOwner.lifecycle");
                r0.bindObserver(lifecycle);
                e0 e0Var = new e0();
                e0Var.m(this.c);
                r0.setViewModel(new com.aliexpress.android.aesearch.category.module.content.a(e0Var));
                r0.setLayoutType(ANCContainerView.LayoutType.LAYOUT_STAGGERED);
                RecyclerView recyclerView = r0.getRecyclerView();
                if (recyclerView != null) {
                    recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
                }
                RecyclerView recyclerView2 = r0.getRecyclerView();
                if (recyclerView2 != null) {
                    Context context = r0.getContext();
                    kotlin.jvm.internal.i.e(context, "container.context");
                    recyclerView2.addItemDecoration(new tt.i(context).i(6.0f).d().f().e(true).b());
                }
                r0.setPreloadNumber(6);
                Context context2 = r0.getContext();
                kotlin.jvm.internal.i.e(context2, "container.context");
                CategoryLoadMoreImpl categoryLoadMoreImpl = new CategoryLoadMoreImpl(context2, new cm0.c(this, 2));
                this.g = categoryLoadMoreImpl;
                r0.setLoadMoreProvider(categoryLoadMoreImpl);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1547382615")) {
                    iSurgeon3.surgeon$dispatch("-1547382615", new Object[]{this, r0});
                } else {
                    RecyclerView recyclerView3 = r0.getRecyclerView();
                    if (recyclerView3 != null) {
                        recyclerView3.addOnScrollListener(new k(this));
                    }
                }
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1236000226")) {
            iSurgeon4.surgeon$dispatch("1236000226", new Object[]{this});
        } else {
            ANCContainerView aNCContainerView = this.e;
            ANCAdapterHelper adapterHelper = aNCContainerView != null ? aNCContainerView.getAdapterHelper() : null;
            AncAppBarLayout ancAppBarLayout2 = this.f;
            ANCAppbarHelper adapterHelper2 = ancAppBarLayout2 != null ? ancAppBarLayout2.getAdapterHelper() : null;
            if (adapterHelper != null) {
                adapterHelper.n(new dy.a(null), "skeleton_card");
            }
            if (adapterHelper != null) {
                adapterHelper.n(new com.aliexpress.android.aesearch.category.module.content.floor.lv3.a(new CategoryFeedFragment$registerDelegates$1(this)), "category_lv3_recommend");
            }
            if (adapterHelper2 != null) {
                adapterHelper2.h("category_lv3_recommend", new com.aliexpress.android.aesearch.category.module.content.floor.lv3.a(new CategoryFeedFragment$registerDelegates$2(this)));
            }
            if (adapterHelper != null) {
                adapterHelper.n(f3(this), "CategoryCommonAHEViewModel");
            }
            if (adapterHelper2 != null) {
                adapterHelper2.h("CategoryCommonAHEViewModel", f3(this));
            }
            com.aliexpress.android.aesearch.category.module.content.floor.filter.c cVarP0 = Y2().P0();
            if (cVarP0 == null) {
                cVarP0 = com.aliexpress.android.aesearch.category.module.content.floor.filter.g.a;
            }
            com.aliexpress.android.aesearch.category.module.content.floor.filter.d dVar = new com.aliexpress.android.aesearch.category.module.content.floor.filter.d(cVarP0, new kv1.q<String, String, JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((String) obj, (String) obj2, (JSONObject) obj3);
                    return kotlin.l.a;
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$3$1] */
                public final void invoke(@NotNull String str, @NotNull String str2, @Nullable JSONObject jSONObject) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1250681037")) {
                        iSurgeon5.surgeon$dispatch("1250681037", new Object[]{this, str, str2, jSONObject});
                        return;
                    }
                    kotlin.jvm.internal.i.f(str, "itemTabId");
                    kotlin.jvm.internal.i.f(str2, "filterLabel");
                    final CategoryFeedFragment categoryFeedFragment = this.this$0;
                    categoryFeedFragment.h = new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$3.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m320invoke();
                            return kotlin.l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m320invoke() {
                            ISurgeon iSurgeon6 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon6, "1649707394")) {
                                iSurgeon6.surgeon$dispatch("1649707394", new Object[]{this});
                                return;
                            }
                            com.aliexpress.android.aesearch.category.module.content.floor.filter.d dVar2 = categoryFeedFragment.i;
                            if (dVar2 != null) {
                                dVar2.t();
                            }
                        }
                    };
                    CategoryFeedFragment.Q2(this.this$0, str, str2, jSONObject);
                }
            });
            this.i = dVar;
            if (adapterHelper2 != null) {
                adapterHelper2.h("category_filter_tab", dVar);
            }
            bx.a aVar2 = new bx.a(Y2().N0());
            aVar2.v(new com.aliexpress.android.aesearch.common.floor.product.a(null, null, new kv1.q<String, JSONObject, wx.a, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(3);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((String) obj, (JSONObject) obj2, (wx.a) obj3);
                    return kotlin.l.a;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v1, types: [com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$4$1] */
                public final void invoke(@Nullable String str, @NotNull JSONObject jSONObject, @NotNull wx.a aVar3) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1155186163")) {
                        iSurgeon5.surgeon$dispatch("1155186163", new Object[]{this, str, jSONObject, aVar3});
                        return;
                    }
                    kotlin.jvm.internal.i.f(jSONObject, "extInfo");
                    kotlin.jvm.internal.i.f(aVar3, "floor");
                    CategorySubPageViewModel categorySubPageViewModelA3 = this.this$0.a3();
                    final CategoryFeedFragment categoryFeedFragment = this.this$0;
                    categorySubPageViewModelA3.Y0(str, jSONObject, aVar3, new kv1.l<List<? extends IAncItemModel>, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$4.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((List<? extends IAncItemModel>) obj);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull List<? extends IAncItemModel> list) {
                            ISurgeon iSurgeon6 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon6, "-1006600686")) {
                                iSurgeon6.surgeon$dispatch("-1006600686", new Object[]{this, list});
                            } else {
                                kotlin.jvm.internal.i.f(list, "updated");
                                categoryFeedFragment.c.D(q.b(list));
                            }
                        }
                    });
                }
            }, new kv1.p<String, JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, (JSONObject) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull String str, @NotNull JSONObject jSONObject) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1563413913")) {
                        iSurgeon5.surgeon$dispatch("1563413913", new Object[]{this, str, jSONObject});
                        return;
                    }
                    kotlin.jvm.internal.i.f(str, DialogData.ActionBtn.ACTION_URL);
                    kotlin.jvm.internal.i.f(jSONObject, "imageData");
                    FragmentActivity activity = this.this$0.getActivity();
                    if (activity != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("imageData", jSONObject.toJSONString());
                        Nav.d(activity).C(bundle2).z(str);
                    }
                }
            }, null, new kv1.p<String, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$6
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable String str, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar2) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "-917918849")) {
                        iSurgeon5.surgeon$dispatch("-917918849", new Object[]{this, str, dVar2});
                    } else {
                        kotlin.jvm.internal.i.f(dVar2, "<anonymous parameter 1>");
                        this.this$0.a3().g1(str, CategoryFeedFragment.L2(this.this$0));
                    }
                }
            }, new kv1.p<String, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$7
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable String str, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar2) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "575993600")) {
                        iSurgeon5.surgeon$dispatch("575993600", new Object[]{this, str, dVar2});
                    } else {
                        kotlin.jvm.internal.i.f(dVar2, "<anonymous parameter 1>");
                        this.this$0.a3().g1(str, CategoryFeedFragment.L2(this.this$0));
                    }
                }
            }, new kv1.p<String, com.aliexpress.android.aesearch.common.floor.product.d, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$8
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((String) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable String str, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar2) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "2069906049")) {
                        iSurgeon5.surgeon$dispatch("2069906049", new Object[]{this, str, dVar2});
                    } else {
                        kotlin.jvm.internal.i.f(dVar2, "<anonymous parameter 1>");
                        this.this$0.a3().h1(str, CategoryFeedFragment.L2(this.this$0));
                    }
                }
            }, new kv1.p<JSONObject, String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$9
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((JSONObject) obj, (String) obj2);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject, @NotNull String str) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "222262513")) {
                        iSurgeon5.surgeon$dispatch("222262513", new Object[]{this, jSONObject, str});
                        return;
                    }
                    kotlin.jvm.internal.i.f(jSONObject, "p4pData");
                    kotlin.jvm.internal.i.f(str, "productId");
                    this.this$0.a3().y1(jSONObject, str, CategoryFeedFragment.L2(this.this$0));
                }
            }, null, new kv1.r<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, String, String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerDelegates$10
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(4);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2, (String) obj3, (String) obj4);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar2, @Nullable String str, @NotNull String str2) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "2012518992")) {
                        iSurgeon5.surgeon$dispatch("2012518992", new Object[]{this, jSONObject, dVar2, str, str2});
                        return;
                    }
                    kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                    kotlin.jvm.internal.i.f(dVar2, "vm");
                    kotlin.jvm.internal.i.f(str2, "spmD");
                    CategoryFeedFragment.M2(this.this$0, str, str2);
                    this.this$0.a3().f1(dVar2, jSONObject, CategoryFeedFragment.L2(this.this$0));
                }
            }, null, 2579));
            if (adapterHelper != null) {
                adapterHelper.n(aVar2, "itemList");
            }
        }
        aVar.p(2131362655, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment.onViewCreated.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m317invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m317invoke() {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1397686360")) {
                    iSurgeon5.surgeon$dispatch("1397686360", new Object[]{this});
                } else {
                    CategoryFeedFragment.U2(CategoryFeedFragment.this);
                }
            }
        });
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1905966840")) {
            iSurgeon5.surgeon$dispatch("1905966840", new Object[]{this});
        } else {
            Y2().T0().f(getViewLifecycleOwner(), new g(this, 0));
            a3().e1().f(getViewLifecycleOwner(), new h(this, i));
            a3().d1().f(getViewLifecycleOwner(), new f0() { // from class: com.aliexpress.android.aesearch.category.module.content.i
                public final void onChanged(Object obj) {
                    switch (i) {
                        case 0:
                            CategoryFeedFragment.E2((CategoryFeedFragment) this, (CategoryLoadMoreStatus) obj);
                            break;
                        case 1:
                            WSignUpCounterMainViewModel2.h1((WSignUpCounterMainViewModel2.asyncRequest.1) this, obj);
                            break;
                        case 2:
                            AEPaymentBillingAddressViewHolder.a0((AEPaymentBillingAddressViewHolder) this, (Boolean) obj);
                            break;
                        default:
                            BonusHistoryFragment.L2((BonusHistoryFragment) this, (com.alibaba.arch.i) obj);
                            break;
                    }
                }
            });
            Y2().S0().f(getViewLifecycleOwner(), new com.alibaba.global.payment.ui.viewholder2.b(this, 1));
            Y2().V0().f(getViewLifecycleOwner(), new j(this, i));
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1275471547")) {
            iSurgeon6.surgeon$dispatch("1275471547", new Object[]{this});
            return;
        }
        try {
            EventCenter.b().e(this, new EventType[]{EventType.build("AEPopBroadcast", 0, EventType.ThreadMode.MainThread)});
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        Context context3 = getContext();
        if (context3 == null) {
            return;
        }
        ?? r3 = new BroadcastReceiver() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryFeedFragment$registerCouponRefresh$receiver$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.BroadcastReceiver
            public void onReceive(@Nullable Context context4, @Nullable Intent intent) {
                Bundle extras;
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "-980984296")) {
                    iSurgeon7.surgeon$dispatch("-980984296", new Object[]{this, context4, intent});
                    return;
                }
                Object obj = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.get("param");
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (CategoryFeedFragment.N2(this.this$0, jSONObject != null ? jSONObject.toJSONString() : null)) {
                    this.this$0.b3();
                }
            }
        };
        this.j = r3;
        try {
            l2.a.b(context3).c((BroadcastReceiver) r3, new IntentFilter("AEPopBroadcast"));
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
