package com.aliexpress.android.aehome.modules.appBar.ui;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.appBar.types.AtmosphereMode;
import com.aliexpress.android.aehome.modules.base.BaseHomeModule;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.placeorder.types.DialogData;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Pair;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.q;
import oi.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import te.g;
import tw.f;
import vv.c;
import vv.e;
import we.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AppBarModule extends BaseHomeModule implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a p = new a();

    @Nullable
    public ImageView c;

    @Nullable
    public View d;

    @Nullable
    public wv.b g;

    @Nullable
    public AppBarLayout h;

    @Nullable
    public com.aliexpress.android.aehome.modules.appBar.ui.a i;

    @Nullable
    public com.aliexpress.android.aehome.modules.appBar.ui.b j;

    @Nullable
    public Boolean m;

    @Nullable
    public FragmentActivity n;

    @Nullable
    public View o;

    @NotNull
    public AtmosphereMode e = AtmosphereMode.FALLBACK;

    @NotNull
    public final AppBarModule$imageLoader$1 f = new q<ImageView, String, kv1.a<? extends l>, l>() { // from class: com.aliexpress.android.aehome.modules.appBar.ui.AppBarModule$imageLoader$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final class a implements h<Object> {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ String a;
            public final /* synthetic */ AppBarModule b;
            public final /* synthetic */ ImageView c;
            public final /* synthetic */ kv1.a<l> d;

            public a(String str, AppBarModule appBarModule, ImageView imageView, kv1.a<l> aVar) {
                this.a = str;
                this.b = appBarModule;
                this.c = imageView;
                this.d = aVar;
            }

            public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1084325258")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-1084325258", new Object[]{this, imageView, obj})).booleanValue();
                }
                f fVar = f.a;
                int i = com.aliexpress.service.utils.a.i(com.aidc.immortal.a.a);
                Context context = this.c.getContext();
                i.e(context, "iv.context");
                int iU = this.b.u(context);
                String str = this.a;
                o40.f fVar2 = new o40.f(str, i, iU);
                fVar2.f = fVar2.f;
                fVar2.g = false;
                l lVar = l.a;
                fVar.e(str, fVar2);
                return false;
            }

            public final boolean b(@Nullable ImageView imageView) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2088951980")) {
                    return ((Boolean) iSurgeon.surgeon$dispatch("-2088951980", new Object[]{this, imageView})).booleanValue();
                }
                this.d.invoke();
                return false;
            }
        }

        {
            super(3);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((ImageView) obj, (String) obj2, (kv1.a<l>) obj3);
            return l.a;
        }

        public final void invoke(@NotNull ImageView imageView, @NotNull String str, @NotNull kv1.a<l> aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-999276736")) {
                iSurgeon.surgeon$dispatch("-999276736", new Object[]{this, imageView, str, aVar});
                return;
            }
            i.f(imageView, "iv");
            i.f(str, DialogData.ActionBtn.ACTION_URL);
            i.f(aVar, "onFail");
            g.n().q(imageView, RequestParams.p().O0(str).t0(new a(str, this.this$0, imageView, aVar)));
        }
    };

    @NotNull
    public final wv.a k = new wv.a();

    @NotNull
    public e l = new e(0);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final boolean a(float f, boolean z) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-138948765")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-138948765", new Object[]{this, Boolean.valueOf(z), Float.valueOf(f)})).booleanValue();
            }
            if (f >= 0.5f) {
                return !z;
            }
            return z;
        }

        @NotNull
        public final Pair<Float, Float> b(int i, int i2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1043612895")) {
                return (Pair) iSurgeon.surgeon$dispatch("-1043612895", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            }
            return i2 <= 0 ? new Pair<>(Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT), Float.valueOf(CommonSearchBar.STYLE_ALPHA_TRANSPARENT)) : new Pair<>(Float.valueOf(-kotlin.ranges.h.b(i, 0, i2)), Float.valueOf(kotlin.ranges.h.a(i / i2, 1.0f)));
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[AtmosphereMode.values().length];
            iArr[AtmosphereMode.VENUE.ordinal()] = 1;
            iArr[AtmosphereMode.MOTION.ordinal()] = 2;
            iArr[AtmosphereMode.STATIC.ordinal()] = 3;
            iArr[AtmosphereMode.FALLBACK.ordinal()] = 4;
            a = iArr;
        }
    }

    public static void q(AppBarModule$bindAtmosphereHeightToAppBar$sync$1 appBarModule$bindAtmosphereHeightToAppBar$sync$1, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1028186020")) {
            iSurgeon.surgeon$dispatch("1028186020", new Object[]{appBarModule$bindAtmosphereHeightToAppBar$sync$1, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
        } else {
            appBarModule$bindAtmosphereHeightToAppBar$sync$1.invoke(Integer.valueOf(i4 - i2));
        }
    }

    public static void r(AppBarModule appBarModule, com.aliexpress.android.aehome.modules.base.c cVar, wv.b bVar, AppBarLayout appBarLayout, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-746286672")) {
            iSurgeon.surgeon$dispatch("-746286672", new Object[]{appBarModule, cVar, bVar, appBarLayout, Integer.valueOf(i)});
            return;
        }
        i.f(appBarModule, "this$0");
        i.f(cVar, "$context");
        bVar.c(-i, appBarModule.v(cVar.d().getActivity()));
    }

    public static final void s(AppBarModule appBarModule, vv.b bVar) {
        appBarModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298060582")) {
            iSurgeon.surgeon$dispatch("298060582", new Object[]{appBarModule, bVar});
            return;
        }
        appBarModule.e = AtmosphereMode.FALLBACK;
        ImageView imageView = appBarModule.c;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        ImageView imageView2 = appBarModule.c;
        if (imageView2 != null) {
            Integer numD = bVar.d();
            imageView2.setBackgroundColor(numD != null ? numD.intValue() : -1);
        }
        wv.b bVar2 = appBarModule.g;
        if (bVar2 != null) {
            bVar2.b(appBarModule);
        }
        appBarModule.k(bVar.c(), "home.page.theme.changed");
    }

    public static final void t(AppBarModule appBarModule, View view, int i) {
        appBarModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2110740560")) {
            iSurgeon.surgeon$dispatch("2110740560", new Object[]{appBarModule, view, Integer.valueOf(i)});
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || layoutParams.height == i) {
            return;
        }
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    @Override // vv.c
    public final void a(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1363297113")) {
            iSurgeon.surgeon$dispatch("1363297113", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        a aVar = p;
        Pair<Float, Float> pairB = aVar.b(i, i2);
        float fFloatValue = ((Number) pairB.component1()).floatValue();
        float fFloatValue2 = ((Number) pairB.component2()).floatValue();
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            StringBuilder sbB = androidx.recyclerview.widget.b.b(i, "onTopOffsetChanged: offset=", i2, ", height=", " → alpha=");
            sbB.append(fFloatValue2);
            String string = sbB.toString();
            StringBuilder sb = new StringBuilder("AppBarAlpha: ");
            StringBuilder sbB2 = androidx.recyclerview.widget.b.b(i, "onTopOffsetChanged: offset=", i2, ", height=", " → alpha=");
            sbB2.append(fFloatValue2);
            sb.append(sbB2.toString());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(string);
            }
        }
        View view = this.o;
        if (view != null) {
            view.setAlpha(1.0f - fFloatValue2);
        }
        if (this.e != AtmosphereMode.MOTION) {
            return;
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setTranslationY(fFloatValue);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setAlpha(fFloatValue2);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-495699486")) {
            iSurgeon2.surgeon$dispatch("-495699486", new Object[]{this, Float.valueOf(fFloatValue2)});
            return;
        }
        boolean zA = aVar.a(fFloatValue2, this.l.d());
        if (Boolean.valueOf(zA).equals(this.m)) {
            return;
        }
        if (eVar.f()) {
            String str = "isDarkMode toggle: " + this.m + " → " + zA + " (alpha=" + fFloatValue2 + ')';
            StringBuilder sb2 = new StringBuilder("AppBarAlpha: ");
            sb2.append("isDarkMode toggle: " + this.m + " → " + zA + " (alpha=" + fFloatValue2 + ')');
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
        this.m = Boolean.valueOf(zA);
        k(e.a(this.l, zA), "home.page.theme.changed");
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1783429926")) {
            iSurgeon3.surgeon$dispatch("1783429926", new Object[]{this, Boolean.valueOf(zA)});
            return;
        }
        FragmentActivity fragmentActivity = this.n;
        if (fragmentActivity == null) {
            return;
        }
        if (!zA) {
            try {
                if (!dh0.f.d()) {
                    d.g(fragmentActivity);
                    return;
                }
            } catch (Throwable th) {
                if (vw.e.a.f()) {
                    System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, new StringBuilder("applyStatusBarMode threw: "), new StringBuilder("AppBarAlpha: ")));
                    return;
                }
                return;
            }
        }
        d.f(fragmentActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.aliexpress.android.aehome.modules.appBar.ui.a, com.google.android.material.appbar.AppBarLayout$c] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.aliexpress.android.aehome.modules.appBar.ui.AppBarModule$bindAtmosphereHeightToAppBar$sync$1, kv1.l] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$OnLayoutChangeListener, com.aliexpress.android.aehome.modules.appBar.ui.b] */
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
    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void g(@NotNull final com.aliexpress.android.aehome.modules.base.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1001031854")) {
            iSurgeon.surgeon$dispatch("1001031854", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "context");
        this.n = cVar.d().getActivity();
        this.o = cVar.e().findViewById(2131363805);
        final wv.b bVar = new wv.b();
        this.g = bVar;
        qw.a aVarF = cVar.f();
        qw.b bVar2 = aVarF instanceof qw.b ? (qw.b) aVarF : null;
        if (bVar2 != null) {
            bVar2.c(bVar);
        }
        bVar.a(this);
        final FrameLayout frameLayout = (FrameLayout) cVar.e().findViewById(2131363783);
        AppBarLayout appBarLayout = (AppBarLayout) cVar.e().findViewById(2131363782);
        this.h = appBarLayout;
        if (frameLayout != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1402909644")) {
                iSurgeon2.surgeon$dispatch("1402909644", new Object[]{this, frameLayout});
            } else {
                Context context = frameLayout.getContext();
                i.e(context, "ctx");
                int iU = u(context);
                ImageView imageView = new ImageView(context);
                imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, iU));
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                View view = new View(context);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, iU));
                view.setBackgroundColor(-1);
                view.setAlpha(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                frameLayout.addView(imageView);
                frameLayout.addView(view);
                this.c = imageView;
                this.d = view;
            }
            if (appBarLayout != 0) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-294887212")) {
                    iSurgeon3.surgeon$dispatch("-294887212", new Object[]{this, frameLayout, appBarLayout});
                } else {
                    final ?? r0 = new kv1.l<Integer, l>() { // from class: com.aliexpress.android.aehome.modules.appBar.ui.AppBarModule$bindAtmosphereHeightToAppBar$sync$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke(((Number) obj).intValue());
                            return l.a;
                        }

                        public final void invoke(int i) {
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "767814444")) {
                                iSurgeon4.surgeon$dispatch("767814444", new Object[]{this, Integer.valueOf(i)});
                                return;
                            }
                            if (i <= 0) {
                                return;
                            }
                            AppBarModule.t(this.this$0, frameLayout, i);
                            AppBarModule appBarModule = this.this$0;
                            ImageView imageView2 = appBarModule.c;
                            if (imageView2 != null) {
                                AppBarModule.t(appBarModule, imageView2, i);
                            }
                            AppBarModule appBarModule2 = this.this$0;
                            View view2 = appBarModule2.d;
                            if (view2 != null) {
                                AppBarModule.t(appBarModule2, view2, i);
                            }
                        }
                    };
                    ?? r1 = new View.OnLayoutChangeListener() { // from class: com.aliexpress.android.aehome.modules.appBar.ui.b
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            AppBarModule.q(r0, view2, i, i2, i3, i4, i5, i6, i7, i8);
                        }
                    };
                    appBarLayout.addOnLayoutChangeListener(r1);
                    this.j = r1;
                    if (appBarLayout.isLaidOut()) {
                        r0.invoke(Integer.valueOf(appBarLayout.getHeight()));
                    }
                }
            }
        }
        if (appBarLayout != 0) {
            ?? r2 = new AppBarLayout.c() { // from class: com.aliexpress.android.aehome.modules.appBar.ui.a
                public final void a(AppBarLayout appBarLayout2, int i) {
                    AppBarModule.r(this.a, cVar, bVar, appBarLayout2, i);
                }
            };
            this.i = r2;
            appBarLayout.addOnOffsetChangedListener((AppBarLayout.c) r2);
        }
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void h() {
        AppBarLayout appBarLayout;
        AppBarLayout appBarLayout2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718124885")) {
            iSurgeon.surgeon$dispatch("-1718124885", new Object[]{this});
            return;
        }
        wv.b bVar = this.g;
        if (bVar != null) {
            bVar.b(this);
        }
        com.aliexpress.android.aehome.modules.appBar.ui.a aVar = this.i;
        if (aVar != null && (appBarLayout2 = this.h) != null) {
            appBarLayout2.removeOnOffsetChangedListener(aVar);
        }
        this.i = null;
        com.aliexpress.android.aehome.modules.appBar.ui.b bVar2 = this.j;
        if (bVar2 != null && (appBarLayout = this.h) != null) {
            appBarLayout.removeOnLayoutChangeListener(bVar2);
        }
        this.j = null;
        this.h = null;
        this.c = null;
        this.d = null;
        this.g = null;
        this.n = null;
        this.o = null;
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void m(@Nullable com.aliexpress.android.aehome.modules.base.b bVar) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "819981172")) {
            iSurgeon.surgeon$dispatch("819981172", new Object[]{this, bVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-800457048")) {
            iSurgeon2.surgeon$dispatch("-800457048", new Object[]{this, bVar});
            return;
        }
        vv.a aVar = bVar instanceof vv.a ? (vv.a) bVar : null;
        if (aVar == null) {
            return;
        }
        final vv.b bVarC = this.k.c(aVar.a());
        ImageView imageView5 = this.c;
        if (imageView5 != null) {
            imageView5.setTranslationY(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        }
        View view = this.d;
        if (view != null) {
            view.setAlpha(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        }
        AtmosphereMode atmosphereModeB = bVarC.b();
        AtmosphereMode atmosphereMode = AtmosphereMode.VENUE;
        if (atmosphereModeB != atmosphereMode && (imageView4 = this.c) != null) {
            imageView4.setBackground(null);
        }
        if ((bVarC.b() == atmosphereMode || bVarC.b() == AtmosphereMode.FALLBACK) && (imageView = this.c) != null) {
            imageView.setImageDrawable(null);
        }
        int i = b.a[bVarC.b().ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                ImageView imageView6 = this.c;
                if (imageView6 != null) {
                    Integer numD = bVarC.d();
                    imageView6.setBackgroundColor(numD != null ? numD.intValue() : -1);
                }
                String strA = bVarC.a();
                if (strA != null && (imageView2 = this.c) != null) {
                    invoke(imageView2, strA, new kv1.a<l>() { // from class: com.aliexpress.android.aehome.modules.appBar.ui.AppBarModule$applyData$2$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m221invoke();
                            return l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m221invoke() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1132620560")) {
                                iSurgeon3.surgeon$dispatch("-1132620560", new Object[]{this});
                            } else {
                                AppBarModule.s(this.this$0, bVarC);
                            }
                        }
                    });
                }
            } else if (i == 4 && (imageView3 = this.c) != null) {
                Integer numD2 = bVarC.d();
                imageView3.setBackgroundColor(numD2 != null ? numD2.intValue() : -1);
            }
        } else {
            Integer numC = bVarC.c().c();
            if (numC != null) {
                int iIntValue = numC.intValue();
                ImageView imageView7 = this.c;
                if (imageView7 != null) {
                    imageView7.setBackgroundColor(iIntValue);
                }
            }
        }
        this.e = bVarC.b();
        this.l = bVarC.c();
        this.m = Boolean.valueOf(bVarC.c().d());
        k(bVarC.c(), "home.page.theme.changed");
    }

    public final int u(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1797625794") ? ((Integer) iSurgeon.surgeon$dispatch("1797625794", new Object[]{this, context})).intValue() : context.getResources().getDimensionPixelSize(2131165946) + context.getResources().getDimensionPixelSize(2131165947) + v(context);
    }

    public final int v(Context context) {
        Activity activity;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1677003077")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1677003077", new Object[]{this, context})).intValue();
        }
        if (context != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "971827612")) {
                activity = (Activity) iSurgeon2.surgeon$dispatch("971827612", new Object[]{this, context});
            } else {
                while (context instanceof ContextWrapper) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                activity = null;
            }
            if (activity != null) {
                return d.b(activity);
            }
        }
        return 0;
    }
}
