package com.aliexpress.android.moduleaidetail.ui.bottombar;

import android.app.Activity;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.android.moduleaidetail.types.bottombar.ButtonType;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment$initBottomBar$helper$1;
import com.aliexpress.android.moduleaidetail.ui.view.BezierAnimatorView;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.android.moduleaisku.types.findsimilar.FindSimilarRouteParams;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.module.push.service.IPushService;
import com.aliexpress.module.push.service.subscribe.NotificationStatusCallback;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.module.shopcart.service.intf.ICartChoiceBar;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.open.rep.OpenWalletVerifyEmailRepository;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AIDetailBottomBarHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final FragmentActivity a;

    @NotNull
    public final View b;

    @NotNull
    public final AIProductDetailViewModel c;

    @NotNull
    public final AIProductDetailFragment$initBottomBar$helper$1 d;

    @NotNull
    public final BottomBarView e;

    @NotNull
    public final w0 f;

    @Nullable
    public final FrameLayout g;

    @Nullable
    public Point h;

    @Nullable
    public com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d i;

    @Nullable
    public f j;

    @NotNull
    public final Handler k;

    @NotNull
    public final androidx.activity.i l;

    @NotNull
    public final t0 m;

    @NotNull
    public final v0 n;

    @NotNull
    public final l o;

    @NotNull
    public final o p;

    /* JADX INFO: renamed from: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public final class AnonymousClass1 extends Lambda implements kv1.a<Map<String, String>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @NotNull
        public final Map<String, String> invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "423419900") ? (Map) iSurgeon.surgeon$dispatch("423419900", new Object[]{this}) : new LinkedHashMap();
        }
    }

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final List<String> a;

        @Nullable
        public final String b;

        public a(@NotNull List<String> list, @Nullable String str) {
            kotlin.jvm.internal.i.f(list, "textList");
            this.a = list;
            this.b = str;
        }

        @Nullable
        public final String a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "282574579") ? (String) iSurgeon.surgeon$dispatch("282574579", new Object[]{this}) : this.b;
        }

        @NotNull
        public final List<String> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2074465901") ? (List) iSurgeon.surgeon$dispatch("-2074465901", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "957251190")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("957251190", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "618798637")) {
                return ((Integer) iSurgeon.surgeon$dispatch("618798637", new Object[]{this})).intValue();
            }
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "721692023")) {
                return (String) iSurgeon.surgeon$dispatch("721692023", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("MergedProgressData(textList=");
            sb.append(this.a);
            sb.append(", bgColor=");
            return aa0.z0.b(sb, this.b, ')');
        }
    }

    public static final class b implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ kv1.a<kotlin.l> a;

        public b(kv1.a<kotlin.l> aVar) {
            this.a = aVar;
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2008783017")) {
                iSurgeon.surgeon$dispatch("2008783017", new Object[]{this});
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-478216092")) {
                iSurgeon.surgeon$dispatch("-478216092", new Object[]{this});
                return;
            }
            try {
                Result.constructor-impl(this.a.invoke());
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public static final class c implements bg0.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ z50.a b;

        public c(z50.a aVar) {
            this.b = aVar;
        }

        public final void onLoginCancel() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "218928352")) {
                iSurgeon.surgeon$dispatch("218928352", new Object[]{this});
            }
        }

        public final void onLoginSuccess() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-129135859")) {
                iSurgeon.surgeon$dispatch("-129135859", new Object[]{this});
            } else {
                AIDetailBottomBarHelper.this.c.J3(this.b);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$tracker$1] */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$addCartLoadingScheduler$2] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$tipsScheduler$2] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$tipsScheduler$3] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$tipsScheduler$4] */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$addCartLoadingScheduler$1] */
    public AIDetailBottomBarHelper(@Nullable FragmentActivity fragmentActivity, @NotNull View view, @NotNull AIProductDetailViewModel aIProductDetailViewModel, @NotNull AIProductDetailFragment$initBottomBar$helper$1 aIProductDetailFragment$initBottomBar$helper$1) {
        kotlin.jvm.internal.i.f(aIProductDetailViewModel, "viewModel");
        this.a = fragmentActivity;
        this.b = view;
        this.c = aIProductDetailViewModel;
        this.d = aIProductDetailFragment$initBottomBar$helper$1;
        View viewFindViewById = view.findViewById(2131366103);
        kotlin.jvm.internal.i.e(viewFindViewById, "rootView.findViewById(R.id.root_bottom_bar)");
        BottomBarView bottomBarView = new BottomBarView(viewFindViewById);
        this.e = bottomBarView;
        w0 w0Var = new w0(new kv1.a<Map<String, ? extends String>>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$tracker$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final Map<String, String> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "296776936") ? (Map) iSurgeon.surgeon$dispatch("296776936", new Object[]{this}) : this.this$0.G();
            }
        });
        bottomBarView.d0(w0Var);
        this.f = w0Var;
        this.g = (FrameLayout) view.findViewById(2131362759);
        Handler handler = new Handler(Looper.getMainLooper());
        this.k = handler;
        this.l = new androidx.activity.i(this, 3);
        this.m = new t0(handler, AIDetailBottomBarHelper$tipsScheduler$1.INSTANCE, new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$tipsScheduler$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1040553199")) {
                    iSurgeon.surgeon$dispatch("-1040553199", new Object[]{this, str});
                } else {
                    this.this$0.e.J(str);
                }
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$tipsScheduler$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m711invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m711invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1403615846")) {
                    iSurgeon.surgeon$dispatch("1403615846", new Object[]{this});
                } else {
                    this.this$0.e.x();
                }
            }
        }, new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$tipsScheduler$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.l.a;
            }

            public final void invoke(boolean z) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "269061039")) {
                    iSurgeon.surgeon$dispatch("269061039", new Object[]{this, Boolean.valueOf(z)});
                } else {
                    this.this$0.e.h0(z);
                }
            }
        });
        a1 a1Var = new a1(handler);
        this.n = new v0(a1Var);
        this.o = new l(a1Var, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$addCartLoadingScheduler$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m698invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m698invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1023521739")) {
                    iSurgeon.surgeon$dispatch("1023521739", new Object[]{this});
                } else {
                    this.this$0.e.G(true);
                }
            }
        }, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$addCartLoadingScheduler$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m699invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m699invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1152604458")) {
                    iSurgeon.surgeon$dispatch("1152604458", new Object[]{this});
                } else {
                    this.this$0.e.G(false);
                }
            }
        });
        this.p = new o(new AIDetailBottomBarHelper$addCartResultHandler$1(this));
    }

    public static final void A(final AIDetailBottomBarHelper aIDetailBottomBarHelper) {
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "538396987")) {
            iSurgeon.surgeon$dispatch("538396987", new Object[]{aIDetailBottomBarHelper});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIDetailBottomBarHelper.c;
        Integer num = (Integer) aIProductDetailViewModel.G2().d();
        if (num == null) {
            num = 1;
        }
        int iIntValue = num.intValue();
        Integer num2 = (Integer) aIProductDetailViewModel.C2().d();
        if (num2 == null) {
            num2 = 0;
        }
        int iIntValue2 = num2.intValue();
        y yVar = y.a;
        if (yVar.b(iIntValue, iIntValue2)) {
            JSONObject jSONObject = (JSONObject) aIProductDetailViewModel.r2().d();
            if (yVar.c(com.aliexpress.android.moduleaisku.util.z.a.s1(jSONObject), aIProductDetailViewModel.X2().n() != null)) {
                aIProductDetailViewModel.j3(0, "from_add_to_shopcart");
                return;
            }
            final int i = iIntValue + 1;
            aIProductDetailViewModel.j4(i);
            BottomBarView bottomBarView = aIDetailBottomBarHelper.e;
            bottomBarView.j0(i, jSONObject);
            bottomBarView.g0();
            aIDetailBottomBarHelper.n.c(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$plusQuantityClick$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m709invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m709invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-173083192")) {
                        iSurgeon2.surgeon$dispatch("-173083192", new Object[]{this});
                    } else {
                        this.this$0.c.j1(i);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$remindMeClick$invoked$1$1] */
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
    public static final void B(final AIDetailBottomBarHelper aIDetailBottomBarHelper, final z50.a aVar) {
        Object obj;
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866403929")) {
            iSurgeon.surgeon$dispatch("866403929", new Object[]{aIDetailBottomBarHelper, aVar});
            return;
        }
        f0.a.a(aIDetailBottomBarHelper.f, "BDG_BottomBar_RemindMe_Click", g0.a.b("remindme"), 8);
        final FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        try {
            obj = Result.constructor-impl(Boolean.valueOf(aIDetailBottomBarHelper.M(fragmentActivity, new kv1.l<Boolean, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$remindMeClick$invoked$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke(((Boolean) obj2).booleanValue());
                    return kotlin.l.a;
                }

                public final void invoke(boolean z) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "429477161")) {
                        iSurgeon2.surgeon$dispatch("429477161", new Object[]{this, Boolean.valueOf(z)});
                    } else if (z) {
                        this.$this_runCatching.Q(fragmentActivity, aVar);
                    }
                }
            })));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null ? bool.booleanValue() : false) {
            return;
        }
        aIDetailBottomBarHelper.Q(fragmentActivity, aVar);
    }

    public static final void C(AIDetailBottomBarHelper aIDetailBottomBarHelper, z50.g gVar) {
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1537972767")) {
            iSurgeon.surgeon$dispatch("1537972767", new Object[]{aIDetailBottomBarHelper, gVar});
            return;
        }
        FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        f0.a.a(aIDetailBottomBarHelper.f, "Button_Ribbon_Click", null, 12);
        String strD = gVar.d();
        if (strD == null || strD.length() == 0) {
            return;
        }
        Nav.d(fragmentActivity).z(strD);
    }

    public static final void D(AIDetailBottomBarHelper aIDetailBottomBarHelper, z50.a aVar) {
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "144357929")) {
            iSurgeon.surgeon$dispatch("144357929", new Object[]{aIDetailBottomBarHelper, aVar});
            return;
        }
        f0.a.a(aIDetailBottomBarHelper.f, "BDG_BottomBar_share_Click", g0.a.b("share"), 8);
        FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIDetailBottomBarHelper.c;
        JSONObject jSONObject = (JSONObject) aIProductDetailViewModel.r2().d();
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("selectSkuPriceCo");
        y50.i iVarN2 = aIProductDetailViewModel.N2();
        com.aliexpress.android.moduleaidetail.ui.toolbar.f.b(com.aliexpress.android.moduleaidetail.ui.toolbar.f.a, fragmentActivity, jSONObject, jSONObject2, iVarN2 != null ? iVarN2.W() : null, null, 16);
    }

    public static void a(AIDetailBottomBarHelper aIDetailBottomBarHelper, c60.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1333546261")) {
            iSurgeon.surgeon$dispatch("1333546261", new Object[]{aIDetailBottomBarHelper, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        if (cVar == null) {
            aIDetailBottomBarHelper.e.W(false);
        }
    }

    public static void b(AIDetailBottomBarHelper aIDetailBottomBarHelper, z50.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-678605687")) {
            iSurgeon.surgeon$dispatch("-678605687", new Object[]{aIDetailBottomBarHelper, hVar});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        Handler handler = aIDetailBottomBarHelper.k;
        androidx.activity.i iVar = aIDetailBottomBarHelper.l;
        handler.removeCallbacks(iVar);
        handler.postDelayed(iVar, 1000L);
        if (hVar == null) {
            return;
        }
        c1 c1VarA = z.a.a(hVar.c(), hVar.a(), hVar.b(), AIDetailBottomBarHelper$observePriceLink$1$action$1.INSTANCE);
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar = aIDetailBottomBarHelper.i;
        if (dVar == null) {
            return;
        }
        if (c1VarA instanceof c1.b) {
            c1.b bVar = (c1.b) c1VarA;
            dVar.j1(bVar.b(), bVar.a());
        } else if (c1VarA instanceof c1.a) {
            dVar.h1(((c1.a) c1VarA).a());
        } else {
            if (!(c1VarA instanceof c1.c)) {
                kotlin.jvm.internal.i.a(c1VarA, c1.d.a);
                return;
            }
            c1.c cVar = (c1.c) c1VarA;
            dVar.i1(cVar.b(), cVar.c());
            aIDetailBottomBarHelper.e.Q(cVar.a());
        }
    }

    public static void c(AIDetailBottomBarHelper aIDetailBottomBarHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1801378427")) {
            iSurgeon.surgeon$dispatch("1801378427", new Object[]{aIDetailBottomBarHelper});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1700729813")) {
            iSurgeon2.surgeon$dispatch("-1700729813", new Object[]{aIDetailBottomBarHelper});
            return;
        }
        FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        Point point = aIDetailBottomBarHelper.h;
        if (point != null) {
            FrameLayout frameLayout = aIDetailBottomBarHelper.g;
            if (frameLayout == null) {
                return;
            }
            Point point2 = new Point(com.aliexpress.service.utils.a.a(fragmentActivity, 30.0f), fragmentActivity.getResources().getDisplayMetrics().heightPixels - (frameLayout.getHeight() / 2));
            BezierAnimatorView bezierAnimatorView = new BezierAnimatorView(fragmentActivity);
            bezierAnimatorView.setStartPosition(point);
            View decorView = fragmentActivity.getWindow().getDecorView();
            kotlin.jvm.internal.i.d(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) decorView).addView(bezierAnimatorView);
            bezierAnimatorView.setEndPosition(point2);
            bezierAnimatorView.startBeizerAnimation();
        }
        aIDetailBottomBarHelper.h = null;
    }

    public static void d(AIDetailBottomBarHelper aIDetailBottomBarHelper, Boolean bool) {
        LiveData<z50.d> liveDataC1;
        z50.d dVar;
        f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1153870088")) {
            iSurgeon.surgeon$dispatch("-1153870088", new Object[]{aIDetailBottomBarHelper, bool});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        aIDetailBottomBarHelper.e.H(kotlin.jvm.internal.i.a(bool, Boolean.TRUE));
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar2 = aIDetailBottomBarHelper.i;
        if (dVar2 == null || (liveDataC1 = dVar2.c1()) == null || (dVar = (z50.d) liveDataC1.d()) == null || (fVar = aIDetailBottomBarHelper.j) == null) {
            return;
        }
        fVar.onChanged(dVar);
    }

    public static void e(AIDetailBottomBarHelper aIDetailBottomBarHelper) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2026047685")) {
            iSurgeon.surgeon$dispatch("2026047685", new Object[]{aIDetailBottomBarHelper});
        } else {
            kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
            aIDetailBottomBarHelper.c.O3();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    public static void f(AIDetailBottomBarHelper aIDetailBottomBarHelper, c60.g gVar) {
        String string;
        JSONObject jSONObject;
        String string2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2027443634")) {
            iSurgeon.surgeon$dispatch("-2027443634", new Object[]{aIDetailBottomBarHelper, gVar});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        boolean z = gVar instanceof c60.g.d;
        BottomBarView bottomBarView = aIDetailBottomBarHelper.e;
        if (!z && !(gVar instanceof c60.g.c)) {
            bottomBarView.f0(null);
            return;
        }
        JSONObject jSONObject2 = (JSONObject) aIDetailBottomBarHelper.c.r2().d();
        if (jSONObject2 == null || (jSONObject = jSONObject2.getJSONObject("i18n")) == null || (string2 = jSONObject.getString("sku_out_of_stock")) == null) {
            string = fragmentActivity.getString(2131890944);
        } else {
            string = string2.length() > 0 ? string2 : null;
            if (string == null) {
                string = fragmentActivity.getString(2131890944);
            }
        }
        bottomBarView.f0(string);
    }

    public static void g(AIDetailBottomBarHelper aIDetailBottomBarHelper, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "341780924")) {
            iSurgeon.surgeon$dispatch("341780924", new Object[]{aIDetailBottomBarHelper, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        p pVar = p.a;
        aIDetailBottomBarHelper.e.U(pVar.a(jSONObject), pVar.g(jSONObject));
    }

    public static void h(AIDetailBottomBarHelper aIDetailBottomBarHelper, Boolean bool) {
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1566833632")) {
            iSurgeon.surgeon$dispatch("-1566833632", new Object[]{aIDetailBottomBarHelper, bool});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        if (bool == null || (dVar = aIDetailBottomBarHelper.i) == null) {
            return;
        }
        dVar.Z0(bool.booleanValue());
    }

    public static void i(AIDetailBottomBarHelper aIDetailBottomBarHelper, androidx.lifecycle.x xVar, com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar) {
        ICartChoiceBar cartChoiceBarImpl;
        f fVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "12583224")) {
            iSurgeon.surgeon$dispatch("12583224", new Object[]{aIDetailBottomBarHelper, xVar, dVar});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-847488672")) {
            iSurgeon2.surgeon$dispatch("-847488672", new Object[]{aIDetailBottomBarHelper, dVar, xVar});
            return;
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar2 = aIDetailBottomBarHelper.i;
        if (dVar2 != null && (fVar = aIDetailBottomBarHelper.j) != null) {
            dVar2.c1().k(fVar);
        }
        aIDetailBottomBarHelper.n.b();
        aIDetailBottomBarHelper.o.b();
        BottomBarView bottomBarView = aIDetailBottomBarHelper.e;
        bottomBarView.z().reset();
        aIDetailBottomBarHelper.i = dVar;
        if (dVar == null) {
            return;
        }
        if (p.a.b((JSONObject) aIDetailBottomBarHelper.c.r2().d())) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon3, "1734436634");
            FrameLayout frameLayout = aIDetailBottomBarHelper.g;
            if (zSupport) {
                iSurgeon3.surgeon$dispatch("1734436634", new Object[]{aIDetailBottomBarHelper, Boolean.TRUE});
            } else if (frameLayout != null) {
                if (frameLayout.getChildCount() == 0) {
                    HashMap mapB = androidx.appcompat.widget.k.b("hostPage", "pdp");
                    mapB.put("uniHostId", String.valueOf(aIDetailBottomBarHelper.hashCode()));
                    IShopCartService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
                    FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
                    View view = (fragmentActivity == null || (cartChoiceBarImpl = serviceInstance.getCartChoiceBarImpl(fragmentActivity, mapB)) == null) ? null : cartChoiceBarImpl.getView();
                    ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                    if (viewGroup != null) {
                        frameLayout.addView(viewGroup);
                        frameLayout.setVisibility(0);
                        bottomBarView.a0(8);
                    } else {
                        aIDetailBottomBarHelper.U();
                    }
                } else {
                    frameLayout.setVisibility(0);
                    bottomBarView.a0(8);
                }
            }
            if (frameLayout != null && frameLayout.getVisibility() == 0) {
                return;
            }
        }
        aIDetailBottomBarHelper.U();
        f fVar2 = new f(aIDetailBottomBarHelper, dVar);
        aIDetailBottomBarHelper.j = fVar2;
        dVar.c1().f(xVar, fVar2);
    }

    public static Object j(AIDetailBottomBarHelper$remindMeClick$invoked$1$1 aIDetailBottomBarHelper$remindMeClick$invoked$1$1, Object obj, Method method, Object[] objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1166343293")) {
            return iSurgeon.surgeon$dispatch("1166343293", new Object[]{aIDetailBottomBarHelper$remindMeClick$invoked$1$1, obj, method, objArr});
        }
        if (kotlin.jvm.internal.i.a(method.getName(), "onStatusGet")) {
            if ((objArr != null ? objArr.length : 0) == 1) {
                Object obj2 = objArr != null ? objArr[0] : null;
                Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                aIDetailBottomBarHelper$remindMeClick$invoked$1$1.invoke(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
            }
        }
        return null;
    }

    public static void k(AIDetailBottomBarHelper aIDetailBottomBarHelper, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958796815")) {
            iSurgeon.surgeon$dispatch("-1958796815", new Object[]{aIDetailBottomBarHelper, str});
        } else {
            kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
            aIDetailBottomBarHelper.V(str);
        }
    }

    public static void l(AIDetailBottomBarHelper aIDetailBottomBarHelper, com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar, z50.d dVar2) {
        z50.d dVar3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1133508709")) {
            iSurgeon.surgeon$dispatch("1133508709", new Object[]{aIDetailBottomBarHelper, dVar, dVar2});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        if (kotlin.jvm.internal.i.a(aIDetailBottomBarHelper.c.p3().d(), Boolean.TRUE) && (dVar3 = (z50.d) dVar.d1().d()) != null) {
            dVar2 = dVar3;
        }
        BottomBarView bottomBarView = aIDetailBottomBarHelper.e;
        bottomBarView.S();
        kotlin.jvm.internal.i.e(dVar2, "effectiveState");
        bottomBarView.c0(dVar2);
    }

    public static void m(AIDetailBottomBarHelper aIDetailBottomBarHelper, com.alibaba.arch.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-800499019")) {
            iSurgeon.surgeon$dispatch("-800499019", new Object[]{aIDetailBottomBarHelper, iVar});
        } else {
            kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
            aIDetailBottomBarHelper.p.e(iVar);
        }
    }

    public static void n(AIDetailBottomBarHelper aIDetailBottomBarHelper, Boolean bool) {
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1051313183")) {
            iSurgeon.surgeon$dispatch("-1051313183", new Object[]{aIDetailBottomBarHelper, bool});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        if (bool == null || (dVar = aIDetailBottomBarHelper.i) == null) {
            return;
        }
        dVar.Y0(bool.booleanValue());
    }

    public static void o(AIDetailBottomBarHelper aIDetailBottomBarHelper, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1851210532")) {
            iSurgeon.surgeon$dispatch("-1851210532", new Object[]{aIDetailBottomBarHelper, jSONObject});
        } else {
            kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
            aIDetailBottomBarHelper.c.O3();
        }
    }

    public static void p(AIDetailBottomBarHelper aIDetailBottomBarHelper, Integer num) {
        FragmentActivity fragmentActivity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1817870707")) {
            iSurgeon.surgeon$dispatch("1817870707", new Object[]{aIDetailBottomBarHelper, num});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        if (num == null || (fragmentActivity = aIDetailBottomBarHelper.a) == null) {
            return;
        }
        ToastUtil.b(fragmentActivity, 0, fragmentActivity.getString(num.intValue()));
        aIDetailBottomBarHelper.c.X2().E().m((Object) null);
    }

    public static void q(AIDetailBottomBarHelper aIDetailBottomBarHelper, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1005595182")) {
            iSurgeon.surgeon$dispatch("-1005595182", new Object[]{aIDetailBottomBarHelper, str});
        } else {
            kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
            aIDetailBottomBarHelper.V(str);
        }
    }

    public static void r(AIDetailBottomBarHelper aIDetailBottomBarHelper, Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179787337")) {
            iSurgeon.surgeon$dispatch("-179787337", new Object[]{aIDetailBottomBarHelper, num});
            return;
        }
        kotlin.jvm.internal.i.f(aIDetailBottomBarHelper, "this$0");
        if (num == null) {
            return;
        }
        aIDetailBottomBarHelper.e.l0(num.intValue());
    }

    public static final void s(final AIDetailBottomBarHelper aIDetailBottomBarHelper) {
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar;
        LiveData<z50.d> liveDataC1;
        final z50.d dVar2;
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1232415962")) {
            iSurgeon.surgeon$dispatch("-1232415962", new Object[]{aIDetailBottomBarHelper});
            return;
        }
        FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null || (dVar = aIDetailBottomBarHelper.i) == null || (liveDataC1 = dVar.c1()) == null || (dVar2 = (z50.d) liveDataC1.d()) == null) {
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIDetailBottomBarHelper.c;
        JSONObject jSONObject = (JSONObject) aIProductDetailViewModel.r2().d();
        boolean zE = aIProductDetailViewModel.X2().e();
        f0.a.a(aIDetailBottomBarHelper.f, "BDG_BottomBar_BuyNow_Click", g0.a.b("buynow"), 8);
        if (r.a.c(dVar2.f())) {
            aIProductDetailViewModel.K3();
        }
        String strB = dVar2.f().b();
        if (strB != null && strB.length() != 0) {
            Nav.d(fragmentActivity).z(strB);
        } else if (p.a.j(jSONObject, zE)) {
            aIDetailBottomBarHelper.I(fragmentActivity, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$buyNowClick$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m701invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m701invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-766516173")) {
                        iSurgeon2.surgeon$dispatch("-766516173", new Object[]{this});
                        return;
                    }
                    AIProductDetailViewModel aIProductDetailViewModel2 = this.this$0.c;
                    z50.a aVarF = dVar2.f();
                    List<String> list = AIProductDetailViewModel.d2;
                    aIProductDetailViewModel2.l3(aVarF, "pdp", null, false);
                }
            });
        } else {
            aIProductDetailViewModel.j3(0, "from_buy_now");
        }
    }

    public static final void t(AIDetailBottomBarHelper aIDetailBottomBarHelper, z50.a aVar) {
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1837060726")) {
            iSurgeon.surgeon$dispatch("1837060726", new Object[]{aIDetailBottomBarHelper, aVar});
            return;
        }
        f0.a.a(aIDetailBottomBarHelper.f, "Page_Detail_Button_BDG_findsimilar_Btn_Click", g0.a.b("findsimilar"), 8);
        FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIDetailBottomBarHelper.c;
        JSONObject jSONObject = (JSONObject) aIProductDetailViewModel.r2().d();
        if (jSONObject == null) {
            return;
        }
        y50.i iVarN2 = aIProductDetailViewModel.N2();
        String strW = iVarN2 != null ? iVarN2.W() : null;
        t70.c cVar = t70.c.a;
        FindSimilarRouteParams findSimilarRouteParamsB = cVar.b(jSONObject, strW, null);
        Nav.d(fragmentActivity).C(cVar.a(findSimilarRouteParamsB)).z(cVar.c(findSimilarRouteParamsB));
    }

    public static final void u(final AIDetailBottomBarHelper aIDetailBottomBarHelper, final z50.a aVar) {
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-270014449")) {
            iSurgeon.surgeon$dispatch("-270014449", new Object[]{aIDetailBottomBarHelper, aVar});
            return;
        }
        FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIDetailBottomBarHelper.c;
        JSONObject jSONObject = (JSONObject) aIProductDetailViewModel.r2().d();
        boolean zE = aIProductDetailViewModel.X2().e();
        f0.a.a(aIDetailBottomBarHelper.f, "BDG_BottomBar_groupbuy_Click", g0.a.b("groupbuy"), 8);
        if (p.a.j(jSONObject, zE)) {
            aIDetailBottomBarHelper.I(fragmentActivity, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$groupBuyClick$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m702invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m702invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "704867978")) {
                        iSurgeon2.surgeon$dispatch("704867978", new Object[]{this});
                        return;
                    }
                    AIProductDetailViewModel aIProductDetailViewModel2 = this.this$0.c;
                    z50.a aVar2 = aVar;
                    List<String> list = AIProductDetailViewModel.d2;
                    aIProductDetailViewModel2.l3(aVar2, "from_group_buy", null, true);
                }
            });
        } else {
            aIProductDetailViewModel.j3(0, "from_group_buy");
        }
    }

    public static final void v(final AIDetailBottomBarHelper aIDetailBottomBarHelper, final z50.a aVar) {
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "117303208")) {
            iSurgeon.surgeon$dispatch("117303208", new Object[]{aIDetailBottomBarHelper, aVar});
            return;
        }
        FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIDetailBottomBarHelper.c;
        JSONObject jSONObject = (JSONObject) aIProductDetailViewModel.r2().d();
        boolean zE = aIProductDetailViewModel.X2().e();
        f0.a.a(aIDetailBottomBarHelper.f, "BDG_BottomBar_solobuy_Click", g0.a.b("solobuy"), 8);
        final String strN = aVar.n("leftBottomSource");
        if (p.a.j(jSONObject, zE)) {
            aIDetailBottomBarHelper.I(fragmentActivity, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$groupBuyNormalClick$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m703invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m703invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-824815215")) {
                        iSurgeon2.surgeon$dispatch("-824815215", new Object[]{this});
                    } else {
                        this.this$0.c.l3(aVar, "from_group_buy", strN, false);
                    }
                }
            });
        } else {
            aIProductDetailViewModel.j3(0, "from_group_buy");
        }
    }

    public static final void w(AIDetailBottomBarHelper aIDetailBottomBarHelper, z50.a aVar) {
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1441431079")) {
            iSurgeon.surgeon$dispatch("1441431079", new Object[]{aIDetailBottomBarHelper, aVar});
            return;
        }
        FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        f0.a.a(aIDetailBottomBarHelper.f, "BDG_BottomBar_skipPage_Click", g0.a.b("skippage"), 8);
        String strB = aVar.b();
        if (strB == null || strB.length() == 0) {
            return;
        }
        Nav.d(fragmentActivity).z(strB);
    }

    public static final void x(AIDetailBottomBarHelper aIDetailBottomBarHelper, z50.a aVar, int i) {
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1722646522")) {
            iSurgeon.surgeon$dispatch("1722646522", new Object[]{aIDetailBottomBarHelper, aVar, Integer.valueOf(i)});
        } else {
            f0.a.a(aIDetailBottomBarHelper.f, "BDG_BottomBar_Ladder_Click", g0.a.b("duojian"), 8);
            aIDetailBottomBarHelper.c.j3(i, "from_add_to_shopcart");
        }
    }

    public static final void y(final AIDetailBottomBarHelper aIDetailBottomBarHelper, z50.a aVar) {
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691716059")) {
            iSurgeon.surgeon$dispatch("-691716059", new Object[]{aIDetailBottomBarHelper, aVar});
            return;
        }
        final FragmentActivity fragmentActivity = aIDetailBottomBarHelper.a;
        if (fragmentActivity == null) {
            return;
        }
        g0 g0Var = g0.a;
        String strA = g0Var.a(aVar.i());
        if (strA != null) {
            String strC = g0Var.c(aVar.i());
            f0.a.a(aIDetailBottomBarHelper.f, strA, strC != null ? g0Var.b(strC) : null, 8);
        }
        if (aVar.i() == ButtonType.Message) {
            aIDetailBottomBarHelper.e.z().b(fragmentActivity);
        }
        r.a aVarB = r.a.b(aVar);
        if (aVarB instanceof r.a.C0062a) {
            Nav.d(fragmentActivity).z(((r.a.C0062a) aVarB).a());
        } else if (kotlin.jvm.internal.i.a(aVarB, r.a.b.a)) {
            aIDetailBottomBarHelper.c.x4(new kv1.l<kv1.a<? extends kotlin.l>, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$leftBtnClickHandler$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((kv1.a<kotlin.l>) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@NotNull kv1.a<kotlin.l> aVar2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1962737606")) {
                        iSurgeon2.surgeon$dispatch("-1962737606", new Object[]{this, aVar2});
                    } else {
                        kotlin.jvm.internal.i.f(aVar2, "retry");
                        this.this$0.I(fragmentActivity, aVar2);
                    }
                }
            });
        }
    }

    public static final void z(final AIDetailBottomBarHelper aIDetailBottomBarHelper) {
        aIDetailBottomBarHelper.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1490266975")) {
            iSurgeon.surgeon$dispatch("1490266975", new Object[]{aIDetailBottomBarHelper});
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = aIDetailBottomBarHelper.c;
        Integer num = (Integer) aIProductDetailViewModel.G2().d();
        if (num == null) {
            num = 1;
        }
        int iIntValue = num.intValue();
        if (y.a.a(iIntValue)) {
            final int i = iIntValue - 1;
            aIProductDetailViewModel.j4(i);
            aIDetailBottomBarHelper.e.j0(i, (JSONObject) aIProductDetailViewModel.r2().d());
            aIDetailBottomBarHelper.n.c(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$minusQuantityClick$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m708invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m708invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "2131694022")) {
                        iSurgeon2.surgeon$dispatch("2131694022", new Object[]{this});
                    } else {
                        this.this$0.c.j1(i);
                    }
                }
            });
        }
    }

    public final void E() {
        LiveData<z50.d> liveDataC1;
        z50.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-330113792")) {
            iSurgeon.surgeon$dispatch("-330113792", new Object[]{this});
            return;
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar2 = this.i;
        if (dVar2 == null || (liveDataC1 = dVar2.c1()) == null || (dVar = (z50.d) liveDataC1.d()) == null) {
            return;
        }
        AIProductDetailViewModel aIProductDetailViewModel = this.c;
        JSONObject jSONObject = (JSONObject) aIProductDetailViewModel.r2().d();
        boolean zE = aIProductDetailViewModel.X2().e();
        p pVar = p.a;
        boolean zJ = pVar.j(jSONObject, zE);
        r rVar = r.a;
        String str = InitSecurityBridge.BLANK_STRING;
        BottomBarView bottomBarView = this.e;
        if (!zJ || bottomBarView.B()) {
            if (bottomBarView.B()) {
                try {
                    Map<String, String> mapG = G();
                    mapG.put("spm-cnt", "a1z65.detail.bottombar.central_region");
                    ke.i.F("Page_Detail", "BottomBar_central_region", mapG);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
            try {
                Pair pair = new Pair("actionName", "EDG_Addtocart_SKU");
                String strF2 = aIProductDetailViewModel.F2();
                if (strF2 == null) {
                    strF2 = InitSecurityBridge.BLANK_STRING;
                }
                ke.i.u("GOPDetailCompClk", kotlin.collections.i0.k(new Pair[]{pair, new Pair("productId", strF2), new Pair("harness_detail", "true")}));
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
            int iA = rVar.a(dVar.b());
            if (iA > 0) {
                aIProductDetailViewModel.j3(iA, "from_add_to_shopcart");
            } else {
                aIProductDetailViewModel.j3(0, com.aliexpress.android.moduleaisku.util.z.a.b0(jSONObject) ? "from_group_buy" : "from_add_to_shopcart");
            }
        } else {
            boolean zE2 = pVar.e(jSONObject);
            FragmentActivity fragmentActivity = this.a;
            if (zE2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-660143321")) {
                    iSurgeon2.surgeon$dispatch("-660143321", new Object[]{this, dVar, jSONObject});
                } else if (aIProductDetailViewModel.C1() && fragmentActivity != null) {
                    if (pVar.f(jSONObject)) {
                        aIProductDetailViewModel.e1(fragmentActivity, dVar.b());
                    } else {
                        aIProductDetailViewModel.c1();
                        fragmentActivity.finish();
                    }
                }
            } else if (pVar.c(jSONObject)) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-380598640")) {
                    iSurgeon3.surgeon$dispatch("-380598640", new Object[]{this});
                } else {
                    aIProductDetailViewModel.f1();
                    b.b.b("finish_activity", SecExceptionCode.SEC_ERROR_LBSRISK, EventCenter.b());
                }
            } else {
                z50.a aVarB = dVar.b();
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1316352198")) {
                    iSurgeon4.surgeon$dispatch("1316352198", new Object[]{this, aVarB});
                } else {
                    int iA2 = rVar.a(aVarB);
                    if (iA2 > 0) {
                        aIProductDetailViewModel.b1(aVarB, iA2, fragmentActivity);
                    } else {
                        aIProductDetailViewModel.a1(fragmentActivity, aVarB);
                    }
                }
            }
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll((Map) invoke());
            String strF3 = aIProductDetailViewModel.F2();
            if (strF3 != null) {
                str = strF3;
            }
            linkedHashMap.put("productId", str);
            linkedHashMap.put("ae_button_type", p.a.i(jSONObject) ? "add_to_cart" : "add_to_cart_continue");
            ke.i.F("Page_Detail", "AddCart", linkedHashMap);
            ke.i.u("addToCart", linkedHashMap);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th3) {
            Result.constructor-impl(kotlin.g.a(th3));
        }
    }

    public final void F(@NotNull r70.c cVar) {
        LiveData<z50.d> liveDataC1;
        z50.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1863952740")) {
            iSurgeon.surgeon$dispatch("-1863952740", new Object[]{this, cVar});
            return;
        }
        kotlin.jvm.internal.i.f(cVar, "result");
        r70.b bVarA = cVar.a();
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "885419613");
        BottomBarView bottomBarView = this.e;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("885419613", new Object[]{this, bVarA});
        } else if (bVarA instanceof r70.b.a) {
            bottomBarView.W(true);
            r70.b.a aVar = (r70.b.a) bVarA;
            int iA = aVar.a();
            AIProductDetailViewModel aIProductDetailViewModel = this.c;
            bottomBarView.j0(iA, (JSONObject) aIProductDetailViewModel.r2().d());
            aIProductDetailViewModel.j4(aVar.a());
        } else if (kotlin.jvm.internal.i.a(bVarA, r70.b.C0190b.a)) {
            bottomBarView.W(false);
            com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar2 = this.i;
            if (dVar2 != null && (liveDataC1 = dVar2.c1()) != null && (dVar = (z50.d) liveDataC1.d()) != null) {
                bottomBarView.D(dVar);
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2084938383")) {
            iSurgeon3.surgeon$dispatch("-2084938383", new Object[]{this, cVar});
            return;
        }
        if (cVar instanceof r70.c.a) {
            r70.c.a aVar2 = (r70.c.a) cVar;
            a aVarN = N(aVar2.d());
            bottomBarView.m0(aVarN.a(), aVarN.b());
            bottomBarView.k0(aVar2.c(), aVar2.b(), aVar2.e());
            if (x50.a.a.b()) {
                ke.i.e("Page_Detail", "Page_Detail_BDG_Service_choicecoudan_exposure", "a1z65.detail.choicecoudan.0", (Map) null);
                return;
            }
            return;
        }
        if (!(cVar instanceof r70.c.C0191c)) {
            if (cVar instanceof r70.c.b) {
                a aVarN2 = N(EmptyList.INSTANCE);
                bottomBarView.m0(aVarN2.a(), aVarN2.b());
                bottomBarView.k0(null, null, null);
                return;
            }
            return;
        }
        String strB = ((r70.c.C0191c) cVar).b();
        if (strB == null || strB.length() == 0) {
            a aVarN3 = N(EmptyList.INSTANCE);
            bottomBarView.m0(aVarN3.a(), aVarN3.b());
        } else {
            a aVarN4 = N(kotlin.collections.q.b(strB));
            bottomBarView.m0(aVarN4.a(), aVarN4.b());
        }
        bottomBarView.k0(null, null, null);
    }

    public final Map<String, String> G() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1823946612") ? (Map) iSurgeon.surgeon$dispatch("-1823946612", new Object[]{this}) : j50.a.g.a(this.c);
    }

    public final void H() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1252919964")) {
            iSurgeon.surgeon$dispatch("-1252919964", new Object[]{this});
            return;
        }
        this.k.removeCallbacks(this.l);
        this.m.b();
        this.n.b();
        this.o.b();
        this.e.z().reset();
    }

    public final void I(Activity activity, kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-44315337")) {
            iSurgeon.surgeon$dispatch("-44315337", new Object[]{this, activity, aVar});
            return;
        }
        if (!j61.a.b().k()) {
            HashMap mapA = android.taobao.windvane.jsbridge.c.a("scene", "detail_buy_now", PhotoPickerActivity.BIZ_CODE, "order");
            mapA.put("source", "Detail");
            bg0.a.c(activity, mapA, new b(aVar));
        } else {
            try {
                Result.constructor-impl(aVar.invoke());
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public final void J() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641178291")) {
            iSurgeon.surgeon$dispatch("641178291", new Object[]{this});
            return;
        }
        try {
            Map<String, String> mapG = G();
            mapG.put("spm-cnt", "a1z65.detail.bottombar.addtocart");
            ke.i.F("Page_Detail", "BDG_BottomBar_AddToCart_Click", mapG);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final void K(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1102423190")) {
            iSurgeon.surgeon$dispatch("1102423190", new Object[]{this, obj});
            return;
        }
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return;
        }
        J();
        Object obj2 = map.get("uniHostId");
        if (kotlin.jvm.internal.i.a(obj2 != null ? obj2.toString() : null, String.valueOf(hashCode()))) {
            E();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$1] */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$10] */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$11] */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$12] */
    /* JADX WARN: Type inference failed for: r3v13, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$13] */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$14] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$2] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$3] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$4] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$5] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$6] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$7] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$8] */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$9] */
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
    public final void L(@NotNull androidx.lifecycle.x xVar, @Nullable String str) {
        final int i = 0;
        int i2 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155950075")) {
            iSurgeon.surgeon$dispatch("155950075", new Object[]{this, xVar, str});
            return;
        }
        BottomBarView bottomBarView = this.e;
        bottomBarView.N();
        bottomBarView.F(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m704invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m704invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1241486787")) {
                    iSurgeon2.surgeon$dispatch("1241486787", new Object[]{this});
                } else {
                    this.this$0.J();
                    this.this$0.E();
                }
            }
        });
        bottomBarView.I(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m705invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m705invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1370569506")) {
                    iSurgeon2.surgeon$dispatch("1370569506", new Object[]{this});
                } else {
                    AIDetailBottomBarHelper.s(this.this$0);
                }
            }
        });
        bottomBarView.R(new kv1.l<z50.a, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((z50.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull z50.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2039414773")) {
                    iSurgeon2.surgeon$dispatch("-2039414773", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "item");
                    AIDetailBottomBarHelper.y(this.this$0, aVar);
                }
            }
        });
        bottomBarView.Z(new kv1.l<z50.g, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((z50.g) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull z50.g gVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1768220531")) {
                    iSurgeon2.surgeon$dispatch("1768220531", new Object[]{this, gVar});
                } else {
                    kotlin.jvm.internal.i.f(gVar, "ribbon");
                    AIDetailBottomBarHelper.C(this.this$0, gVar);
                }
            }
        });
        bottomBarView.X(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m706invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m706invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1757817663")) {
                    iSurgeon2.surgeon$dispatch("1757817663", new Object[]{this});
                } else {
                    AIDetailBottomBarHelper.A(this.this$0);
                }
            }
        });
        bottomBarView.T(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m707invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m707invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1886900382")) {
                    iSurgeon2.surgeon$dispatch("1886900382", new Object[]{this});
                } else {
                    AIDetailBottomBarHelper.z(this.this$0);
                }
            }
        });
        bottomBarView.M(new kv1.l<z50.a, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((z50.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull z50.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1083000079")) {
                    iSurgeon2.surgeon$dispatch("1083000079", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "item");
                    AIDetailBottomBarHelper.v(this.this$0, aVar);
                }
            }
        });
        bottomBarView.L(new kv1.l<z50.a, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((z50.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull z50.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1357621680")) {
                    iSurgeon2.surgeon$dispatch("-1357621680", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "item");
                    AIDetailBottomBarHelper.u(this.this$0, aVar);
                }
            }
        });
        bottomBarView.b0(new kv1.l<z50.a, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$9
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((z50.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull z50.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "496723857")) {
                    iSurgeon2.surgeon$dispatch("496723857", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "item");
                    AIDetailBottomBarHelper.D(this.this$0, aVar);
                }
            }
        });
        bottomBarView.P(new kv1.p<z50.a, Integer, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$10
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((z50.a) obj, ((Number) obj2).intValue());
                return kotlin.l.a;
            }

            public final void invoke(@NotNull z50.a aVar, int i3) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-204042340")) {
                    iSurgeon2.surgeon$dispatch("-204042340", new Object[]{this, aVar, Integer.valueOf(i3)});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "item");
                    AIDetailBottomBarHelper.x(this.this$0, aVar, i3);
                }
            }
        });
        bottomBarView.Y(new kv1.l<z50.a, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$11
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((z50.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull z50.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1570667912")) {
                    iSurgeon2.surgeon$dispatch("1570667912", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "item");
                    AIDetailBottomBarHelper.B(this.this$0, aVar);
                }
            }
        });
        bottomBarView.K(new kv1.l<z50.a, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$12
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((z50.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull z50.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-869953847")) {
                    iSurgeon2.surgeon$dispatch("-869953847", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "item");
                    AIDetailBottomBarHelper.t(this.this$0, aVar);
                }
            }
        });
        bottomBarView.O(new kv1.l<z50.a, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$13
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((z50.a) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull z50.a aVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "984391690")) {
                    iSurgeon2.surgeon$dispatch("984391690", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "item");
                    AIDetailBottomBarHelper.w(this.this$0, aVar);
                }
            }
        });
        bottomBarView.V(new kv1.l<String, kotlin.l>() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper$init$14
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable String str2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "368095947")) {
                    iSurgeon2.surgeon$dispatch("368095947", new Object[]{this, str2});
                } else {
                    this.this$0.m.c(str2);
                }
            }
        });
        AIProductDetailViewModel aIProductDetailViewModel = this.c;
        aIProductDetailViewModel.V1().f(xVar, new e(this, xVar, i));
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1872396232")) {
            iSurgeon2.surgeon$dispatch("1872396232", new Object[]{this, xVar});
        } else {
            aIProductDetailViewModel.Q2().f(xVar, new com.alibaba.global.payment.ui.viewholder2.d(this, 2));
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-845635854")) {
            iSurgeon3.surgeon$dispatch("-845635854", new Object[]{this, xVar});
        } else {
            aIProductDetailViewModel.i3().f(xVar, new com.aliexpress.android.aesearch.category.module.content.b(this, 2));
            aIProductDetailViewModel.K2().f(xVar, new com.aliexpress.android.aesearch.srp.page.i(this, 1));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-1491288031")) {
            iSurgeon4.surgeon$dispatch("-1491288031", new Object[]{this, xVar});
        } else {
            aIProductDetailViewModel.e2().f(xVar, new g(this, 0));
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1396262593")) {
            iSurgeon5.surgeon$dispatch("1396262593", new Object[]{this, xVar});
        } else {
            aIProductDetailViewModel.X2().v().f(xVar, new com.aliexpress.android.aesearch.category.module.content.j(this, i2));
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1500641734")) {
            iSurgeon6.surgeon$dispatch("1500641734", new Object[]{this, xVar});
        } else {
            aIProductDetailViewModel.X2().D().f(xVar, new com.alibaba.global.payment.ui.viewholder2.f(this, 1));
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "465426782")) {
            iSurgeon7.surgeon$dispatch("465426782", new Object[]{this, xVar});
        } else {
            aIProductDetailViewModel.X2().E().f(xVar, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.c
                public final void onChanged(Object obj) {
                    switch (i) {
                        case 0:
                            AIDetailBottomBarHelper.p((AIDetailBottomBarHelper) this, (Integer) obj);
                            break;
                        default:
                            OpenWalletVerifyEmailRepository.g((OpenWalletVerifyEmailRepository.verifyEmailCode.1.1) this, obj);
                            break;
                    }
                }
            });
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "925374292")) {
            iSurgeon8.surgeon$dispatch("925374292", new Object[]{this, xVar});
        } else {
            aIProductDetailViewModel.r2().f(xVar, new com.alibaba.global.payment.ui.fragments.e(this, 1));
        }
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "-571382635")) {
            iSurgeon9.surgeon$dispatch("-571382635", new Object[]{this, xVar});
        } else {
            aIProductDetailViewModel.r2().f(xVar, new com.aliexpress.android.aesearch.category.module.content.g(this, i2));
        }
        ISurgeon iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "-557942013")) {
            iSurgeon10.surgeon$dispatch("-557942013", new Object[]{this, xVar});
        } else {
            aIProductDetailViewModel.H1().f(xVar, new com.alibaba.global.payment.ui.viewholder2.e(this, 1));
        }
        ISurgeon iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "1033482726")) {
            iSurgeon11.surgeon$dispatch("1033482726", new Object[]{this, xVar});
        } else {
            aIProductDetailViewModel.I1().f(xVar, new com.alibaba.aliexpresshd.home.ui.t(this, 2));
            aIProductDetailViewModel.Y1().f(xVar, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.b
                public final void onChanged(Object obj) {
                    switch (i) {
                        case 0:
                            AIDetailBottomBarHelper.k((AIDetailBottomBarHelper) this, (String) obj);
                            break;
                        default:
                            OpenWalletVerifyEmailRepository.h((OpenWalletVerifyEmailRepository.requestEmailCode.1.1) this, obj);
                            break;
                    }
                }
            });
        }
        ISurgeon iSurgeon12 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon12, "-1678239087")) {
            iSurgeon12.surgeon$dispatch("-1678239087", new Object[]{this, xVar});
        } else {
            aIProductDetailViewModel.p3().f(xVar, new androidx.lifecycle.f0() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.d
                public final void onChanged(Object obj) {
                    AIDetailBottomBarHelper.d(this.a, (Boolean) obj);
                }
            });
        }
    }

    public final boolean M(FragmentActivity fragmentActivity, final AIDetailBottomBarHelper$remindMeClick$invoked$1$1 aIDetailBottomBarHelper$remindMeClick$invoked$1$1) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Method method;
        Object obj6;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101196179")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2101196179", new Object[]{this, fragmentActivity, aIDetailBottomBarHelper$remindMeClick$invoked$1$1})).booleanValue();
        }
        try {
            obj = Result.constructor-impl(IPushService.class);
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Class cls = (Class) obj;
        if (cls != null) {
            try {
                obj2 = Result.constructor-impl(com.alibaba.droid.ripper.c.class);
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(kotlin.g.a(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            Class cls2 = (Class) obj2;
            if (cls2 != null) {
                try {
                    obj3 = Result.constructor-impl(cls2.getDeclaredMethod("getServiceInstance", Class.class));
                } catch (Throwable th3) {
                    obj3 = Result.constructor-impl(kotlin.g.a(th3));
                }
                if (Result.isFailure-impl(obj3)) {
                    obj3 = null;
                }
                Method method2 = (Method) obj3;
                if (method2 != null) {
                    try {
                        obj4 = Result.constructor-impl(method2.invoke(null, cls));
                    } catch (Throwable th4) {
                        obj4 = Result.constructor-impl(kotlin.g.a(th4));
                    }
                    Object obj7 = Result.isFailure-impl(obj4) ? null : obj4;
                    if (obj7 != null) {
                        try {
                            obj5 = Result.constructor-impl(NotificationStatusCallback.class);
                        } catch (Throwable th5) {
                            obj5 = Result.constructor-impl(kotlin.g.a(th5));
                        }
                        if (Result.isFailure-impl(obj5)) {
                            obj5 = null;
                        }
                        Class cls3 = (Class) obj5;
                        if (cls3 != null) {
                            Method[] methods = obj7.getClass().getMethods();
                            kotlin.jvm.internal.i.e(methods, "pushService.javaClass.methods");
                            int length = methods.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    method = null;
                                    break;
                                }
                                method = methods[i];
                                if (kotlin.jvm.internal.i.a(method.getName(), "checkNotificationSetting") && method.getParameterTypes().length == 4) {
                                    break;
                                }
                                i++;
                            }
                            if (method != null) {
                                try {
                                    obj6 = Result.constructor-impl(method.invoke(obj7, fragmentActivity, "Detail", null, Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new InvocationHandler() { // from class: com.aliexpress.android.moduleaidetail.ui.bottombar.a
                                        @Override // java.lang.reflect.InvocationHandler
                                        public final Object invoke(Object obj8, Method method3, Object[] objArr) {
                                            return AIDetailBottomBarHelper.j(aIDetailBottomBarHelper$remindMeClick$invoked$1$1, obj8, method3, objArr);
                                        }
                                    })));
                                } catch (Throwable th6) {
                                    obj6 = Result.constructor-impl(kotlin.g.a(th6));
                                }
                                if (Result.exceptionOrNull-impl(obj6) == null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final a N(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1979372413")) {
            return (a) iSurgeon.surgeon$dispatch("-1979372413", new Object[]{this, list});
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar = this.i;
        JSONObject jSONObjectE1 = dVar != null ? dVar.e1() : null;
        String string = jSONObjectE1 != null ? jSONObjectE1.getString("bgColor") : null;
        JSONArray jSONArray = jSONObjectE1 != null ? jSONObjectE1.getJSONArray("floatingStrips") : null;
        if (jSONArray == null || !(!jSONArray.isEmpty())) {
            return new a(list, null);
        }
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(jSONArray));
        for (Object obj : jSONArray) {
            JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
            arrayList.add(jSONObject != null ? jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null);
        }
        Boolean bool = jSONObjectE1 != null ? jSONObjectE1.getBoolean("needMergeCart") : null;
        boolean zBooleanValue = bool == null ? false : bool.booleanValue();
        Boolean bool2 = jSONObjectE1 != null ? jSONObjectE1.getBoolean("highPriority") : null;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        ArrayList arrayList2 = new ArrayList();
        if (!zBooleanValue) {
            arrayList2.addAll(arrayList);
        } else if (zBooleanValue2) {
            arrayList2.addAll(arrayList);
            arrayList2.addAll(list);
        } else {
            arrayList2.addAll(list);
            arrayList2.addAll(arrayList);
        }
        return new a(arrayList2, string);
    }

    public final void O(@Nullable JSONObject jSONObject) {
        LiveData<z50.d> liveDataC1;
        z50.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1571023071")) {
            iSurgeon.surgeon$dispatch("-1571023071", new Object[]{this, jSONObject});
            return;
        }
        com.aliexpress.android.moduleaidetail.viewmodel.bottombar.d dVar2 = this.i;
        if (dVar2 != null && (liveDataC1 = dVar2.c1()) != null && (dVar = (z50.d) liveDataC1.d()) != null) {
            this.e.c0(dVar);
        }
        this.c.A4();
    }

    public final void P() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51948032")) {
            iSurgeon.surgeon$dispatch("-51948032", new Object[]{this});
        } else {
            this.c.O3();
            this.e.C();
        }
    }

    public final void Q(Activity activity, z50.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "439680275")) {
            iSurgeon.surgeon$dispatch("439680275", new Object[]{this, activity, aVar});
        } else if (j61.a.b().k()) {
            this.c.J3(aVar);
        } else {
            bg0.a.b(activity, new c(aVar));
        }
    }

    public final void R() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-994463782")) {
            iSurgeon.surgeon$dispatch("-994463782", new Object[]{this});
        } else {
            this.e.C();
        }
    }

    public final void S() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1508322904")) {
            iSurgeon.surgeon$dispatch("-1508322904", new Object[]{this});
        } else {
            this.e.E();
        }
    }

    public final void T(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-255207152")) {
            iSurgeon.surgeon$dispatch("-255207152", new Object[]{this, obj});
        } else {
            this.h = obj instanceof Point ? (Point) obj : null;
        }
    }

    public final void U() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758436250")) {
            iSurgeon.surgeon$dispatch("1758436250", new Object[]{this});
            return;
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        this.e.a0(0);
    }

    public final void V(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1573639358")) {
            iSurgeon.surgeon$dispatch("1573639358", new Object[]{this, str});
            return;
        }
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null || str == null || str.length() == 0) {
            return;
        }
        ToastUtil.b(fragmentActivity, 0, str);
    }

    public final void W() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "344306056")) {
            iSurgeon.surgeon$dispatch("344306056", new Object[]{this});
        } else {
            E();
        }
    }

    public final void X() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-329756095")) {
            iSurgeon.surgeon$dispatch("-329756095", new Object[]{this});
        } else {
            this.b.postDelayed(new com.alibaba.aliexpresshd.home.ui.y(this, 2), 700L);
        }
    }
}
