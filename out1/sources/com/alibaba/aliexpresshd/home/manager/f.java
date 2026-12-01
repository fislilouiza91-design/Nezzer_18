package com.alibaba.aliexpresshd.home.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.content.res.AppCompatResources;
import com.alibaba.aliexpress.android.search.core.p4p.ProductTag;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.aliexpresshd.home.ui.view.DesignBottomNavigationItemChoiceOverlayES;
import com.alibaba.aliexpresshd.home.ui.view.DesignBottomNavigationItemViewChoiceOverlayCoreCountry;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.taobao.android.ultron.common.model.IDMComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public class f extends DefaultBottomBarDecorator implements com.aliexpress.service.eventcenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final MainActivity J;

    @Nullable
    public ViewGroup K;

    @Nullable
    public RemoteImageView L;

    @Nullable
    public RemoteImageView M;
    public boolean N;
    public long O;
    public final LayoutInflater P;

    @Nullable
    public we.h<Object> Q;
    public int R;

    @Nullable
    public final Drawable S;

    @Nullable
    public Drawable T;

    @Nullable
    public final Drawable V;
    public final int W;

    @NotNull
    public final c X;

    @NotNull
    public final g Y;

    public static final class a implements we.h<Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.alibaba.aliexpresshd.home.manager.f$a$a, reason: collision with other inner class name */
        public static final class C0072a extends t2.c.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f8223b;

            public C0072a(f fVar) {
                this.f8223b = fVar;
            }

            @Override // t2.c.a
            public final void a(@Nullable Drawable drawable) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1599488427")) {
                    iSurgeon.surgeon$dispatch("1599488427", new Object[]{this, drawable});
                    return;
                }
                f fVar = this.f8223b;
                fVar.g0(false);
                fVar.y0(false);
            }
        }

        public a() {
        }

        @Override // we.h
        public final boolean a(@Nullable ImageView imageView, @Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1707386494")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("-1707386494", new Object[]{this, imageView, obj})).booleanValue();
            }
            f fVar = f.this;
            if (fVar.z() != -1) {
                nf1.c cVar = obj instanceof nf1.c ? (nf1.c) obj : null;
                if (cVar != null) {
                    cVar.setLoopCount(1);
                }
            }
            fVar.A0(obj instanceof Drawable ? (Drawable) obj : null);
            nf1.c cVar2 = obj instanceof nf1.c ? (nf1.c) obj : null;
            if (cVar2 != null) {
                cVar2.b(new C0072a(fVar));
            }
            x40.f.d.m("choiceTabGifTimeStamp", pm0.b.c());
            return false;
        }

        @Override // we.h
        public final boolean b(@Nullable ImageView imageView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1127905480")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1127905480", new Object[]{this, imageView})).booleanValue();
            }
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull MainActivity mainActivity, @Nullable BottomNavigationView bottomNavigationView, @Nullable FrameLayout frameLayout) {
        super(mainActivity, bottomNavigationView, frameLayout);
        this.J = mainActivity;
        this.N = true;
        this.O = 400L;
        this.P = LayoutInflater.from(mainActivity);
        this.R = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 16.0f);
        Drawable drawable = AppCompatResources.getDrawable(r(), 2131232174);
        this.S = drawable;
        this.T = drawable;
        this.V = AppCompatResources.getDrawable(r(), 2131232174);
        this.W = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 10.0f);
        com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 50.0f);
        B0();
        D(mainActivity);
        if (x40.e.a.Q()) {
            EventCenter.b().e(this, new EventType[]{EventType.build("home_event_ui_render_callback_delay_1000ms", 1002)});
        }
        this.X = new c((i0) this);
        this.Y = new g();
    }

    public static void u0(BottomNavigationView bottomNavigationView, f fVar, int i10) {
        RemoteImageView remoteImageView;
        String strY;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1738877407")) {
            iSurgeon.surgeon$dispatch("1738877407", new Object[]{bottomNavigationView, fVar, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "this$0");
        NavigationBarItemView navigationBarItemViewFindItemView = bottomNavigationView.findItemView(2131365183);
        if (navigationBarItemViewFindItemView == null) {
            return;
        }
        if (fVar.F()) {
            fVar.p0();
            if (i10 != 2131365183) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1671759386")) {
                    iSurgeon2.surgeon$dispatch("1671759386", new Object[]{fVar, navigationBarItemViewFindItemView});
                    return;
                } else {
                    fVar.z0(false, false);
                    return;
                }
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-795737919")) {
                iSurgeon3.surgeon$dispatch("-795737919", new Object[]{fVar, navigationBarItemViewFindItemView});
            } else {
                fVar.z0(true, true);
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1951760590")) {
                iSurgeon4.surgeon$dispatch("-1951760590", new Object[]{fVar});
                return;
            }
            RemoteImageView remoteImageView2 = fVar.M;
            if (remoteImageView2 == null) {
                return;
            }
            remoteImageView2.setVisibility(8);
            return;
        }
        if (i10 != 2131365183) {
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "1671759386")) {
                iSurgeon5.surgeon$dispatch("1671759386", new Object[]{fVar, navigationBarItemViewFindItemView});
                return;
            } else {
                fVar.z0(false, false);
                return;
            }
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-795737919")) {
            iSurgeon6.surgeon$dispatch("-795737919", new Object[]{fVar, navigationBarItemViewFindItemView});
        } else {
            fVar.z0(true, true);
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "144392148")) {
            iSurgeon7.surgeon$dispatch("144392148", new Object[]{fVar});
            return;
        }
        boolean z10 = (TextUtils.isEmpty(fVar.y()) || (strY = fVar.y()) == null || !kotlin.text.t.l(strY, ".gif", false)) ? false : true;
        if (fVar.N && (remoteImageView = fVar.M) != null && remoteImageView.getVisibility() == 0) {
            fVar.o0(fVar.M, fVar.O, z10);
        }
    }

    public final void A0(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1796054451")) {
            iSurgeon.surgeon$dispatch("-1796054451", new Object[]{this, drawable});
        } else {
            this.T = drawable;
        }
    }

    public void B0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1434996498")) {
            iSurgeon.surgeon$dispatch("-1434996498", new Object[]{this});
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator
    public final void E() {
        ViewGroup designBottomNavigationItemViewChoiceOverlayCoreCountry;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1670159")) {
            iSurgeon.surgeon$dispatch("-1670159", new Object[]{this});
            return;
        }
        if (this.K == null) {
            FrameLayout frameLayoutX = x();
            if (frameLayoutX != null) {
                frameLayoutX.removeAllViews();
            }
            int i10 = com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isNewEUHome() ? 2131559051 : 2131559050;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-2051780774")) {
                designBottomNavigationItemViewChoiceOverlayCoreCountry = (ViewGroup) iSurgeon2.surgeon$dispatch("-2051780774", new Object[]{this, Integer.valueOf(i10)});
            } else {
                View viewB = e20.a.b(com.aidc.immortal.a.f6247a, i10);
                designBottomNavigationItemViewChoiceOverlayCoreCountry = viewB instanceof ViewGroup ? (ViewGroup) viewB : null;
                if (designBottomNavigationItemViewChoiceOverlayCoreCountry == null) {
                    eq0.a aVar = this.J;
                    if (i10 == 2131559051) {
                        designBottomNavigationItemViewChoiceOverlayCoreCountry = new DesignBottomNavigationItemChoiceOverlayES(aVar);
                    } else if (i10 == 2131559050) {
                        designBottomNavigationItemViewChoiceOverlayCoreCountry = new DesignBottomNavigationItemViewChoiceOverlayCoreCountry(aVar);
                    }
                    if (designBottomNavigationItemViewChoiceOverlayCoreCountry == null) {
                        View viewInflate = this.P.inflate(i10, (ViewGroup) null);
                        if (viewInflate == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                        }
                        designBottomNavigationItemViewChoiceOverlayCoreCountry = (ViewGroup) viewInflate;
                    }
                }
            }
            this.K = designBottomNavigationItemViewChoiceOverlayCoreCountry;
            this.L = designBottomNavigationItemViewChoiceOverlayCoreCountry == null ? null : (RemoteImageView) designBottomNavigationItemViewChoiceOverlayCoreCountry.findViewById(2131364019);
            ViewGroup viewGroup = this.K;
            this.M = viewGroup == null ? null : (RemoteImageView) viewGroup.findViewById(2131362320);
            ViewGroup viewGroup2 = this.K;
            ViewParent parent = viewGroup2 == null ? null : viewGroup2.getParent();
            ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(this.K);
            }
            RemoteImageView remoteImageView = this.L;
            if (remoteImageView != null) {
                remoteImageView.setImageDrawable(this.V);
            }
            FrameLayout frameLayoutX2 = x();
            if (frameLayoutX2 == null) {
                return;
            }
            frameLayoutX2.addView(this.K);
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator
    public void P(@Nullable com.aliexpress.android.home.base.vm.b bVar) {
        IDMComponent data;
        JSONObject fields;
        IDMComponent data2;
        JSONObject fields2;
        IDMComponent data3;
        JSONObject fields3;
        IDMComponent data4;
        JSONObject fields4;
        IDMComponent data5;
        JSONObject fields5;
        IDMComponent data6;
        JSONObject fields6;
        IDMComponent data7;
        JSONObject fields7;
        IDMComponent data8;
        JSONObject fields8;
        IDMComponent data9;
        JSONObject fields9;
        Object obj;
        String string;
        IDMComponent data10;
        JSONObject fields10;
        Object obj2;
        String string2;
        IDMComponent data11;
        JSONObject fields11;
        Object obj3;
        String string3;
        IDMComponent data12;
        JSONObject fields12;
        IDMComponent data13;
        JSONObject fields13;
        IDMComponent data14;
        JSONObject fields14;
        IDMComponent data15;
        JSONObject fields15;
        IDMComponent data16;
        JSONObject fields16;
        IDMComponent data17;
        JSONObject fields17;
        String string4;
        IDMComponent data18;
        JSONObject fields18;
        Object obj4;
        String string5;
        IDMComponent data19;
        JSONObject fields19;
        Object obj5;
        String string6;
        IDMComponent data20;
        JSONObject fields20;
        IDMComponent data21;
        JSONObject fields21;
        IDMComponent data22;
        JSONObject fields22;
        int i10 = 1;
        boolean zA = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "733908372")) {
            iSurgeon.surgeon$dispatch("733908372", new Object[]{this, bVar});
            return;
        }
        a0(bVar);
        com.aliexpress.android.home.base.vm.b bVarT = t();
        String string7 = null;
        String string8 = (bVarT == null || (data = bVarT.getData()) == null || (fields = data.getFields()) == null) ? null : fields.getString(ProductTag.TAG_IMAGE);
        if (string8 == null) {
            com.aliexpress.android.home.base.vm.b bVarT2 = t();
            string8 = (bVarT2 == null || (data22 = bVarT2.getData()) == null || (fields22 = data22.getFields()) == null) ? null : fields22.getString("imageV2");
        }
        m0(string8);
        com.aliexpress.android.home.base.vm.b bVarT3 = t();
        String string9 = (bVarT3 == null || (data2 = bVarT3.getData()) == null || (fields2 = data2.getFields()) == null) ? null : fields2.getString("gifImage");
        if (string9 == null) {
            com.aliexpress.android.home.base.vm.b bVarT4 = t();
            string9 = (bVarT4 == null || (data21 = bVarT4.getData()) == null || (fields21 = data21.getFields()) == null) ? null : fields21.getString("gifImageV2");
        }
        l0(string9);
        com.aliexpress.android.home.base.vm.b bVarT5 = t();
        String string10 = (bVarT5 == null || (data3 = bVarT5.getData()) == null || (fields3 = data3.getFields()) == null) ? null : fields3.getString("selectedImage");
        if (string10 == null) {
            com.aliexpress.android.home.base.vm.b bVarT6 = t();
            string10 = (bVarT6 == null || (data20 = bVarT6.getData()) == null || (fields20 = data20.getFields()) == null) ? null : fields20.getString("selectedImageV2");
        }
        i0(string10);
        com.aliexpress.android.home.base.vm.b bVarT7 = t();
        X((bVarT7 == null || (data4 = bVarT7.getData()) == null || (fields4 = data4.getFields()) == null) ? null : fields4.getString("badgeImageV2"));
        com.aliexpress.android.home.base.vm.b bVarT8 = t();
        String string11 = (bVarT8 == null || (data5 = bVarT8.getData()) == null || (fields5 = data5.getFields()) == null) ? null : fields5.getString("imageV3");
        if (string11 == null) {
            string11 = B();
        }
        m0(string11);
        com.aliexpress.android.home.base.vm.b bVarT9 = t();
        String string12 = (bVarT9 == null || (data6 = bVarT9.getData()) == null || (fields6 = data6.getFields()) == null) ? null : fields6.getString("gifImageV3");
        if (string12 == null) {
            string12 = A();
        }
        l0(string12);
        com.aliexpress.android.home.base.vm.b bVarT10 = t();
        String string13 = (bVarT10 == null || (data7 = bVarT10.getData()) == null || (fields7 = data7.getFields()) == null) ? null : fields7.getString("selectedImageV3");
        if (string13 == null) {
            string13 = y();
        }
        i0(string13);
        com.aliexpress.android.home.base.vm.b bVarT11 = t();
        String string14 = (bVarT11 == null || (data8 = bVarT11.getData()) == null || (fields8 = data8.getFields()) == null) ? null : fields8.getString("badgeImageV3");
        if (string14 == null) {
            string14 = p();
        }
        X(string14);
        com.aliexpress.android.home.base.vm.b bVarT12 = t();
        long j10 = 400;
        if (bVarT12 != null && (data19 = bVarT12.getData()) != null && (fields19 = data19.getFields()) != null && (obj5 = fields19.get("badgeAnimDuration")) != null && (string6 = obj5.toString()) != null) {
            j10 = Long.parseLong(string6);
        }
        this.O = j10;
        com.aliexpress.android.home.base.vm.b bVarT13 = t();
        this.N = (bVarT13 == null || (data9 = bVarT13.getData()) == null || (fields9 = data9.getFields()) == null || (obj = fields9.get("enableBadgeImageAnim")) == null || (string = obj.toString()) == null) ? true : string.equals("true");
        com.aliexpress.android.home.base.vm.b bVarT14 = t();
        float f10 = 16.0f;
        if (bVarT14 != null && (data18 = bVarT14.getData()) != null && (fields18 = data18.getFields()) != null && (obj4 = fields18.get("badgeImgHeight")) != null && (string5 = obj4.toString()) != null) {
            f10 = Float.parseFloat(string5);
        }
        this.R = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, f10);
        com.aliexpress.android.home.base.vm.b bVarT15 = t();
        W((bVarT15 == null || (data10 = bVarT15.getData()) == null || (fields10 = data10.getFields()) == null || (obj2 = fields10.get("badgeShowTimes")) == null || (string2 = obj2.toString()) == null) ? 0 : Integer.parseInt(string2));
        com.aliexpress.android.home.base.vm.b bVarT16 = t();
        V((bVarT16 == null || (data11 = bVarT16.getData()) == null || (fields11 = data11.getFields()) == null || (obj3 = fields11.get("badgeClickTimes")) == null || (string3 = obj3.toString()) == null) ? 0 : Integer.parseInt(string3));
        com.aliexpress.android.home.base.vm.b bVarT17 = t();
        if (bVarT17 != null && (data17 = bVarT17.getData()) != null && (fields17 = data17.getFields()) != null && (string4 = fields17.getString("showDays")) != null) {
            i10 = Integer.parseInt(string4);
        }
        j0(i10);
        com.aliexpress.android.home.base.vm.b bVarT18 = t();
        if (bVarT18 != null && (data16 = bVarT18.getData()) != null && (fields16 = data16.getFields()) != null) {
            zA = kotlin.jvm.internal.i.a(fields16.getBoolean("isHiddenChoiceTab"), Boolean.TRUE);
        }
        c0(Boolean.valueOf(zA));
        if (this.N && !TextUtils.isEmpty(p())) {
            l0(CodeInputView.EMPTY_TEXT);
        }
        com.aliexpress.android.home.base.vm.b bVarT19 = t();
        T((bVarT19 == null || (data12 = bVarT19.getData()) == null || (fields12 = data12.getFields()) == null) ? null : fields12.getString("bUserUnSelectedImage"));
        com.aliexpress.android.home.base.vm.b bVarT20 = t();
        U((bVarT20 == null || (data13 = bVarT20.getData()) == null || (fields13 = data13.getFields()) == null) ? null : fields13.getString("bUserSelectedImage"));
        if (com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).enableTabBarDowngrade()) {
            com.aliexpress.android.home.base.vm.b bVarT21 = t();
            String string15 = (bVarT21 == null || (data14 = bVarT21.getData()) == null || (fields14 = data14.getFields()) == null) ? null : fields14.getString("DOWNGRADE__image");
            if (string15 == null) {
                com.aliexpress.android.home.base.vm.b bVarT22 = t();
                if (bVarT22 != null && (data15 = bVarT22.getData()) != null && (fields15 = data15.getFields()) != null) {
                    string7 = fields15.getString("DOWNGRADE__imageV2");
                }
            } else {
                string7 = string15;
            }
            if (string7 == null) {
                return;
            }
            l0(string7);
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator
    public final void Q() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1065203287")) {
            iSurgeon.surgeon$dispatch("1065203287", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1496718815")) {
            iSurgeon2.surgeon$dispatch("1496718815", new Object[]{this});
            return;
        }
        if (TextUtils.isEmpty(p()) || !H()) {
            RemoteImageView remoteImageView = this.M;
            if (remoteImageView == null) {
                return;
            }
            remoteImageView.setVisibility(8);
            return;
        }
        RemoteImageView remoteImageView2 = this.M;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(0);
        }
        RemoteImageView remoteImageView3 = this.M;
        if (remoteImageView3 != null) {
            RequestParams requestParamsH0 = RequestParams.p().t0(this.X).d0(true).O0(p()).e(true).h0();
            remoteImageView3.setFadeIn(false);
            te.g.n().q(remoteImageView3, requestParamsH0);
        }
        o();
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public void a() {
        Menu menu;
        NavigationBarItemView navigationBarItemViewFindItemViewAt;
        ViewGroup labelGroup;
        NavigationBarItemView navigationBarItemViewFindItemViewAt2;
        FrameLayout iconContainer;
        NavigationBarItemView navigationBarItemViewFindItemViewAt3;
        FrameLayout iconContainer2;
        NavigationBarItemView navigationBarItemViewFindItemViewAt4;
        ViewGroup labelGroup2;
        Menu menu2;
        NavigationBarItemView navigationBarItemViewFindItemViewAt5;
        ViewGroup labelGroup3;
        NavigationBarItemView navigationBarItemViewFindItemViewAt6;
        FrameLayout iconContainer3;
        NavigationBarItemView navigationBarItemViewFindItemViewAt7;
        FrameLayout iconContainer4;
        NavigationBarItemView navigationBarItemViewFindItemViewAt8;
        ViewGroup labelGroup4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137935943")) {
            iSurgeon.surgeon$dispatch("-1137935943", new Object[]{this});
            return;
        }
        if (com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f6247a)) {
            BottomNavigationView bottomNavigationViewW = w();
            if (bottomNavigationViewW == null || (menu = bottomNavigationViewW.getMenu()) == null) {
                return;
            }
            int size = menu.size();
            for (int i10 = 0; i10 < size; i10++) {
                kotlin.jvm.internal.i.e(menu.getItem(i10), "getItem(index)");
                BottomNavigationView bottomNavigationViewW2 = w();
                ViewGroup.LayoutParams layoutParams = (bottomNavigationViewW2 == null || (navigationBarItemViewFindItemViewAt = bottomNavigationViewW2.findItemViewAt(1)) == null || (labelGroup = navigationBarItemViewFindItemViewAt.getLabelGroup()) == null) ? null : labelGroup.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.setMargins(x0(), 0, 0, 0);
                }
                BottomNavigationView bottomNavigationViewW3 = w();
                ViewGroup.LayoutParams layoutParams3 = (bottomNavigationViewW3 == null || (navigationBarItemViewFindItemViewAt2 = bottomNavigationViewW3.findItemViewAt(1)) == null || (iconContainer = navigationBarItemViewFindItemViewAt2.getIconContainer()) == null) ? null : iconContainer.getLayoutParams();
                FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.setMargins(x0(), 0, 0, 0);
                }
                BottomNavigationView bottomNavigationViewW4 = w();
                ViewGroup.LayoutParams layoutParams5 = (bottomNavigationViewW4 == null || (navigationBarItemViewFindItemViewAt3 = bottomNavigationViewW4.findItemViewAt(3)) == null || (iconContainer2 = navigationBarItemViewFindItemViewAt3.getIconContainer()) == null) ? null : iconContainer2.getLayoutParams();
                FrameLayout.LayoutParams layoutParams6 = layoutParams5 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams5 : null;
                if (layoutParams6 != null) {
                    layoutParams6.setMargins(-x0(), 0, 0, 0);
                }
                BottomNavigationView bottomNavigationViewW5 = w();
                ViewGroup.LayoutParams layoutParams7 = (bottomNavigationViewW5 == null || (navigationBarItemViewFindItemViewAt4 = bottomNavigationViewW5.findItemViewAt(3)) == null || (labelGroup2 = navigationBarItemViewFindItemViewAt4.getLabelGroup()) == null) ? null : labelGroup2.getLayoutParams();
                FrameLayout.LayoutParams layoutParams8 = layoutParams7 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams7 : null;
                if (layoutParams8 != null) {
                    layoutParams8.setMargins(-x0(), 0, 0, 0);
                }
            }
            return;
        }
        BottomNavigationView bottomNavigationViewW6 = w();
        if (bottomNavigationViewW6 == null || (menu2 = bottomNavigationViewW6.getMenu()) == null) {
            return;
        }
        int size2 = menu2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            kotlin.jvm.internal.i.e(menu2.getItem(i11), "getItem(index)");
            BottomNavigationView bottomNavigationViewW7 = w();
            ViewGroup.LayoutParams layoutParams9 = (bottomNavigationViewW7 == null || (navigationBarItemViewFindItemViewAt5 = bottomNavigationViewW7.findItemViewAt(1)) == null || (labelGroup3 = navigationBarItemViewFindItemViewAt5.getLabelGroup()) == null) ? null : labelGroup3.getLayoutParams();
            FrameLayout.LayoutParams layoutParams10 = layoutParams9 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams9 : null;
            if (layoutParams10 != null) {
                layoutParams10.setMargins(0, 0, x0(), 0);
            }
            BottomNavigationView bottomNavigationViewW8 = w();
            ViewGroup.LayoutParams layoutParams11 = (bottomNavigationViewW8 == null || (navigationBarItemViewFindItemViewAt6 = bottomNavigationViewW8.findItemViewAt(1)) == null || (iconContainer3 = navigationBarItemViewFindItemViewAt6.getIconContainer()) == null) ? null : iconContainer3.getLayoutParams();
            FrameLayout.LayoutParams layoutParams12 = layoutParams11 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams11 : null;
            if (layoutParams12 != null) {
                layoutParams12.setMargins(0, 0, x0(), 0);
            }
            BottomNavigationView bottomNavigationViewW9 = w();
            ViewGroup.LayoutParams layoutParams13 = (bottomNavigationViewW9 == null || (navigationBarItemViewFindItemViewAt7 = bottomNavigationViewW9.findItemViewAt(3)) == null || (iconContainer4 = navigationBarItemViewFindItemViewAt7.getIconContainer()) == null) ? null : iconContainer4.getLayoutParams();
            FrameLayout.LayoutParams layoutParams14 = layoutParams13 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams13 : null;
            if (layoutParams14 != null) {
                layoutParams14.setMargins(x0(), 0, 0, 0);
            }
            BottomNavigationView bottomNavigationViewW10 = w();
            ViewGroup.LayoutParams layoutParams15 = (bottomNavigationViewW10 == null || (navigationBarItemViewFindItemViewAt8 = bottomNavigationViewW10.findItemViewAt(3)) == null || (labelGroup4 = navigationBarItemViewFindItemViewAt8.getLabelGroup()) == null) ? null : labelGroup4.getLayoutParams();
            FrameLayout.LayoutParams layoutParams16 = layoutParams15 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams15 : null;
            if (layoutParams16 != null) {
                layoutParams16.setMargins(x0(), 0, 0, 0);
            }
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void b(final int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459953258")) {
            iSurgeon.surgeon$dispatch("-459953258", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        super.b(i10);
        Z(i10);
        final BottomNavigationView bottomNavigationViewW = w();
        if (bottomNavigationViewW == null) {
            return;
        }
        bottomNavigationViewW.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.manager.b
            @Override // java.lang.Runnable
            public final void run() {
                f.u0(bottomNavigationViewW, this, i10);
            }
        }, 10L);
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298788004")) {
            iSurgeon.surgeon$dispatch("298788004", new Object[]{this});
        } else {
            z0(true, false);
        }
    }

    @Override // com.alibaba.aliexpresshd.home.manager.d0
    public void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1664311627")) {
            iSurgeon.surgeon$dispatch("1664311627", new Object[]{this});
            return;
        }
        BottomNavigationView bottomNavigationViewW = w();
        if (bottomNavigationViewW != null) {
            bottomNavigationViewW.setLabelVisibilityMode(1);
        }
        if (!L()) {
            DefaultBottomBarDecorator.I.b(2131623953, w());
            S(2131623953);
        }
        t0(2131365186, -1);
    }

    @Override // com.alibaba.aliexpresshd.home.manager.DefaultBottomBarDecorator, com.alibaba.aliexpresshd.home.manager.d0
    public void e(int i10, @NotNull MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "801640982")) {
            iSurgeon.surgeon$dispatch("801640982", new Object[]{this, menuItem, Integer.valueOf(i10)});
        } else {
            kotlin.jvm.internal.i.f(menuItem, "item");
            t0(menuItem.getItemId(), i10);
        }
    }

    public void onEventHandler(@Nullable EventBean eventBean) {
        String strA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1261956645")) {
            iSurgeon.surgeon$dispatch("1261956645", new Object[]{this, eventBean});
            return;
        }
        if (eventBean == null || !"home_event_ui_render_callback_delay_1000ms".equals(eventBean.getEventName()) || eventBean.getEventId() != 1002 || (strA = A()) == null || strA.length() == 0) {
            return;
        }
        o40.h hVar = o40.h.a;
        String strC0 = o40.j.a.c0();
        if (hVar.c()) {
            System.out.println((Object) android.taobao.windvane.jsbridge.api.d.b(strC0, ": bottom bar gif lazy load delay 1000ms"));
            if (hVar.d()) {
                hVar.a().add("bottom bar gif lazy load delay 1000ms");
            }
        }
        if (J()) {
            if (this.Q == null) {
                this.Q = new a();
            }
            if (C() != null) {
                RemoteImageView remoteImageViewW0 = w0();
                if (remoteImageViewW0 != null) {
                    remoteImageViewW0.setDefaultDrawable(C());
                }
                RemoteImageView remoteImageViewW1 = w0();
                if (remoteImageViewW1 != null) {
                    remoteImageViewW1.setErrorDrawable(C());
                }
            }
            RemoteImageView remoteImageViewW2 = w0();
            if (remoteImageViewW2 != null) {
                remoteImageViewW2.setImageLoadListener(this.Q);
            }
            RemoteImageView remoteImageViewW3 = w0();
            if (remoteImageViewW3 != null) {
                remoteImageViewW3.load(A());
            }
            g0(true);
            b0(false);
        }
    }

    @NotNull
    public final Context v0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "372702085") ? (Context) iSurgeon.surgeon$dispatch("372702085", new Object[]{this}) : this.J;
    }

    @Nullable
    public final RemoteImageView w0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-753337309") ? (RemoteImageView) iSurgeon.surgeon$dispatch("-753337309", new Object[]{this}) : this.L;
    }

    public final int x0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "507697791") ? ((Integer) iSurgeon.surgeon$dispatch("507697791", new Object[]{this})).intValue() : this.W;
    }

    public void y0(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-132400005")) {
            iSurgeon.surgeon$dispatch("-132400005", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        RemoteImageView remoteImageView = this.L;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        RemoteImageView remoteImageView2 = this.L;
        if (remoteImageView2 != null) {
            remoteImageView2.setImageLoadListener(null);
        }
        if (!z10) {
            this.T = this.S;
            RemoteImageView remoteImageView3 = this.L;
            Drawable drawable = this.V;
            if (remoteImageView3 != null) {
                remoteImageView3.setDefaultDrawable(drawable);
            }
            RemoteImageView remoteImageView4 = this.L;
            if (remoteImageView4 != null) {
                remoteImageView4.setErrorDrawable(drawable);
            }
            if (TextUtils.isEmpty(B())) {
                RemoteImageView remoteImageView5 = this.L;
                if (remoteImageView5 == null) {
                    return;
                }
                remoteImageView5.setImageDrawable(drawable);
                return;
            }
            RemoteImageView remoteImageView6 = this.L;
            if (remoteImageView6 == null) {
                return;
            }
            remoteImageView6.load(B(), drawable);
            return;
        }
        RemoteImageView remoteImageView7 = this.L;
        if (remoteImageView7 != null) {
            remoteImageView7.setDefaultDrawable(this.T);
        }
        RemoteImageView remoteImageView8 = this.L;
        if (remoteImageView8 != null) {
            remoteImageView8.setErrorDrawable(this.T);
        }
        RemoteImageView remoteImageView9 = this.L;
        if (remoteImageView9 != null) {
            remoteImageView9.setImageLoadListener(this.Y);
        }
        if (TextUtils.isEmpty(y())) {
            RemoteImageView remoteImageView10 = this.L;
            if (remoteImageView10 == null) {
                return;
            }
            remoteImageView10.setImageDrawable(this.T);
            return;
        }
        RemoteImageView remoteImageView11 = this.L;
        if (remoteImageView11 == null) {
            return;
        }
        remoteImageView11.load(y(), this.T);
    }

    public void z0(boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-703366225")) {
            iSurgeon.surgeon$dispatch("-703366225", new Object[]{this, Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        if (z11) {
            g0(false);
            y0(z11);
            return;
        }
        if (TextUtils.isEmpty(A()) || !I()) {
            if (!x40.e.a.Q()) {
                y0(z11);
                return;
            } else {
                if (K()) {
                    return;
                }
                y0(z11);
                return;
            }
        }
        String strA = A();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-563262608")) {
            iSurgeon2.surgeon$dispatch("-563262608", new Object[]{this, strA});
            return;
        }
        if (x40.e.a.Q() && !com.aliexpress.component.monitor.launch.a.a.c()) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2127300496")) {
                iSurgeon3.surgeon$dispatch("2127300496", new Object[]{this, strA});
                return;
            }
            te.g.h(com.aidc.immortal.a.f6247a).H(true).x(new d(this), RequestParams.p().j(Bitmap.Config.RGB_565).S0(c1.c.a(32.0f)).P(c1.c.a(32.0f)).O0(kotlin.jvm.internal.i.l("?frame=0", strA)).n0(RequestParams.Priority.HIGH).w0(PainterScaleType.CENTER_INSIDE));
            b0(true);
            return;
        }
        o40.h hVar = o40.h.a;
        if (hVar.c()) {
            System.out.println((Object) androidx.room.j.e(new StringBuilder("ChoiceTabLog: "), "start load gif ", strA));
            if (hVar.d()) {
                hVar.a().add(kotlin.jvm.internal.i.l(strA, "start load gif "));
            }
        }
        if (this.Q == null) {
            this.Q = new e(this);
        }
        RemoteImageView remoteImageView = this.L;
        Drawable drawable = this.V;
        if (remoteImageView != null) {
            remoteImageView.setDefaultDrawable(drawable);
        }
        RemoteImageView remoteImageView2 = this.L;
        if (remoteImageView2 != null) {
            remoteImageView2.setErrorDrawable(drawable);
        }
        RemoteImageView remoteImageView3 = this.L;
        if (remoteImageView3 != null) {
            remoteImageView3.setImageLoadListener(this.Q);
        }
        RemoteImageView remoteImageView4 = this.L;
        if (remoteImageView4 != null) {
            remoteImageView4.load(strA);
        }
        g0(true);
    }
}
