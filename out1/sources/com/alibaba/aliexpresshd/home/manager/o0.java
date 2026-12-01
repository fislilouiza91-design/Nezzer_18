package com.alibaba.aliexpresshd.home.manager;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieDrawable;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.manager.lottie.LottieMenuManager;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.countdown.RichFloorCountDownView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public final class o0 extends DefaultBottomBarDecorator {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public RichFloorCountDownView J;

    @Nullable
    public FrameLayout K;

    @Nullable
    public View L;

    @Nullable
    public RemoteImageView M;

    @Nullable
    public RemoteImageView N;

    @Nullable
    public RemoteImageView O;
    public LayoutInflater P;
    public boolean Q;

    @Nullable
    public m0 R;

    @Nullable
    public String S;

    @Nullable
    public String T;

    @Nullable
    public String V;

    @Nullable
    public com.alibaba.aliexpresshd.home.manager.lottie.d W;

    public static void u0(BottomNavigationView bottomNavigationView, o0 o0Var, int i10) {
        IDMComponent data;
        JSONObject fields;
        IDMComponent data2;
        JSONObject fields2;
        IDMComponent data3;
        JSONObject fields3;
        IDMComponent data4;
        JSONObject fields4;
        ViewGroup viewGroup;
        IDMComponent data5;
        JSONObject fields5;
        String string;
        JSONObject jSONObject;
        Boolean bool;
        View viewFindViewById;
        IDMComponent data6;
        JSONObject fields6;
        int i11 = 1;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1170875251")) {
            iSurgeon.surgeon$dispatch("1170875251", new Object[]{bottomNavigationView, o0Var, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(o0Var, "this$0");
        NavigationBarItemView navigationBarItemViewFindItemView = bottomNavigationView.findItemView(2131365183);
        if (navigationBarItemViewFindItemView == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1871602375")) {
            iSurgeon2.surgeon$dispatch("1871602375", new Object[]{o0Var, navigationBarItemViewFindItemView});
        } else {
            navigationBarItemViewFindItemView.setShifting(false);
            navigationBarItemViewFindItemView.setLabelVisibilityMode(1);
            BottomNavigationView bottomNavigationViewW = o0Var.w();
            if (bottomNavigationViewW != null) {
                bottomNavigationViewW.setLabelVisibilityMode(1);
            }
            BottomNavigationView bottomNavigationViewW2 = o0Var.w();
            if (bottomNavigationViewW2 != null) {
                bottomNavigationViewW2.setItemHorizontalTranslationEnabled(false);
            }
            navigationBarItemViewFindItemView.setIconVisibility(8);
            navigationBarItemViewFindItemView.setLargeLabelTextSize(0, 0.0f);
            navigationBarItemViewFindItemView.setSmallLabelTextSize(0, 0.0f);
            navigationBarItemViewFindItemView.setLargeLabelVisibility(8);
            navigationBarItemViewFindItemView.setSmallLabelVisibility(8);
        }
        LayoutInflater layoutInflater = o0Var.P;
        if (i10 == 2131365183) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-898621360")) {
                iSurgeon3.surgeon$dispatch("-898621360", new Object[]{o0Var, navigationBarItemViewFindItemView});
                return;
            }
            if (o0Var.L == null) {
                View viewInflate = layoutInflater.inflate(2131559052, (ViewGroup) null);
                if (viewInflate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                }
                o0Var.L = viewInflate;
                o0Var.O = (RemoteImageView) viewInflate.findViewById(2131364018);
                FrameLayout frameLayoutX = o0Var.x();
                if (frameLayoutX != null) {
                    frameLayoutX.removeAllViews();
                }
            }
            com.aliexpress.android.home.base.vm.b bVarT = o0Var.t();
            String string2 = (bVarT == null || (data6 = bVarT.getData()) == null || (fields6 = data6.getFields()) == null) ? null : fields6.getString(ProductTag.TAG_IMAGE);
            RemoteImageView remoteImageView = o0Var.O;
            if (remoteImageView != null) {
                remoteImageView.load(string2);
            }
            View view = o0Var.L;
            ViewParent parent = view == null ? null : view.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(o0Var.L);
            }
            FrameLayout frameLayout = o0Var.K;
            ViewParent parent2 = frameLayout == null ? null : frameLayout.getParent();
            viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup != null) {
                viewGroup.removeView(o0Var.K);
            }
            FrameLayout frameLayoutX2 = o0Var.x();
            if (frameLayoutX2 == null) {
                return;
            }
            frameLayoutX2.addView(o0Var.L);
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1585020393")) {
            iSurgeon4.surgeon$dispatch("1585020393", new Object[]{o0Var, navigationBarItemViewFindItemView});
            return;
        }
        if (o0Var.K == null) {
            FrameLayout frameLayoutX3 = o0Var.x();
            if (frameLayoutX3 != null) {
                frameLayoutX3.removeAllViews();
            }
            View viewInflate2 = layoutInflater.inflate(2131559049, (ViewGroup) null);
            if (viewInflate2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout");
            }
            FrameLayout frameLayout2 = (FrameLayout) viewInflate2;
            o0Var.K = frameLayout2;
            RemoteImageView remoteImageView2 = (RemoteImageView) frameLayout2.findViewById(2131364019);
            o0Var.M = remoteImageView2;
            if (remoteImageView2 != null) {
                remoteImageView2.setImageLoadListener(new n0(o0Var));
            }
            FrameLayout frameLayout3 = o0Var.K;
            o0Var.N = frameLayout3 == null ? null : (RemoteImageView) frameLayout3.findViewById(2131363681);
            FrameLayout frameLayout4 = o0Var.K;
            RichFloorCountDownView richFloorCountDownView = frameLayout4 == null ? null : (RichFloorCountDownView) frameLayout4.findViewById(2131362762);
            o0Var.J = richFloorCountDownView;
            if (richFloorCountDownView != null) {
                a aVar = new a();
                aVar.f15521m = ":";
                aVar.f15522n = 0.0f;
                richFloorCountDownView.setCountDownViewBehavior(0, aVar);
            }
            FrameLayout frameLayout5 = o0Var.K;
            ViewGroup.LayoutParams layoutParams = (frameLayout5 == null || (viewFindViewById = frameLayout5.findViewById(2131366910)) == null) ? null : viewFindViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = com.aliexpress.service.utils.a.i(com.aidc.immortal.a.f6247a);
            }
        }
        com.aliexpress.android.home.base.vm.b bVarT2 = o0Var.t();
        Object obj = (bVarT2 == null || (data = bVarT2.getData()) == null || (fields = data.getFields()) == null) ? null : fields.get("items");
        JSONArray jSONArray = obj instanceof JSONArray ? (JSONArray) obj : null;
        Object objI = jSONArray == null ? null : kotlin.collections.y.I(jSONArray);
        JSONObject jSONObject2 = objI instanceof JSONObject ? (JSONObject) objI : null;
        if (jSONObject2 != null && (jSONObject = jSONObject2.getJSONObject("content")) != null && (bool = jSONObject.getBoolean("isShow")) != null) {
            zBooleanValue = bool.booleanValue();
        }
        o0Var.Q = zBooleanValue;
        com.aliexpress.android.home.base.vm.b bVarT3 = o0Var.t();
        o0Var.S = (bVarT3 == null || (data2 = bVarT3.getData()) == null || (fields2 = data2.getFields()) == null) ? null : fields2.getString(ProductTag.TAG_IMAGE);
        com.aliexpress.android.home.base.vm.b bVarT4 = o0Var.t();
        if (bVarT4 != null && (data5 = bVarT4.getData()) != null && (fields5 = data5.getFields()) != null && (string = fields5.getString("showDays")) != null) {
            i11 = Integer.parseInt(string);
        }
        o0Var.j0(i11);
        com.aliexpress.android.home.base.vm.b bVarT5 = o0Var.t();
        o0Var.T = (bVarT5 == null || (data3 = bVarT5.getData()) == null || (fields3 = data3.getFields()) == null) ? null : fields3.getString("imageWithTimer");
        com.aliexpress.android.home.base.vm.b bVarT6 = o0Var.t();
        o0Var.V = (bVarT6 == null || (data4 = bVarT6.getData()) == null || (fields4 = data4.getFields()) == null) ? null : fields4.getString("gifImage");
        o0Var.x0();
        View view2 = o0Var.L;
        ViewParent parent3 = view2 == null ? null : view2.getParent();
        ViewGroup viewGroup3 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
        if (viewGroup3 != null) {
            viewGroup3.removeView(o0Var.L);
        }
        FrameLayout frameLayout6 = o0Var.K;
        ViewParent parent4 = frameLayout6 == null ? null : frameLayout6.getParent();
        viewGroup = parent4 instanceof ViewGroup ? (ViewGroup) parent4 : null;
        if (viewGroup != null) {
            viewGroup.removeView(o0Var.K);
        }
        FrameLayout frameLayoutX4 = o0Var.x();
        if (frameLayoutX4 == null) {
            return;
        }
        frameLayoutX4.addView(o0Var.K);
    }

    public static void v0(o0 o0Var, com.aliexpress.android.home.base.vm.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440289800")) {
            iSurgeon.surgeon$dispatch("-440289800", new Object[]{o0Var, bVar});
            return;
        }
        o40.h hVar = o40.h.a;
        if (hVar.c()) {
            System.out.println((Object) "ChoiceTabLog: refreshTabLiveData");
            if (hVar.d()) {
                hVar.a().add("refreshTabLiveData");
            }
        }
        if (bVar == null || !dq0.g.a.u()) {
            return;
        }
        o0Var.a0(bVar);
        if (o0Var.q() != -1) {
            o0Var.b(o0Var.q());
        }
    }

    public final void A0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-884849532")) {
            iSurgeon.surgeon$dispatch("-884849532", new Object[]{this});
            return;
        }
        RemoteImageView remoteImageView = this.M;
        if (remoteImageView != null) {
            remoteImageView.setImageDrawable(ContextCompat.c.b(r(), 2131232227));
        }
        RichFloorCountDownView richFloorCountDownView = this.J;
        if (richFloorCountDownView != null) {
            richFloorCountDownView.setVisibility(0);
        }
        RichFloorCountDownView richFloorCountDownView2 = this.J;
        if (richFloorCountDownView2 == null) {
            return;
        }
        richFloorCountDownView2.startCountDown(s());
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2115585930")) {
            iSurgeon.surgeon$dispatch("2115585930", new Object[]{this});
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void b(final int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "683196453")) {
            iSurgeon.surgeon$dispatch("683196453", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        Z(i10);
        final BottomNavigationView bottomNavigationViewW = w();
        if (bottomNavigationViewW == null) {
            return;
        }
        bottomNavigationViewW.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.manager.l0
            @Override // java.lang.Runnable
            public final void run() {
                o0.u0(bottomNavigationViewW, this, i10);
            }
        }, 10L);
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742657419")) {
            iSurgeon.surgeon$dispatch("-742657419", new Object[]{this});
        } else {
            x0();
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.d0
    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1562640092")) {
            iSurgeon.surgeon$dispatch("1562640092", new Object[]{this});
            return;
        }
        BottomNavigationView bottomNavigationViewW = w();
        if (bottomNavigationViewW != null) {
            bottomNavigationViewW.setLabelVisibilityMode(1);
        }
        BottomNavigationView bottomNavigationViewW2 = w();
        if (bottomNavigationViewW2 != null) {
            bottomNavigationViewW2.setItemIconTintList(ContextCompat.c(r(), 2131100987));
        }
        BottomNavigationView bottomNavigationViewW3 = w();
        if (bottomNavigationViewW3 != null) {
            bottomNavigationViewW3.setItemTextColor(ContextCompat.c(r(), 2131100987));
        }
        if (!L()) {
            DefaultBottomBarDecorator.I.b(2131623954, w());
        }
        S(2131623954);
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void e(int i10, @NotNull MenuItem menuItem) {
        LottieMenuManager lottieMenuManagerU;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1192991783")) {
            iSurgeon.surgeon$dispatch("1192991783", new Object[]{this, menuItem, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(menuItem, "item");
        super.e(i10, menuItem);
        M();
        if (u() == null) {
            t0(menuItem.getItemId(), i10);
            return;
        }
        if (menuItem.getIcon() instanceof LottieDrawable) {
            LottieMenuManager lottieMenuManagerU2 = u();
            if (lottieMenuManagerU2 == null) {
                return;
            }
            lottieMenuManagerU2.a(menuItem);
            return;
        }
        if (menuItem.getItemId() != 2131365184 || (lottieMenuManagerU = u()) == null) {
            return;
        }
        lottieMenuManagerU.e(menuItem);
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-71729617") ? ((Boolean) iSurgeon.surgeon$dispatch("-71729617", new Object[]{this})).booleanValue() : this.Q;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008b  */
    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void g() {
        BottomNavigationView bottomNavigationViewW;
        LottieMenuManager lottieMenuManager;
        LottieMenuManager lottieMenuManagerU;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1426929321")) {
            iSurgeon.surgeon$dispatch("1426929321", new Object[]{this});
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TabBarDecoratorDelegate.f8187n.b()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1621268205")) {
                lottieMenuManagerU = (LottieMenuManager) iSurgeon2.surgeon$dispatch("1621268205", new Object[]{this});
            } else {
                com.alibaba.aliexpresshd.home.manager.lottie.d.b eVar = com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f6247a) ? new com.alibaba.aliexpresshd.home.manager.lottie.e() : new com.alibaba.aliexpresshd.home.manager.lottie.f();
                com.alibaba.aliexpresshd.home.manager.lottie.d dVar = new com.alibaba.aliexpresshd.home.manager.lottie.d();
                dVar.f8253a = eVar;
                this.W = dVar;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-276604575")) {
                    lottieMenuManager = (LottieMenuManager) iSurgeon3.surgeon$dispatch("-276604575", new Object[]{this, dVar});
                } else if (w() == null || this.W == null) {
                    lottieMenuManager = null;
                } else {
                    BottomNavigationView bottomNavigationViewW2 = w();
                    kotlin.jvm.internal.i.c(bottomNavigationViewW2);
                    com.alibaba.aliexpresshd.home.manager.lottie.d dVar2 = this.W;
                    kotlin.jvm.internal.i.c(dVar2);
                    lottieMenuManager = new LottieMenuManager(bottomNavigationViewW2, dVar2);
                    if (!lottieMenuManager.c()) {
                        lottieMenuManager = null;
                    }
                }
                d0(lottieMenuManager);
                lottieMenuManagerU = u();
            }
            d0(lottieMenuManagerU);
        }
        o40.h hVar = o40.h.a;
        String strC0 = o40.j.a.c0();
        if (hVar.c()) {
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(strC0, ": ");
            sbB.append(kotlin.jvm.internal.i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "lifecycle--AsyncInflater initLottieMenu cost "));
            System.out.println((Object) sbB.toString());
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "lifecycle--AsyncInflater initLottieMenu cost "));
            }
        }
        if (u() != null || (bottomNavigationViewW = w()) == null) {
            return;
        }
        bottomNavigationViewW.reCreateMenu(2131623954);
    }

    public final boolean w0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "201520105") ? ((Boolean) iSurgeon.surgeon$dispatch("201520105", new Object[]{this})).booleanValue() : this.Q;
    }

    public final void x0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1014067906")) {
            iSurgeon.surgeon$dispatch("-1014067906", new Object[]{this});
            return;
        }
        if (TextUtils.isEmpty(this.V) || !I()) {
            y0(this.S, this.T, this.Q);
            return;
        }
        String str = this.V;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-13780545")) {
            iSurgeon2.surgeon$dispatch("-13780545", new Object[]{this, str});
            return;
        }
        o40.h hVar = o40.h.a;
        if (hVar.c()) {
            System.out.println((Object) "ChoiceTabLog: start load gif");
            if (hVar.d()) {
                hVar.a().add("start load gif");
            }
        }
        if (this.R == null) {
            this.R = new m0(this);
        }
        RemoteImageView remoteImageView = this.N;
        if (remoteImageView != null) {
            remoteImageView.setImageLoadListener(this.R);
        }
        RemoteImageView remoteImageView2 = this.N;
        if (remoteImageView2 == null) {
            return;
        }
        remoteImageView2.load(str);
    }

    public final void y0(String str, String str2, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-270664036")) {
            iSurgeon.surgeon$dispatch("-270664036", new Object[]{this, Boolean.valueOf(z10), str, str2});
            return;
        }
        RemoteImageView remoteImageView = this.M;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        RemoteImageView remoteImageView2 = this.N;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(8);
        }
        RichFloorCountDownView richFloorCountDownView = this.J;
        if (richFloorCountDownView != null) {
            richFloorCountDownView.setVisibility(8);
        }
        if (z10) {
            if (TextUtils.isEmpty(str2)) {
                A0();
                return;
            }
            RemoteImageView remoteImageView3 = this.M;
            if (remoteImageView3 == null) {
                return;
            }
            remoteImageView3.load(str2, ContextCompat.c.b(r(), 2131232227));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            z0();
            return;
        }
        RemoteImageView remoteImageView4 = this.M;
        if (remoteImageView4 == null) {
            return;
        }
        remoteImageView4.load(str, ContextCompat.c.b(r(), 2131232226));
    }

    public final void z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1190734163")) {
            iSurgeon.surgeon$dispatch("-1190734163", new Object[]{this});
            return;
        }
        RemoteImageView remoteImageView = this.M;
        if (remoteImageView != null) {
            remoteImageView.setImageDrawable(ContextCompat.c.b(r(), 2131232226));
        }
        RichFloorCountDownView richFloorCountDownView = this.J;
        if (richFloorCountDownView == null) {
            return;
        }
        richFloorCountDownView.setVisibility(8);
    }
}
