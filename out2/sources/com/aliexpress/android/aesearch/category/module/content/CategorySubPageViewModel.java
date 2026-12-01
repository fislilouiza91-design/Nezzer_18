package com.aliexpress.android.aesearch.category.module.content;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.w0;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aesearch.category.page.DefaultCategoryAheTemplateSeam;
import com.aliexpress.android.aesearch.category.types.CategoryFeedDecision;
import com.aliexpress.android.aesearch.category.types.CategoryLoadMoreStatus;
import com.aliexpress.android.aesearch.category.types.CategoryLoadStatus;
import com.aliexpress.android.aesearch.category.usecase.CategoryActionError;
import com.aliexpress.android.aesearch.category.usecase.b0;
import com.aliexpress.android.aesearch.category.usecase.f0;
import com.aliexpress.android.aesearch.category.usecase.g0;
import com.aliexpress.android.aesearch.category.usecase.q;
import com.aliexpress.android.aesearch.category.usecase.q0;
import com.aliexpress.android.aesearch.category.usecase.s0;
import com.aliexpress.android.aesearch.category.usecase.t;
import com.aliexpress.android.aesearch.category.usecase.u0;
import com.aliexpress.android.aesearch.category.usecase.w;
import com.aliexpress.android.aesearch.common.floor.product.repo.CardModalFeedbackRepoImpl;
import com.aliexpress.android.aesearch.common.floor.product.usecase.P4PUseCase;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.i0;
import kotlin.collections.r;
import kotlin.collections.y;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/category/module/content/CategorySubPageViewModel;", "Ley/a;", "<init>", "()V", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CategorySubPageViewModel extends ey.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final t A;

    @NotNull
    public final com.aliexpress.android.aesearch.category.usecase.k B;

    @NotNull
    public final CategorySubPageViewModel$complianceModeProvider$1 C;

    @NotNull
    public final ArrayList D;

    @NotNull
    public final kotlinx.coroutines.sync.b E;

    @NotNull
    public List<? extends wx.a> F;

    @NotNull
    public List<? extends wx.a> G;

    @NotNull
    public final w<IAncItemModel> H;

    @NotNull
    public final P4PUseCase I;

    @NotNull
    public final cy.a J;

    @NotNull
    public final String b = "searchList";

    @NotNull
    public final e0<CategoryLoadStatus> c;

    @NotNull
    public final e0 d;

    @NotNull
    public final e0<CategoryLoadMoreStatus> e;

    @NotNull
    public final e0 f;
    public boolean g;

    @NotNull
    public fx.c h;

    @NotNull
    public final kotlin.e i;

    @NotNull
    public final kotlin.e j;

    @Nullable
    public JSONObject k;
    public int l;

    @NotNull
    public String m;
    public boolean n;

    @NotNull
    public final b0 o;

    @NotNull
    public final dy.e p;

    @NotNull
    public final com.aliexpress.android.aesearch.category.usecase.n q;

    @NotNull
    public final com.aliexpress.android.aesearch.category.usecase.l r;

    @NotNull
    public q s;

    @NotNull
    public final mx.c t;

    @NotNull
    public final g0 u;

    @NotNull
    public f0 v;

    @NotNull
    public com.aliexpress.android.aesearch.category.usecase.c w;

    @NotNull
    public String x;

    @NotNull
    public q0 y;

    @NotNull
    public u0 z;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CategoryFeedDecision.values().length];
            iArr[CategoryFeedDecision.REAL_REQUEST.ordinal()] = 1;
            iArr[CategoryFeedDecision.RENDER_PREFETCH.ordinal()] = 2;
            iArr[CategoryFeedDecision.CACHE_THEN_REFRESH.ordinal()] = 3;
            iArr[CategoryFeedDecision.SKIP_UPDATE.ordinal()] = 4;
            iArr[CategoryFeedDecision.EMPTY_RECOMMEND.ordinal()] = 5;
            a = iArr;
        }
    }

    public CategorySubPageViewModel() {
        e0<CategoryLoadStatus> e0Var = new e0<>(CategoryLoadStatus.LOADED);
        this.c = e0Var;
        this.d = e0Var;
        e0<CategoryLoadMoreStatus> e0Var2 = new e0<>(CategoryLoadMoreStatus.COMPLETE);
        this.e = e0Var2;
        this.f = e0Var2;
        this.h = fx.c.a.a.b();
        this.i = kotlin.f.b(new kv1.a<com.aliexpress.android.aesearch.category.parse.a>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$pageParseUseCase$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final com.aliexpress.android.aesearch.category.parse.a m331invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2048642436") ? (com.aliexpress.android.aesearch.category.parse.a) iSurgeon.surgeon$dispatch("-2048642436", new Object[]{this}) : new com.aliexpress.android.aesearch.category.parse.a(this.this$0.h, 55);
            }
        });
        this.j = kotlin.f.b(new kv1.a<fx.d>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$feedParseUseCase$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final fx.d m328invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1290620258") ? (fx.d) iSurgeon.surgeon$dispatch("-1290620258", new Object[]{this}) : new fx.d(this.this$0.h);
            }
        });
        this.m = InitSecurityBridge.BLANK_STRING;
        this.o = new b0();
        this.p = new dy.e();
        this.q = new com.aliexpress.android.aesearch.category.usecase.n();
        this.r = new com.aliexpress.android.aesearch.category.usecase.l(0);
        this.s = new q(com.aliexpress.android.aesearch.category.usecase.o.a.a);
        this.t = new mx.c(null);
        this.u = new g0();
        this.v = f0.a.a.b();
        this.w = new com.aliexpress.android.aesearch.category.usecase.c(com.aliexpress.android.aesearch.category.usecase.d.a.a.a());
        this.x = InitSecurityBridge.BLANK_STRING;
        this.y = new q0(s0.a.a.b());
        this.z = u0.b.a;
        t tVar = new t();
        tVar.a = i0.e();
        this.A = tVar;
        com.aliexpress.android.aesearch.category.usecase.k kVar = new com.aliexpress.android.aesearch.category.usecase.k();
        kVar.a = i0.e();
        this.B = kVar;
        this.C = CategorySubPageViewModel$complianceModeProvider$1.INSTANCE;
        this.D = new ArrayList();
        this.E = new kotlinx.coroutines.sync.b();
        EmptyList emptyList = EmptyList.INSTANCE;
        this.F = emptyList;
        this.G = emptyList;
        w<IAncItemModel> wVar = new w<>();
        Iterator it = r.g(new String[]{"filterModel", "tab"}).iterator();
        while (it.hasNext()) {
            wVar.a((String) it.next(), new kv1.a<IAncItemModel>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$floorRegistry$1$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final IAncItemModel m329invoke() {
                    ISurgeon iSurgeon = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon, "1822315071") ? (IAncItemModel) iSurgeon.surgeon$dispatch("1822315071", new Object[]{this}) : new dy.b();
                }
            });
        }
        wVar.a("Lv3Recommend", new kv1.a<IAncItemModel>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$floorRegistry$1$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final IAncItemModel m330invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1951102195") ? (IAncItemModel) iSurgeon.surgeon$dispatch("1951102195", new Object[]{this}) : new com.aliexpress.android.aesearch.category.module.content.floor.lv3.c(0);
            }
        });
        this.H = wVar;
        this.I = new P4PUseCase(new ay.c());
        this.J = new cy.a(new CardModalFeedbackRepoImpl());
    }

    public static void N0(CategorySubPageViewModel categorySubPageViewModel, kv1.l lVar, gx.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "351121335")) {
            iSurgeon.surgeon$dispatch("351121335", new Object[]{categorySubPageViewModel, lVar, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(categorySubPageViewModel, "this$0");
        if (!(gVar instanceof gx.g.b)) {
            if (gVar instanceof gx.g.a) {
                categorySubPageViewModel.r1();
            }
        } else {
            gx.g.b bVar = (gx.g.b) gVar;
            categorySubPageViewModel.y.a(bVar.a());
            categorySubPageViewModel.B.a(bVar.a());
            lVar.invoke(bVar.a());
        }
    }

    public static void O0(CategorySubPageViewModel categorySubPageViewModel, kv1.l lVar, kv1.a aVar, kv1.a aVar2, gx.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1388949864")) {
            iSurgeon.surgeon$dispatch("1388949864", new Object[]{categorySubPageViewModel, lVar, aVar, aVar2, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(categorySubPageViewModel, "this$0");
        if (gVar instanceof gx.g.b) {
            gx.g.b bVar = (gx.g.b) gVar;
            categorySubPageViewModel.x = bVar.b();
            categorySubPageViewModel.w.e(categorySubPageViewModel.t1());
            categorySubPageViewModel.y.a(bVar.a());
            categorySubPageViewModel.B.a(bVar.a());
            lVar.invoke(bVar.a());
        } else if (gVar instanceof gx.g.a) {
            com.aliexpress.android.aesearch.category.usecase.c cVar = categorySubPageViewModel.w;
            CategoryActionError categoryActionError = CategoryActionError.NETWORK;
            String strA = ((gx.g.a) gVar).a().a();
            if (strA == null) {
                strA = InitSecurityBridge.BLANK_STRING;
            }
            cVar.b(categoryActionError, strA, InitSecurityBridge.BLANK_STRING);
            categorySubPageViewModel.r1();
            aVar.invoke();
        }
        aVar2.invoke();
    }

    public static void P0(CategorySubPageViewModel categorySubPageViewModel, CategoryFeedFragment$onLoadMore$1 categoryFeedFragment$onLoadMore$1, CategoryFeedFragment$onLoadMore$2 categoryFeedFragment$onLoadMore$2, gx.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1211850820")) {
            iSurgeon.surgeon$dispatch("-1211850820", new Object[]{categorySubPageViewModel, categoryFeedFragment$onLoadMore$1, categoryFeedFragment$onLoadMore$2, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(categorySubPageViewModel, "this$0");
        kotlin.jvm.internal.i.f(categoryFeedFragment$onLoadMore$2, "$onComplianceFailure");
        if (!(gVar instanceof gx.g.b)) {
            if (gVar instanceof gx.g.a) {
                if (((Boolean) categorySubPageViewModel.C.invoke()).booleanValue()) {
                    categoryFeedFragment$onLoadMore$2.invoke();
                    return;
                }
                com.aliexpress.android.aesearch.category.usecase.c cVar = categorySubPageViewModel.w;
                CategoryActionError categoryActionError = CategoryActionError.NETWORK;
                String strA = ((gx.g.a) gVar).a().a();
                if (strA == null) {
                    strA = InitSecurityBridge.BLANK_STRING;
                }
                cVar.b(categoryActionError, strA, InitSecurityBridge.BLANK_STRING);
                categorySubPageViewModel.J1(CategoryLoadMoreStatus.FAILED);
                return;
            }
            return;
        }
        gx.g.b bVar = (gx.g.b) gVar;
        categorySubPageViewModel.x = bVar.b();
        categorySubPageViewModel.y.a(bVar.a());
        categorySubPageViewModel.B.a(bVar.a());
        JSONObject jSONObjectA = bVar.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1953495586")) {
            iSurgeon2.surgeon$dispatch("1953495586", new Object[]{categorySubPageViewModel, jSONObjectA, categoryFeedFragment$onLoadMore$1});
            return;
        }
        fx.g gVarA = categorySubPageViewModel.c1().a(0, jSONObjectA);
        if (gVarA.c().isEmpty()) {
            categorySubPageViewModel.w.b(CategoryActionError.EMPTY, InitSecurityBridge.BLANK_STRING, categorySubPageViewModel.x);
            categorySubPageViewModel.J1(CategoryLoadMoreStatus.FAILED);
        } else {
            categorySubPageViewModel.w.e(categorySubPageViewModel.t1());
            categoryFeedFragment$onLoadMore$1.invoke(jSONObjectA);
            fy.a aVarE = gVarA.e();
            categorySubPageViewModel.J1((aVarE == null || !aVarE.c()) ? CategoryLoadMoreStatus.NO_MORE : CategoryLoadMoreStatus.COMPLETE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$refresh$5] */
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
    public static void x1(final CategorySubPageViewModel categorySubPageViewModel, String str, String str2, JSONObject jSONObject, Map map, kv1.l lVar, kv1.a aVar, final kv1.l lVar2, kv1.a aVar2, kv1.a aVar3, int i) {
        String str3 = str2;
        kv1.a aVar4 = (i & 128) != 0 ? new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$refresh$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m333invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-154417991")) {
                    iSurgeon.surgeon$dispatch("-154417991", new Object[]{this});
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m333invoke();
                return kotlin.l.a;
            }
        } : aVar2;
        final kv1.a aVar5 = (i & 256) != 0 ? new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$refresh$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m334invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-25335272")) {
                    iSurgeon.surgeon$dispatch("-25335272", new Object[]{this});
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m334invoke();
                return kotlin.l.a;
            }
        } : aVar3;
        Map mapE = i0.e();
        categorySubPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-175716670")) {
            iSurgeon.surgeon$dispatch("-175716670", new Object[]{categorySubPageViewModel, str, str3, jSONObject, map, lVar, aVar, lVar2, aVar4, aVar5, mapE});
            return;
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        kotlin.jvm.internal.i.f(str3, "selectedTab");
        kotlin.jvm.internal.i.f(map, "passThrough");
        kotlin.jvm.internal.i.f(aVar4, "onSettled");
        kotlin.jvm.internal.i.f(aVar5, "onConfigRefreshFailed");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2008876499")) {
            str3 = (String) iSurgeon2.surgeon$dispatch("2008876499", new Object[]{categorySubPageViewModel, str3});
        } else if (str3.length() == 0) {
            str3 = categorySubPageViewModel.m;
        }
        hx.m mVar = new hx.m(1534, str3, jSONObject);
        Map<String, String> mapA = categorySubPageViewModel.A.a(i0.m(map, mapE));
        int iA = categorySubPageViewModel.t.a();
        Integer numValueOf = Integer.valueOf(iA);
        if (iA <= 0) {
            numValueOf = null;
        }
        Map<String, String> mapB = categorySubPageViewModel.B.b(0, categorySubPageViewModel.r.a(mVar, mapA, numValueOf != null ? numValueOf.toString() : null));
        categorySubPageViewModel.w.a(categorySubPageViewModel.t1(), "ChangeFromRefresh");
        categorySubPageViewModel.s.c(mapB, new com.alibaba.aliexpress.featuremanager.m(categorySubPageViewModel, lVar, aVar, aVar4));
        categorySubPageViewModel.z.a(str, str3, mapA, mapE, new kv1.l<hx.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$refresh$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((hx.b) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable hx.b bVar) {
                kotlin.l lVar3;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1612385650")) {
                    iSurgeon3.surgeon$dispatch("-1612385650", new Object[]{this, bVar});
                    return;
                }
                if (bVar != null) {
                    lVar2.invoke(bVar);
                    lVar3 = kotlin.l.a;
                } else {
                    lVar3 = null;
                }
                if (lVar3 == null) {
                    CategorySubPageViewModel categorySubPageViewModel2 = this.this$0;
                    kv1.a<kotlin.l> aVar6 = aVar5;
                    categorySubPageViewModel2.r1();
                    aVar6.invoke();
                }
            }
        });
    }

    public final void A1(@NotNull com.aliexpress.android.aesearch.category.page.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1850225684")) {
            iSurgeon.surgeon$dispatch("1850225684", new Object[]{this, eVar});
        } else {
            this.w = new com.aliexpress.android.aesearch.category.usecase.c(eVar);
        }
    }

    public final void B1(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1943061278")) {
            iSurgeon.surgeon$dispatch("-1943061278", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.n = z;
        }
    }

    public final void C1(@NotNull com.aliexpress.android.aesearch.category.page.r rVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058697765")) {
            iSurgeon.surgeon$dispatch("2058697765", new Object[]{this, rVar});
        } else {
            this.z = rVar;
        }
    }

    public final void D1(@NotNull q qVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1080479362")) {
            iSurgeon.surgeon$dispatch("-1080479362", new Object[]{this, qVar});
        } else {
            this.s = qVar;
        }
    }

    public final void E1(@NotNull com.aliexpress.android.aesearch.category.page.n nVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "618529142")) {
            iSurgeon.surgeon$dispatch("618529142", new Object[]{this, nVar});
        } else {
            this.v = nVar;
        }
    }

    public final void F1(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "297183825")) {
            iSurgeon.surgeon$dispatch("297183825", new Object[]{this, jSONObject});
        } else {
            this.k = jSONObject;
        }
    }

    public final void G1(@NotNull com.aliexpress.android.aesearch.category.page.o oVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765850924")) {
            iSurgeon.surgeon$dispatch("-1765850924", new Object[]{this, oVar});
        } else {
            this.y = new q0(oVar);
        }
    }

    public final void H1(@NotNull DefaultCategoryAheTemplateSeam defaultCategoryAheTemplateSeam) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253031850")) {
            iSurgeon.surgeon$dispatch("253031850", new Object[]{this, defaultCategoryAheTemplateSeam});
        } else {
            this.h = defaultCategoryAheTemplateSeam;
        }
    }

    public final void I1(@NotNull Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1761997808")) {
            iSurgeon.surgeon$dispatch("-1761997808", new Object[]{this, map});
        } else {
            this.A.b(map);
        }
    }

    public final void J1(@NotNull CategoryLoadMoreStatus categoryLoadMoreStatus) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "404737041")) {
            iSurgeon.surgeon$dispatch("404737041", new Object[]{this, categoryLoadMoreStatus});
        } else {
            kotlin.jvm.internal.i.f(categoryLoadMoreStatus, INoCaptchaComponent.status);
            this.e.m(categoryLoadMoreStatus);
        }
    }

    @NotNull
    public final List<IAncItemModel> S0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971002155")) {
            return (List) iSurgeon.surgeon$dispatch("-971002155", new Object[]{this, jSONObject});
        }
        List<wx.a> listC = c1().a(this.l, jSONObject).c();
        this.l = listC.size() + this.l;
        ArrayList arrayList = this.D;
        arrayList.addAll(listC);
        return y.i0(arrayList);
    }

    public final void T0(@Nullable JSONObject jSONObject, @NotNull CategoryFeedFragment$appendFeedToSource$1 categoryFeedFragment$appendFeedToSource$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-34692218")) {
            iSurgeon.surgeon$dispatch("-34692218", new Object[]{this, jSONObject, categoryFeedFragment$appendFeedToSource$1});
        } else {
            kotlinx.coroutines.f.a(w0.a(this), kotlinx.coroutines.q0.a, (CoroutineStart) null, new CategorySubPageViewModel$appendFeedAsync$1(this, jSONObject, categoryFeedFragment$appendFeedToSource$1, null), 2);
        }
    }

    public final void U0(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-917535327")) {
            iSurgeon.surgeon$dispatch("-917535327", new Object[]{this, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "selectedTab");
        if (str.length() > 0) {
            this.m = str;
        }
    }

    @NotNull
    public final List<IAncItemModel> V0(@Nullable JSONObject jSONObject) {
        List<IAncItemModel> listJ1;
        Object objJ1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1820220641")) {
            return (List) iSurgeon.surgeon$dispatch("-1820220641", new Object[]{this, jSONObject});
        }
        ArrayList arrayList = this.D;
        arrayList.clear();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "118734458")) {
            listJ1 = (List) iSurgeon2.surgeon$dispatch("118734458", new Object[]{this});
        } else {
            JSONObject jSONObject2 = this.k;
            ISurgeon iSurgeon3 = $surgeonFlag;
            fx.g gVarH = com.aliexpress.android.aesearch.category.parse.a.h(InstrumentAPI.support(iSurgeon3, "252714994") ? (com.aliexpress.android.aesearch.category.parse.a) iSurgeon3.surgeon$dispatch("252714994", new Object[]{this}) : (com.aliexpress.android.aesearch.category.parse.a) this.i.getValue(), jSONObject2);
            this.u.a(gVarH.f());
            List<wx.a> listB = gVarH.b("topStickyHeader");
            List<wx.a> listB2 = gVarH.b("halfStickyHeader");
            List<wx.a> listB3 = gVarH.b("floor");
            JSONObject jSONObjectF = null;
            if (this.n) {
                EmptyList emptyList = EmptyList.INSTANCE;
                this.F = emptyList;
                this.G = emptyList;
                ArrayList arrayListV = y.V(y.V(listB, listB2), listB3);
                if (arrayListV.isEmpty()) {
                    fy.a aVarE = gVarH.e();
                    if (aVarE != null) {
                        objJ1 = arrayListV;
                        jSONObjectF = aVarE.f();
                    }
                    objJ1 = arrayListV;
                    objJ1 = j1(jSONObjectF, gVarH.e());
                }
                objJ1 = arrayListV;
                listJ1 = (List) objJ1;
            } else {
                this.F = listB;
                this.G = listB2;
                if (listB3.isEmpty() && this.F.isEmpty() && this.G.isEmpty()) {
                    fy.a aVarE2 = gVarH.e();
                    listJ1 = j1(aVarE2 != null ? aVarE2.f() : null, gVarH.e());
                } else {
                    listJ1 = listB3;
                }
            }
        }
        arrayList.addAll(listJ1);
        List<wx.a> listC = c1().a(0, jSONObject).c();
        this.l = listC.size();
        arrayList.addAll(listC);
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1135718310")) {
            return (List) iSurgeon4.surgeon$dispatch("1135718310", new Object[]{this});
        }
        return arrayList.isEmpty() ? y.V(arrayList, this.p.a(false)) : y.i0(arrayList);
    }

    public final void W0(@Nullable JSONObject jSONObject, @NotNull CategoryFeedFragment$renderFeed$1 categoryFeedFragment$renderFeed$1, @NotNull CategoryFeedFragment$renderFeed$2 categoryFeedFragment$renderFeed$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2078721609")) {
            iSurgeon.surgeon$dispatch("-2078721609", new Object[]{this, jSONObject, categoryFeedFragment$renderFeed$1, categoryFeedFragment$renderFeed$2});
        } else {
            kotlinx.coroutines.f.a(w0.a(this), kotlinx.coroutines.q0.a, (CoroutineStart) null, new CategorySubPageViewModel$buildFeedAsync$2(this, categoryFeedFragment$renderFeed$1, jSONObject, categoryFeedFragment$renderFeed$2, null), 2);
        }
    }

    public final void X0(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1069397295")) {
            iSurgeon.surgeon$dispatch("1069397295", new Object[]{this, jSONObject});
        } else {
            this.u.b(jSONObject);
        }
    }

    public final void Y0(@Nullable String str, @NotNull JSONObject jSONObject, @NotNull wx.a aVar, @NotNull CategoryFeedFragment$registerDelegates$4.AnonymousClass1 anonymousClass1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2007023443")) {
            iSurgeon.surgeon$dispatch("-2007023443", new Object[]{this, str, jSONObject, aVar, anonymousClass1});
            return;
        }
        ArrayList arrayList = this.D;
        if (arrayList.remove(aVar)) {
            int i = this.l - 1;
            this.l = i >= 0 ? i : 0;
            anonymousClass1.invoke(y.i0(arrayList));
        }
        kotlinx.coroutines.f.a(w0.a(this), kotlinx.coroutines.q0.b, (CoroutineStart) null, new CategorySubPageViewModel$executeFeedback$1(this, str, jSONObject, null), 2);
    }

    @Nullable
    public final JSONObject Z0(@Nullable JSONObject jSONObject) {
        Object obj;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-58421002")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-58421002", new Object[]{this, jSONObject});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2000804507")) {
            jSONObject = (JSONObject) iSurgeon2.surgeon$dispatch("-2000804507", new Object[]{this, jSONObject});
        } else if (jSONObject == null) {
            jSONObject = null;
        } else {
            Object obj2 = jSONObject.get(AHEWrapperView.DATA);
            if (obj2 instanceof JSONObject) {
                jSONObject = (JSONObject) obj2;
            } else if (obj2 instanceof String) {
                try {
                    obj = Result.constructor-impl(JSON.parseObject((String) obj2));
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                jSONObject = (JSONObject) obj;
            }
        }
        if (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("searchPromiseDTO")) == null || jSONObject2.isEmpty()) {
            return null;
        }
        return jSONObject;
    }

    @NotNull
    public final List<wx.a> a1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1381856991") ? (List) iSurgeon.surgeon$dispatch("-1381856991", new Object[]{this}) : this.G;
    }

    @NotNull
    public final List<wx.a> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1265843968") ? (List) iSurgeon.surgeon$dispatch("1265843968", new Object[]{this}) : this.F;
    }

    public final fx.d c1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-959463084") ? (fx.d) iSurgeon.surgeon$dispatch("-959463084", new Object[]{this}) : (fx.d) this.j.getValue();
    }

    @NotNull
    public final LiveData<CategoryLoadMoreStatus> d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-231170431") ? (LiveData) iSurgeon.surgeon$dispatch("-231170431", new Object[]{this}) : this.f;
    }

    @NotNull
    public final LiveData<CategoryLoadStatus> e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-959405482") ? (LiveData) iSurgeon.surgeon$dispatch("-959405482", new Object[]{this}) : this.d;
    }

    public final void f1(@NotNull com.aliexpress.android.aesearch.common.floor.product.d dVar, @NotNull JSONObject jSONObject, @NotNull String str) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623193180")) {
            iSurgeon.surgeon$dispatch("1623193180", new Object[]{this, dVar, jSONObject, str});
            return;
        }
        kotlin.jvm.internal.i.f(str, "did");
        JSONObject jSONObjectC1 = dVar.c1();
        if (jSONObjectC1 == null || (string = jSONObjectC1.getString("clickUrl")) == null) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("p4p");
            string = jSONObject2 != null ? jSONObject2.getString("clickUrl") : null;
        }
        if (string == null || string.length() == 0) {
            return;
        }
        this.I.a(string, str);
    }

    public final void g1(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1605537466")) {
            iSurgeon.surgeon$dispatch("-1605537466", new Object[]{this, str, str2});
        } else {
            kotlin.jvm.internal.i.f(str2, "did");
            this.I.a(str, str2);
        }
    }

    @Override // wx.b
    @NotNull
    public final String getViewTypeId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1601169692") ? (String) iSurgeon.surgeon$dispatch("1601169692", new Object[]{this}) : this.b;
    }

    public final void h1(@Nullable String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2083702016")) {
            iSurgeon.surgeon$dispatch("-2083702016", new Object[]{this, str, str2});
        } else {
            kotlin.jvm.internal.i.f(str2, "did");
            this.I.b(str, str2);
        }
    }

    public final boolean i1(@Nullable JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158100273")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-158100273", new Object[]{this, jSONObject})).booleanValue();
        }
        fy.a aVarE = c1().a(0, jSONObject).e();
        if (aVarE != null) {
            return aVarE.c();
        }
        return false;
    }

    public final List<IAncItemModel> j1(JSONObject jSONObject, fy.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1434460488")) {
            return (List) iSurgeon.surgeon$dispatch("-1434460488", new Object[]{this, jSONObject, aVar});
        }
        List<hx.e> listA = this.o.a(jSONObject).a();
        ArrayList arrayList = new ArrayList();
        for (hx.e eVar : listA) {
            IAncItemModel iAncItemModelB = this.H.b(eVar.b());
            if (iAncItemModelB != null) {
                boolean z = iAncItemModelB instanceof wx.a;
                wx.a aVar2 = z ? (wx.a) iAncItemModelB : null;
                if (aVar2 != null) {
                    aVar2.F0(aVar);
                }
                wx.a aVar3 = z ? (wx.a) iAncItemModelB : null;
                if (aVar3 != null) {
                    aVar3.C(eVar.a());
                }
            } else {
                iAncItemModelB = null;
            }
            if (iAncItemModelB != null) {
                arrayList.add(iAncItemModelB);
            }
        }
        return arrayList;
    }

    public final void m1(@NotNull hx.b bVar, @NotNull Map<String, String> map, @NotNull final kv1.l<? super JSONObject, kotlin.l> lVar, @NotNull kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1603532530")) {
            iSurgeon.surgeon$dispatch("-1603532530", new Object[]{this, bVar, map, lVar, aVar});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, ManifestProperty.FetchType.CONFIG);
        kotlin.jvm.internal.i.f(map, "passThrough");
        U0(bVar.j());
        int i = a.a[this.q.a(bVar).ordinal()];
        com.aliexpress.android.aesearch.category.usecase.k kVar = this.B;
        if (i == 1) {
            s1();
            bVar.p(false);
            hx.m mVar = new hx.m(1534, bVar.j(), bVar.m());
            Map<String, String> mapA = this.A.a(map);
            int iA = this.t.a();
            Integer numValueOf = Integer.valueOf(iA);
            if (iA <= 0) {
                numValueOf = null;
            }
            this.s.c(kVar.b(0, this.r.a(mVar, mapA, numValueOf != null ? numValueOf.toString() : null)), new gx.h(lVar, this) { // from class: com.aliexpress.android.aesearch.category.module.content.p
                public final /* synthetic */ CategorySubPageViewModel a;
                public final /* synthetic */ FunctionReferenceImpl b;

                {
                    this.a = this;
                    this.b = (FunctionReferenceImpl) lVar;
                }

                @Override // gx.h
                public final void c(gx.g gVar) {
                    CategorySubPageViewModel.N0(this.a, this.b, gVar);
                }
            });
            return;
        }
        if (i == 2) {
            kVar.a(bVar.h());
            lVar.invoke(bVar.h());
        } else if (i == 3) {
            lVar.invoke(bVar.h());
        } else if (i == 4) {
            s1();
        } else {
            if (i != 5) {
                return;
            }
            aVar.invoke();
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
    public final void n1(@NotNull String str, @Nullable JSONObject jSONObject, @NotNull Map map, boolean z, @NotNull CategoryFeedFragment$onLoadMore$1 categoryFeedFragment$onLoadMore$1, @NotNull CategoryFeedFragment$onLoadMore$2 categoryFeedFragment$onLoadMore$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1093586503")) {
            iSurgeon.surgeon$dispatch("1093586503", new Object[]{this, str, jSONObject, map, Boolean.valueOf(z), categoryFeedFragment$onLoadMore$1, categoryFeedFragment$onLoadMore$2});
            return;
        }
        kotlin.jvm.internal.i.f(str, "selectedTab");
        kotlin.jvm.internal.i.f(map, "passThrough");
        kotlin.jvm.internal.i.f(categoryFeedFragment$onLoadMore$2, "onComplianceFailure");
        J1(CategoryLoadMoreStatus.LOADING);
        this.w.a(t1(), "ChangeFromNextPage");
        this.w.d(t1());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2008876499")) {
            str = (String) iSurgeon2.surgeon$dispatch("2008876499", new Object[]{this, str});
        } else if (str.length() == 0) {
            str = this.m;
        }
        Map<String, String> mapB = this.B.b(this.l, this.r.a(new hx.m(1534, str, jSONObject), this.A.a(map), null));
        o oVar = new o(this, categoryFeedFragment$onLoadMore$1, categoryFeedFragment$onLoadMore$2);
        if (z) {
            this.s.c(mapB, oVar);
        } else {
            this.s.d(mapB, oVar);
        }
    }

    public final void o1(@NotNull hx.b bVar, @NotNull Map map, @NotNull CategoryFeedFragment$observeAll$1$3$1 categoryFeedFragment$observeAll$1$3$1, @NotNull CategoryFeedFragment$observeAll$1$3$2 categoryFeedFragment$observeAll$1$3$2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2027861648")) {
            iSurgeon.surgeon$dispatch("2027861648", new Object[]{this, bVar, map, categoryFeedFragment$observeAll$1$3$1, categoryFeedFragment$observeAll$1$3$2});
            return;
        }
        kotlin.jvm.internal.i.f(bVar, ManifestProperty.FetchType.CONFIG);
        kotlin.jvm.internal.i.f(map, "passThrough");
        int i = a.a[this.q.a(bVar).ordinal()];
        if (i == 4 || i == 5) {
            categoryFeedFragment$observeAll$1$3$2.invoke();
        } else {
            m1(bVar, map, categoryFeedFragment$observeAll$1$3$1, categoryFeedFragment$observeAll$1$3$2);
        }
    }

    public final void p1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127780925")) {
            iSurgeon.surgeon$dispatch("-1127780925", new Object[]{this});
        } else {
            this.c.m(CategoryLoadStatus.LOADED);
            this.g = true;
        }
    }

    public final void q1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619818969")) {
            iSurgeon.surgeon$dispatch("-1619818969", new Object[]{this});
        } else {
            this.g = false;
            this.c.m(CategoryLoadStatus.ERROR);
        }
    }

    public final void r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "136670822")) {
            iSurgeon.surgeon$dispatch("136670822", new Object[]{this});
        } else {
            if (this.g) {
                return;
            }
            this.c.m(CategoryLoadStatus.ERROR);
        }
    }

    public final void s1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1208965797")) {
            iSurgeon.surgeon$dispatch("1208965797", new Object[]{this});
        } else {
            this.c.m(CategoryLoadStatus.LOADING);
        }
    }

    public final long t1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "563485458") ? ((Long) iSurgeon.surgeon$dispatch("563485458", new Object[]{this})).longValue() : System.currentTimeMillis();
    }

    public final void u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "721286820")) {
            iSurgeon.surgeon$dispatch("721286820", new Object[]{this});
        } else {
            this.w.c(t1(), this.x);
        }
    }

    public final void v1(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-528701589")) {
            iSurgeon.surgeon$dispatch("-528701589", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        JSONObject jSONObjectC = this.u.c(i);
        if (jSONObjectC != null) {
            this.v.a(jSONObjectC);
        }
    }

    public final void y1(@Nullable JSONObject jSONObject, @NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1134018449")) {
            iSurgeon.surgeon$dispatch("-1134018449", new Object[]{this, jSONObject, str, str2});
        } else {
            kotlin.jvm.internal.i.f(str2, InitSecurityBridge.ARGS_UTDID);
            this.I.c(jSONObject, str, str2);
        }
    }

    public final void z1(@NotNull String str, @NotNull String str2, boolean z, @NotNull final CategoryFeedFragment.AnonymousClass1 anonymousClass1) {
        hx.b bVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1671203432")) {
            iSurgeon.surgeon$dispatch("-1671203432", new Object[]{this, str, str2, Boolean.valueOf(z), anonymousClass1});
            return;
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        U0(str2);
        if (!z && (bVarC = this.z.c(str, str2)) != null) {
            anonymousClass1.invoke(bVarC);
            this.c.m(CategoryLoadStatus.LOADED);
        }
        this.z.b(str, str2, new kv1.l<hx.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategorySubPageViewModel$requestTabConfig$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((hx.b) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable hx.b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2126691331")) {
                    iSurgeon2.surgeon$dispatch("2126691331", new Object[]{this, bVar});
                    return;
                }
                anonymousClass1.invoke(bVar);
                if (bVar != null) {
                    this.c.m(CategoryLoadStatus.LOADED);
                }
            }
        });
    }
}
