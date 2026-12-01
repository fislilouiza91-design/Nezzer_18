package com.aliexpress.android.aesearch.recommend.common;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.i;
import androidx.lifecycle.x;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.aesearch.common.floor.product.repo.CardModalFeedbackRepoImpl;
import com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis.CommonRecommendJarvisController;
import com.aliexpress.android.aesearch.recommend.module.commonwaterfall.viewmodel.CommonRecommendViewModel;
import com.aliexpress.android.aesearch.recommend.module.jarvis.JarvisOverlayRenderer;
import com.aliexpress.android.aesearch.recommend.module.jarvis.e;
import com.aliexpress.android.aesearch.recommend.module.jarvis.usecase.JarvisRequestUseCase;
import com.aliexpress.android.aesearch.service.recommend.CommonRecommendRefreshPolicy;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import com.ut.mini.UTAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.q;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.coroutines.h;
import kotlin.g;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.flow.w1;
import kotlinx.coroutines.internal.f;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z;
import kv1.l;
import kv1.r;
import lz.b;
import lz.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import py.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/recommend/common/CommonRecommendCoordinator;", "Llz/a;", "Landroidx/lifecycle/i;", "a", "harness-ae-recommend_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CommonRecommendCoordinator implements lz.a, i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final b a;

    @NotNull
    public final e0 b;

    @NotNull
    public final l<Context, my.a> c;

    @NotNull
    public final cy.a d;

    @NotNull
    public final CommonRecommendJarvisController e;

    @NotNull
    public final l<x0, e> f;

    @NotNull
    public final l<Context, RecyclerView.ItemDecoration> g;

    @Nullable
    public AEBasicFragment h;

    @Nullable
    public c i;

    @Nullable
    public CommonRecommendViewModel j;

    @Nullable
    public d k;

    @Nullable
    public x0 l;

    @Nullable
    public e m;

    @Nullable
    public com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui.a n;

    @Nullable
    public RecyclerView.ItemDecoration o;

    @NotNull
    public List<? extends List<? extends IAncItemModel>> p;

    @NotNull
    public final LinkedHashSet q;

    @NotNull
    public final py.a r;

    @NotNull
    public final py.i s;
    public boolean t;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.common.CommonRecommendCoordinator$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements l<Context, my.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AnonymousClass1(Object obj) {
            super(1, obj, my.b.class, "create", "create(Landroid/content/Context;)Lcom/aliexpress/android/aesearch/recommend/module/commonwaterfall/config/CommonRecommendDependencies;", 0);
        }

        @NotNull
        public final my.a invoke(@NotNull Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1287002181")) {
                return (my.a) iSurgeon.surgeon$dispatch("1287002181", new Object[]{this, context});
            }
            kotlin.jvm.internal.i.f(context, "p0");
            return ((my.b) ((CallableReference) this).receiver).a(context);
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.common.CommonRecommendCoordinator$3, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements kv1.a<Map<String, ? extends String>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AnonymousClass3(Object obj) {
            super(0, obj, ry.b.class, "buildJarvisCommonParams", "buildJarvisCommonParams()Ljava/util/Map;", 0);
        }

        @NotNull
        public final Map<String, String> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1105932246") ? (Map) iSurgeon.surgeon$dispatch("1105932246", new Object[]{this}) : ((ry.b) ((CallableReference) this).receiver).c();
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.common.CommonRecommendCoordinator$5, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements l<x0, JarvisOverlayRenderer> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        public AnonymousClass5() {
            super(1, JarvisOverlayRenderer.class, "<init>", "<init>(Lcom/ahe/android/hybridengine/AHEngineRouter;)V", 0);
        }

        @NotNull
        public final JarvisOverlayRenderer invoke(@Nullable x0 x0Var) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "300799503") ? (JarvisOverlayRenderer) iSurgeon.surgeon$dispatch("300799503", new Object[]{this, x0Var}) : new JarvisOverlayRenderer(x0Var);
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.recommend.common.CommonRecommendCoordinator$6, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements l<Context, RecyclerView.ItemDecoration> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        public AnonymousClass6() {
            super(1, com.aliexpress.android.aesearch.recommend.common.a.class, "buildCardSpacingDecoration", "buildCardSpacingDecoration(Landroid/content/Context;)Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", 1);
        }

        @NotNull
        public final RecyclerView.ItemDecoration invoke(@NotNull Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1292616062")) {
                return (RecyclerView.ItemDecoration) iSurgeon.surgeon$dispatch("1292616062", new Object[]{this, context});
            }
            kotlin.jvm.internal.i.f(context, "p0");
            return com.aliexpress.android.aesearch.recommend.common.a.a(context);
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public static final a a = new a();

        @NotNull
        public final CommonRecommendViewModel a(@NotNull AEBasicFragment aEBasicFragment, @NotNull b bVar, @NotNull py.b bVar2, @NotNull oy.i iVar, @NotNull com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis.b bVar3, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1360179720")) {
                return (CommonRecommendViewModel) iSurgeon.surgeon$dispatch("1360179720", new Object[]{this, aEBasicFragment, bVar, bVar2, iVar, bVar3, str});
            }
            kotlin.jvm.internal.i.f(bVar2, "loader");
            kotlin.jvm.internal.i.f(iVar, "requestContextProvider");
            kotlin.jvm.internal.i.f(str, "key");
            return (CommonRecommendViewModel) new z0(aEBasicFragment, new CommonRecommendViewModel.a(bVar2, bVar.a(), bVar.c(), bVar.b(), iVar, bVar3)).b(CommonRecommendViewModel.class, str);
        }
    }

    public CommonRecommendCoordinator() {
        throw null;
    }

    public CommonRecommendCoordinator(AEBasicFragment aEBasicFragment, b bVar, c cVar) {
        a2 a2VarA = am1.d.a();
        ax1.b bVar2 = q0.a;
        f fVarA = f0.a(h.a.a.b(u.a.m0(), a2VarA));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(my.b.a);
        a aVar = a.a;
        AnonymousClass2 anonymousClass2 = new kv1.a<x0>() { // from class: com.aliexpress.android.aesearch.recommend.common.CommonRecommendCoordinator.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x0 m407invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-311592849") ? (x0) iSurgeon.surgeon$dispatch("-311592849", new Object[]{this}) : kx.d.a("commonRecommend", null, null, 14);
            }
        };
        cy.a aVar2 = new cy.a(new CardModalFeedbackRepoImpl());
        CommonRecommendJarvisController commonRecommendJarvisController = new CommonRecommendJarvisController(new JarvisRequestUseCase(3, new AnonymousClass3(ry.b.a), new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.recommend.common.CommonRecommendCoordinator.4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "489212896")) {
                    return (String) iSurgeon.surgeon$dispatch("489212896", new Object[]{this});
                }
                String jSONString = ry.b.a.a().toJSONString();
                kotlin.jvm.internal.i.e(jSONString, "JarvisRuntimeParamsProvi…raConfig().toJSONString()");
                return jSONString;
            }
        }));
        AnonymousClass5 anonymousClass5 = AnonymousClass5.INSTANCE;
        AnonymousClass6 anonymousClass6 = AnonymousClass6.INSTANCE;
        kotlin.jvm.internal.i.f(anonymousClass2, "aheEngineFactory");
        kotlin.jvm.internal.i.f(anonymousClass5, "jarvisOverlayRendererFactory");
        kotlin.jvm.internal.i.f(anonymousClass6, "decorationFactory");
        this.a = bVar;
        this.b = fVarA;
        this.c = anonymousClass1;
        this.d = aVar2;
        this.e = commonRecommendJarvisController;
        this.f = anonymousClass5;
        this.g = anonymousClass6;
        this.h = aEBasicFragment;
        String str = "CommonRecommend:" + UUID.randomUUID();
        this.i = cVar;
        x0 x0Var = (x0) anonymousClass2.invoke();
        this.l = x0Var;
        this.m = (e) anonymousClass5.invoke(x0Var);
        this.p = EmptyList.INSTANCE;
        this.q = new LinkedHashSet();
        this.r = new py.a();
        py.i iVar = new py.i(kotlin.jvm.internal.i.a(bVar.a(), "appMyAeRecommend"), new CommonRecommendCoordinator$userBehaviorTracker$1(this));
        this.s = iVar;
        Context applicationContext = aEBasicFragment.requireContext().getApplicationContext();
        kotlin.jvm.internal.i.e(applicationContext, "fragment.requireContext().applicationContext");
        my.a aVar3 = (my.a) anonymousClass1.invoke(applicationContext);
        this.k = aVar3.b();
        this.j = aVar.a(aEBasicFragment, bVar, aVar3.a(), aVar3.c(), new com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis.b(iVar, commonRecommendJarvisController), str);
        st.a<?> bVar3 = new com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui.b();
        x0 x0Var2 = this.l;
        CommonRecommendCoordinator$productDelegate$1 commonRecommendCoordinator$productDelegate$1 = new CommonRecommendCoordinator$productDelegate$1(this);
        final CommonRecommendCoordinator$productDelegate$2 commonRecommendCoordinator$productDelegate$2 = new CommonRecommendCoordinator$productDelegate$2(this);
        CommonRecommendCoordinator$productDelegate$3 commonRecommendCoordinator$productDelegate$3 = new CommonRecommendCoordinator$productDelegate$3(this);
        CommonRecommendCoordinator$productDelegate$4 commonRecommendCoordinator$productDelegate$4 = new CommonRecommendCoordinator$productDelegate$4(this);
        com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui.a aVar4 = new com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui.a(x0Var2);
        aVar4.v(new com.aliexpress.android.aesearch.common.floor.product.a(null, null, commonRecommendCoordinator$productDelegate$4, commonRecommendCoordinator$productDelegate$3, null, null, null, null, null, commonRecommendCoordinator$productDelegate$1, new r<JSONObject, com.aliexpress.android.aesearch.common.floor.product.d, String, String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui.CommonRecommendProductDelegate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((JSONObject) obj, (com.aliexpress.android.aesearch.common.floor.product.d) obj2, (String) obj3, (String) obj4);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull JSONObject jSONObject, @NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar, @Nullable String str2, @NotNull String str3) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "848808798")) {
                    iSurgeon.surgeon$dispatch("848808798", new Object[]{this, jSONObject, dVar, str2, str3});
                    return;
                }
                kotlin.jvm.internal.i.f(jSONObject, CategoryAheDispatchEventHandler.KEY_EVENT_PARAMS);
                kotlin.jvm.internal.i.f(dVar, "viewModel");
                kotlin.jvm.internal.i.f(str3, "<anonymous parameter 3>");
                commonRecommendCoordinator$productDelegate$2.invoke(jSONObject, dVar);
            }
        }, null, 2547));
        this.n = aVar4;
        cVar.c(com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui.c.class, bVar3);
        cVar.c(com.aliexpress.android.aesearch.common.floor.product.d.class, aVar4);
        CommonRecommendViewModel commonRecommendViewModel = this.j;
        if (commonRecommendViewModel == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1443378883")) {
            iSurgeon.surgeon$dispatch("-1443378883", new Object[]{this, commonRecommendViewModel});
        } else {
            kotlinx.coroutines.f.a(fVarA, (z) null, (CoroutineStart) null, new CommonRecommendCoordinator$observePageState$1(commonRecommendViewModel, this, null), 3);
            kotlinx.coroutines.f.a(fVarA, (z) null, (CoroutineStart) null, new CommonRecommendCoordinator$observePageState$2(commonRecommendViewModel, this, null), 3);
        }
        aEBasicFragment.getLifecycle().a(this);
    }

    public static final void e(CommonRecommendCoordinator commonRecommendCoordinator, oy.a aVar) {
        Object obj;
        int iN = 0;
        commonRecommendCoordinator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2003548798")) {
            iSurgeon.surgeon$dispatch("-2003548798", new Object[]{commonRecommendCoordinator, aVar});
            return;
        }
        try {
            d dVar = commonRecommendCoordinator.k;
            if (dVar == null) {
                throw new IllegalStateException("Required value was null.");
            }
            oy.e eVarB = aVar.b();
            if (!aVar.c()) {
                iN = commonRecommendCoordinator.n();
            }
            obj = Result.constructor-impl(dVar.b(eVarB, iN));
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                c cVar = commonRecommendCoordinator.i;
                if (cVar != null) {
                    String message = th.getMessage();
                    if (message == null) {
                        message = InitSecurityBridge.BLANK_STRING;
                    }
                    cVar.f(message, aVar.c());
                    return;
                }
                return;
            }
            oy.f fVar = (oy.f) obj;
            kx.a.a.b(commonRecommendCoordinator.l, fVar.a(), fVar.b());
            List<List<IAncItemModel>> listM = aVar.c() ? commonRecommendCoordinator.m(fVar.d()) : y.V(commonRecommendCoordinator.p, commonRecommendCoordinator.m(q.b(fVar.c())));
            commonRecommendCoordinator.p = listM;
            c cVar2 = commonRecommendCoordinator.i;
            if (cVar2 != null) {
                cVar2.a(listM, aVar.c(), aVar.a());
            }
        } catch (Throwable th2) {
            obj = Result.constructor-impl(g.a(th2));
        }
    }

    public static final void f(CommonRecommendCoordinator commonRecommendCoordinator, String str, JSONObject jSONObject) {
        c cVar;
        commonRecommendCoordinator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-397274716")) {
            iSurgeon.surgeon$dispatch("-397274716", new Object[]{commonRecommendCoordinator, str, jSONObject});
        } else {
            if (commonRecommendCoordinator.t || (cVar = commonRecommendCoordinator.i) == null) {
                return;
            }
            cVar.g(jSONObject, str);
        }
    }

    public static final void g(CommonRecommendCoordinator commonRecommendCoordinator, JSONObject jSONObject, com.aliexpress.android.aesearch.common.floor.product.d dVar) {
        CommonRecommendViewModel commonRecommendViewModel;
        oy.d dVarS0;
        commonRecommendCoordinator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445933140")) {
            iSurgeon.surgeon$dispatch("-1445933140", new Object[]{commonRecommendCoordinator, jSONObject, dVar});
        } else {
            if (commonRecommendCoordinator.t || (commonRecommendViewModel = commonRecommendCoordinator.j) == null || (dVarS0 = commonRecommendViewModel.S0()) == null) {
                return;
            }
            commonRecommendCoordinator.s.c(dVar.f1(), dVar.h1());
            commonRecommendCoordinator.e.e(jSONObject, dVar, dVarS0, commonRecommendCoordinator.a.a());
        }
    }

    public static final void h(CommonRecommendCoordinator commonRecommendCoordinator, String str, JSONObject jSONObject, wx.a aVar) {
        boolean zBooleanValue;
        commonRecommendCoordinator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "481623115")) {
            iSurgeon.surgeon$dispatch("481623115", new Object[]{commonRecommendCoordinator, str, jSONObject, aVar});
            return;
        }
        if (commonRecommendCoordinator.t || !(aVar instanceof com.aliexpress.android.aesearch.common.floor.product.d)) {
            return;
        }
        com.aliexpress.android.aesearch.common.floor.product.d dVar = (com.aliexpress.android.aesearch.common.floor.product.d) aVar;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "949368511")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("949368511", new Object[]{commonRecommendCoordinator, dVar})).booleanValue();
        } else {
            List<? extends List<? extends IAncItemModel>> list = commonRecommendCoordinator.p;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            boolean z = false;
            while (it.hasNext()) {
                List list2 = (List) it.next();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list2) {
                    if (((IAncItemModel) obj) != dVar) {
                        arrayList2.add(obj);
                    }
                }
                if (arrayList2.size() != list2.size()) {
                    z = true;
                }
                if (arrayList2.isEmpty()) {
                    arrayList2 = null;
                }
                if (arrayList2 != null) {
                    arrayList.add(arrayList2);
                }
            }
            commonRecommendCoordinator.p = arrayList;
            zBooleanValue = z;
        }
        if (zBooleanValue) {
            commonRecommendCoordinator.e.d(dVar);
            e eVar = commonRecommendCoordinator.m;
            if (eVar != null) {
                eVar.clear();
            }
            String strH1 = dVar.h1();
            String str2 = strH1.length() > 0 ? strH1 : null;
            if (str2 != null) {
                commonRecommendCoordinator.q.add(str2);
            }
            c cVar = commonRecommendCoordinator.i;
            if (cVar != null) {
                cVar.a(commonRecommendCoordinator.p, false, false);
            }
            commonRecommendCoordinator.d.a(jSONObject, str, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.common.CommonRecommendCoordinator$handleProductFeedback$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m410invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1711775256")) {
                        iSurgeon3.surgeon$dispatch("1711775256", new Object[]{this});
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m410invoke();
                    return kotlin.l.a;
                }
            }, new l<String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.recommend.common.CommonRecommendCoordinator$handleProductFeedback$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public final void invoke(@Nullable String str3) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-2068986301")) {
                        iSurgeon3.surgeon$dispatch("-2068986301", new Object[]{this, str3});
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return kotlin.l.a;
                }
            });
        }
    }

    public static final void i(CommonRecommendCoordinator commonRecommendCoordinator, lz.d dVar) {
        commonRecommendCoordinator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855047736")) {
            iSurgeon.surgeon$dispatch("-855047736", new Object[]{commonRecommendCoordinator, dVar});
            return;
        }
        c cVar = commonRecommendCoordinator.i;
        if (cVar == null) {
            return;
        }
        cVar.e(dVar);
        String strB = dVar.b();
        if (strB != null) {
            if (strB.length() <= 0) {
                strB = null;
            }
            if (strB != null) {
                cVar.f(strB, dVar.d() <= 1);
            }
        }
    }

    public static final void j(CommonRecommendCoordinator commonRecommendCoordinator, String str, int i) {
        commonRecommendCoordinator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-493971911")) {
            iSurgeon.surgeon$dispatch("-493971911", new Object[]{commonRecommendCoordinator, str, Integer.valueOf(i)});
            return;
        }
        py.c cVarB = commonRecommendCoordinator.r.b(i, str);
        if (cVarB != null) {
            commonRecommendCoordinator.l(cVarB);
        }
    }

    public static final String k(CommonRecommendCoordinator commonRecommendCoordinator) {
        Object obj;
        commonRecommendCoordinator.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1009895497")) {
            return (String) iSurgeon.surgeon$dispatch("1009895497", new Object[]{commonRecommendCoordinator});
        }
        ke.e eVar = commonRecommendCoordinator.h;
        if (eVar == null) {
            eVar = null;
        }
        Object obj2 = InitSecurityBridge.BLANK_STRING;
        if (eVar == null) {
            return InitSecurityBridge.BLANK_STRING;
        }
        try {
            String pageSpmUrl = UTAnalytics.getInstance().getDefaultTracker().getPageSpmUrl(eVar.getHostActivity());
            if (pageSpmUrl == null) {
                pageSpmUrl = InitSecurityBridge.BLANK_STRING;
            }
            obj = Result.constructor-impl(pageSpmUrl);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        if (!Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        return (String) obj2;
    }

    @Override // lz.a
    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2110325713")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2110325713", new Object[]{this})).booleanValue();
        }
        if (!this.t) {
            CommonRecommendViewModel commonRecommendViewModel = this.j;
            if (commonRecommendViewModel != null ? commonRecommendViewModel.W0() : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [py.a] */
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
    @Override // lz.a
    public final void b(int i, int i2) {
        ?? arrayList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1199157592")) {
            iSurgeon.surgeon$dispatch("-1199157592", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (this.t || i2 < i) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "87948866")) {
            arrayList = (List) iSurgeon2.surgeon$dispatch("87948866", new Object[]{this});
        } else {
            ArrayList arrayListN = s.n(this.p);
            ArrayList<com.aliexpress.android.aesearch.common.floor.product.d> arrayList2 = new ArrayList();
            for (Object obj : arrayListN) {
                if (obj instanceof com.aliexpress.android.aesearch.common.floor.product.d) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(s.m(arrayList2));
            for (com.aliexpress.android.aesearch.common.floor.product.d dVar : arrayList2) {
                arrayList.add(new py.c(dVar.h1(), dVar.g1()));
            }
        }
        Iterator it = this.r.c(i, i2, arrayList).iterator();
        while (it.hasNext()) {
            l((py.c) it.next());
        }
    }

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
    @Override // lz.a
    public final void c(@NotNull ANCContainerView aNCContainerView) {
        RecyclerView recyclerView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127433059")) {
            iSurgeon.surgeon$dispatch("1127433059", new Object[]{this, aNCContainerView});
            return;
        }
        kotlin.jvm.internal.i.f(aNCContainerView, "container");
        if (this.t || (recyclerView = aNCContainerView.getRecyclerView()) == null) {
            return;
        }
        RecyclerView.ItemDecoration itemDecoration = this.o;
        if (itemDecoration != null) {
            recyclerView.removeItemDecoration(itemDecoration);
        }
        Context context = aNCContainerView.getContext();
        kotlin.jvm.internal.i.e(context, "container.context");
        RecyclerView.ItemDecoration itemDecoration2 = (RecyclerView.ItemDecoration) this.g.invoke(context);
        recyclerView.addItemDecoration(itemDecoration2);
        this.o = itemDecoration2;
    }

    @Override // lz.a
    public final boolean d(@NotNull CommonRecommendRefreshPolicy commonRecommendRefreshPolicy) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1989033091")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1989033091", new Object[]{this, commonRecommendRefreshPolicy})).booleanValue();
        }
        kotlin.jvm.internal.i.f(commonRecommendRefreshPolicy, "policy");
        if (!this.t) {
            this.r.a();
            this.e.b();
            e eVar = this.m;
            if (eVar != null) {
                eVar.clear();
            }
            if (commonRecommendRefreshPolicy == CommonRecommendRefreshPolicy.NETWORK_ONLY) {
                this.s.a();
            }
            CommonRecommendViewModel commonRecommendViewModel = this.j;
            if (commonRecommendViewModel != null) {
                return commonRecommendViewModel.X0(commonRecommendRefreshPolicy);
            }
        }
        return false;
    }

    @Override // lz.a
    @NotNull
    public final lz.d getState() {
        w1<lz.d> w1VarV0;
        lz.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "779403575")) {
            return (lz.d) iSurgeon.surgeon$dispatch("779403575", new Object[]{this});
        }
        if (this.t) {
            return lz.d.f.a();
        }
        CommonRecommendViewModel commonRecommendViewModel = this.j;
        return (commonRecommendViewModel == null || (w1VarV0 = commonRecommendViewModel.V0()) == null || (dVar = (lz.d) w1VarV0.getValue()) == null) ? lz.d.f.a() : dVar;
    }

    public final void l(py.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1279805657")) {
            iSurgeon.surgeon$dispatch("1279805657", new Object[]{this, cVar});
            return;
        }
        this.s.d(cVar.a(), cVar.b());
        c cVar2 = this.i;
        if (cVar2 != null) {
            cVar2.d(cVar.a(), cVar.b());
        }
    }

    public final List<List<IAncItemModel>> m(List<? extends List<? extends IAncItemModel>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1161757495")) {
            return (List) iSurgeon.surgeon$dispatch("-1161757495", new Object[]{this, list});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                IAncItemModel iAncItemModel = (IAncItemModel) obj;
                if (!(iAncItemModel instanceof com.aliexpress.android.aesearch.common.floor.product.d) || !this.q.contains(((com.aliexpress.android.aesearch.common.floor.product.d) iAncItemModel).h1())) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            if (arrayList2 != null) {
                arrayList.add(arrayList2);
            }
        }
        return arrayList;
    }

    public final int n() {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "453478427")) {
            return ((Integer) iSurgeon.surgeon$dispatch("453478427", new Object[]{this})).intValue();
        }
        ArrayList arrayListN = s.n(this.p);
        if (arrayListN.isEmpty()) {
            return 0;
        }
        Iterator it = arrayListN.iterator();
        while (it.hasNext()) {
            if ((((IAncItemModel) it.next()) instanceof com.aliexpress.android.aesearch.common.floor.product.d) && (i = i + 1) < 0) {
                kotlin.collections.r.k();
                throw null;
            }
        }
        return i;
    }

    public final void onCreate(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716749760")) {
            iSurgeon.surgeon$dispatch("-1716749760", new Object[]{this, xVar});
        }
    }

    public final void onDestroy(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "966362662")) {
            iSurgeon.surgeon$dispatch("966362662", new Object[]{this, xVar});
            return;
        }
        if (this.t) {
            return;
        }
        this.t = true;
        f0.b(this.b);
        CommonRecommendViewModel commonRecommendViewModel = this.j;
        if (commonRecommendViewModel != null) {
            commonRecommendViewModel.T0();
        }
        com.aliexpress.android.aesearch.recommend.module.commonwaterfall.ui.a aVar = this.n;
        if (aVar != null) {
            aVar.w();
        }
        this.e.b();
        e eVar = this.m;
        if (eVar != null) {
            eVar.clear();
        }
        this.r.a();
        this.s.a();
        this.q.clear();
        this.p = EmptyList.INSTANCE;
        this.n = null;
        this.o = null;
        this.k = null;
        this.m = null;
        this.l = null;
        this.j = null;
        this.i = null;
        this.h = null;
    }

    public final void onPause(@NotNull x xVar) {
        e eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2119255006")) {
            iSurgeon.surgeon$dispatch("-2119255006", new Object[]{this, xVar});
        } else {
            if (this.t || (eVar = this.m) == null) {
                return;
            }
            eVar.clear();
        }
    }

    public final void onResume(@NotNull x xVar) {
        c cVar;
        ViewGroup viewGroupB;
        e eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1668199601")) {
            iSurgeon.surgeon$dispatch("1668199601", new Object[]{this, xVar});
            return;
        }
        if (this.t) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "494440301")) {
            iSurgeon2.surgeon$dispatch("494440301", new Object[]{this});
            return;
        }
        com.aliexpress.android.aesearch.recommend.module.commonwaterfall.jarvis.a aVarC = this.e.c();
        if (aVarC == null || (cVar = this.i) == null || (viewGroupB = cVar.b(aVarC.b())) == null || (eVar = this.m) == null) {
            return;
        }
        if (aVarC.a().a()) {
            eVar.b(viewGroupB, viewGroupB, aVarC.a(), viewGroupB.getLayoutDirection() == 1);
        } else {
            eVar.a(viewGroupB, viewGroupB, aVarC.a());
        }
    }

    public final void onStart(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828582286")) {
            iSurgeon.surgeon$dispatch("828582286", new Object[]{this, xVar});
        }
    }

    public final void onStop(@NotNull x xVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-469844026")) {
            iSurgeon.surgeon$dispatch("-469844026", new Object[]{this, xVar});
        }
    }
}
