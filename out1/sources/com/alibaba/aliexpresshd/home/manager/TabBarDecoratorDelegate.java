package com.alibaba.aliexpresshd.home.manager;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.p002lifecycle.z0;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.manager.lottie.LottieMenuManager;
import com.alibaba.aliexpresshd.home.pojo.FeedIconConfig;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.aliexpresshd.home.ui.view.DesignBottomNavigationItemChoiceOverlayES;
import com.alibaba.aliexpresshd.home.ui.view.DesignBottomNavigationItemViewChoiceOverlayCoreCountry;
import com.alibaba.aliexpresshd.home.ui.view.KRDesignBottomNavigationItemChoiceOverlayBig;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.widget.IconToolTip;
import com.aliexpress.android.placeorder.ui.popup.AmountSummaryDialogFragment;
import com.aliexpress.component.photopicker.VideoFragment;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;
import com.aliexpress.module.global.payment.AEPaymentBaseFragment2;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.ugc.adapter.pojo.FeedIconResult;
import com.aliexpress.module.ugc.adapter.service.IFeedTabConfigCallback;
import com.aliexpress.module.ugc.adapter.service.IUgcAdapterService;
import com.aliexpress.module.ugc.adapter.service.UgcAdapterServiceFinder;
import com.aliexpress.sky.user.ui.SkyCreatePasskeyActivity;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"RestrictedApi"})
public final class TabBarDecoratorDelegate implements androidx.p002lifecycle.f0<JSONObject> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final a f8187n = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final boolean f8188o = !dh0.f.d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final boolean f8189p = x40.e.a.h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final BottomNavigationView f8190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final MainActivity f8191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public RemoteImageView f8192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public View f8193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public View f8194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public IconToolTip f8196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LayoutInflater f8198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f8199j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final a0 f8200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public final DefaultBottomBarDecorator f8201l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8202m;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(@NotNull BottomNavigationView bottomNavigationView) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1476513219")) {
                iSurgeon.surgeon$dispatch("1476513219", new Object[]{this, bottomNavigationView});
                return;
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            boolean zSupport = InstrumentAPI.support(iSurgeon2, "-949612309");
            DefaultBottomBarDecorator.a aVar = DefaultBottomBarDecorator.I;
            int iIntValue = zSupport ? ((Integer) iSurgeon2.surgeon$dispatch("-949612309", new Object[]{this})).intValue() : aVar.a();
            if (iIntValue != 0) {
                aVar.b(iIntValue, bottomNavigationView);
            }
        }

        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2102260417") ? ((Boolean) iSurgeon.surgeon$dispatch("2102260417", new Object[]{this})).booleanValue() : TabBarDecoratorDelegate.f8188o;
        }

        public final boolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-590608655") ? ((Boolean) iSurgeon.surgeon$dispatch("-590608655", new Object[]{this})).booleanValue() : TabBarDecoratorDelegate.f8189p;
        }

        public final void d(@NotNull f20.c cVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "449833264")) {
                iSurgeon.surgeon$dispatch("449833264", new Object[]{this, cVar});
                return;
            }
            dq0.g gVar = dq0.g.a;
            if (gVar.w() || gVar.v()) {
                cVar.c(2131559051, new DesignBottomNavigationItemChoiceOverlayES.a());
            } else if (gVar.A() || gVar.z()) {
                cVar.c(2131559621, new KRDesignBottomNavigationItemChoiceOverlayBig.a());
            } else {
                cVar.c(2131559050, new DesignBottomNavigationItemViewChoiceOverlayCoreCountry.a());
            }
        }

        public final void e() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "808415835")) {
                iSurgeon.surgeon$dispatch("808415835", new Object[]{this});
                return;
            }
            try {
                if (TabBarDecoratorDelegate.f8187n.c()) {
                    x40.e.a.L0();
                    ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230891);
                    ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230893);
                    ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230885);
                    ContextCompat.c.b(com.aidc.immortal.a.f6247a, 2131230887);
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    public static final class b implements IFeedTabConfigCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onGetTabConfig(@Nullable FeedIconResult feedIconResult) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-510835502")) {
                iSurgeon.surgeon$dispatch("-510835502", new Object[]{this, feedIconResult});
                return;
            }
            FeedIconConfig feedIconConfig = new FeedIconConfig();
            feedIconConfig.title = feedIconResult == null ? null : feedIconResult.title;
            feedIconConfig.uniqueId = feedIconResult == null ? null : feedIconResult.uniqueId;
            feedIconConfig.image = feedIconResult == null ? null : feedIconResult.image;
            if (feedIconResult != null) {
                feedIconConfig.iconType = feedIconResult.iconType;
            }
            feedIconConfig.extendInfo = feedIconResult != null ? feedIconResult.extendInfo : null;
            feedIconConfig.showRedPoint = "true";
            y.d().f(feedIconConfig);
            TabBarDecoratorDelegate.d(TabBarDecoratorDelegate.this, feedIconConfig);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TabBarDecoratorDelegate(@NotNull MainActivity mainActivity, @NotNull BottomNavigationView bottomNavigationView, @Nullable FrameLayout frameLayout) {
        this.f8190a = bottomNavigationView;
        this.f8191b = mainActivity;
        this.f8198i = LayoutInflater.from(mainActivity);
        a0 a0Var = new a0();
        a0Var.f8204a = bottomNavigationView;
        a0Var.f8209f = LayoutInflater.from(mainActivity);
        this.f8200k = a0Var;
        if (com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isNewKRHome() || com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isNewJPHome()) {
            j0 j0Var = new j0(mainActivity, bottomNavigationView, frameLayout);
            if (com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isNewJPHome()) {
                AppCompatResources.getDrawable(j0Var.r(), 2131232224);
            } else {
                AppCompatResources.getDrawable(j0Var.r(), 2131232225);
            }
            this.f8201l = j0Var;
            return;
        }
        if (dq0.g.a.o()) {
            u0 u0Var = new u0(mainActivity, bottomNavigationView, frameLayout);
            u0Var.Z = new k(u0Var.r());
            u0Var.S0 = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 13.0f);
            this.f8201l = u0Var;
            return;
        }
        o0 o0Var = new o0(mainActivity, bottomNavigationView, frameLayout);
        o0Var.P = LayoutInflater.from(mainActivity);
        new z0(mainActivity).a(com.aliexpress.android.home.base.vm.a.class).N0().f(mainActivity, new k0(o0Var, 0));
        this.f8201l = o0Var;
    }

    public static void a(TabBarDecoratorDelegate tabBarDecoratorDelegate, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576599242")) {
            iSurgeon.surgeon$dispatch("-1576599242", new Object[]{tabBarDecoratorDelegate, 2131365184, view});
            return;
        }
        kotlin.jvm.internal.i.f(tabBarDecoratorDelegate, "this$0");
        IUgcAdapterService iUgcAdapterServiceFindInFeature$default = UgcAdapterServiceFinder.findInFeature$default(UgcAdapterServiceFinder.INSTANCE, false, 1, (Object) null);
        if (iUgcAdapterServiceFindInFeature$default != null) {
            iUgcAdapterServiceFindInFeature$default.recordFeedTabRedPointClearAction();
        }
        tabBarDecoratorDelegate.f();
    }

    public static void b(TabBarDecoratorDelegate tabBarDecoratorDelegate, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "277746295")) {
            iSurgeon.surgeon$dispatch("277746295", new Object[]{tabBarDecoratorDelegate, 2131365184, view});
        } else {
            kotlin.jvm.internal.i.f(tabBarDecoratorDelegate, "this$0");
            tabBarDecoratorDelegate.f();
        }
    }

    public static void c(TabBarDecoratorDelegate tabBarDecoratorDelegate, MenuItem menuItem, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2011957079")) {
            iSurgeon.surgeon$dispatch("2011957079", new Object[]{tabBarDecoratorDelegate, menuItem, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(tabBarDecoratorDelegate, "this$0");
        kotlin.jvm.internal.i.f(menuItem, "$item");
        DefaultBottomBarDecorator defaultBottomBarDecorator = tabBarDecoratorDelegate.f8201l;
        if (defaultBottomBarDecorator == null) {
            return;
        }
        defaultBottomBarDecorator.e(i10, menuItem);
    }

    public static final void d(final TabBarDecoratorDelegate tabBarDecoratorDelegate, FeedIconConfig feedIconConfig) {
        final int i10 = 0;
        tabBarDecoratorDelegate.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1047869490")) {
            iSurgeon.surgeon$dispatch("1047869490", new Object[]{tabBarDecoratorDelegate, 2131365184, feedIconConfig});
            return;
        }
        int i11 = feedIconConfig.iconType;
        String str = feedIconConfig.image;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = feedIconConfig.title;
        tabBarDecoratorDelegate.f8197h = false;
        BottomNavigationView bottomNavigationView = tabBarDecoratorDelegate.f8190a;
        NavigationBarItemView navigationBarItemViewFindItemView = bottomNavigationView.findItemView(2131365184);
        if (navigationBarItemViewFindItemView == null) {
            return;
        }
        if (tabBarDecoratorDelegate.f8195f <= 0.0f) {
            tabBarDecoratorDelegate.f8195f = navigationBarItemViewFindItemView.getLargeLabelTextSize();
        }
        tabBarDecoratorDelegate.f8194e = tabBarDecoratorDelegate.f8193d;
        LayoutInflater layoutInflater = tabBarDecoratorDelegate.f8198i;
        if (i11 == 1) {
            View viewInflate = layoutInflater.inflate(2131559054, (ViewGroup) null);
            tabBarDecoratorDelegate.f8193d = viewInflate;
            tabBarDecoratorDelegate.f8192c = viewInflate == null ? null : (RemoteImageView) viewInflate.findViewById(2131363367);
        } else {
            if (i11 == tabBarDecoratorDelegate.f8199j) {
                String str2 = feedIconConfig.showRedPoint;
                if (str2 == null || !str2.equals("true")) {
                    return;
                }
                View viewInflate2 = layoutInflater.inflate(2131559056, (ViewGroup) null);
                tabBarDecoratorDelegate.f8193d = viewInflate2;
                if (viewInflate2 == null) {
                    return;
                }
                viewInflate2.setVisibility(0);
                navigationBarItemViewFindItemView.addView(tabBarDecoratorDelegate.f8193d);
                tabBarDecoratorDelegate.k(feedIconConfig);
                View view = tabBarDecoratorDelegate.f8193d;
                if (view == null) {
                    return;
                }
                view.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpresshd.home.manager.q0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i10) {
                            case 0:
                                TabBarDecoratorDelegate.a((TabBarDecoratorDelegate) tabBarDecoratorDelegate, view2);
                                break;
                            case 1:
                                VideoFragment videoFragment = (VideoFragment) tabBarDecoratorDelegate;
                                if (videoFragment.getActivity() != null) {
                                    com.aliexpress.service.utils.a.u(videoFragment.getActivity());
                                }
                                break;
                            default:
                                SkyCreatePasskeyActivity.o((SkyCreatePasskeyActivity) tabBarDecoratorDelegate, view2);
                                break;
                        }
                    }
                });
                return;
            }
            View viewInflate3 = layoutInflater.inflate(2131559055, (ViewGroup) null);
            tabBarDecoratorDelegate.f8193d = viewInflate3;
            tabBarDecoratorDelegate.f8192c = viewInflate3 == null ? null : (RemoteImageView) viewInflate3.findViewById(2131363367);
        }
        View view2 = tabBarDecoratorDelegate.f8193d;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(4);
        navigationBarItemViewFindItemView.addView(tabBarDecoratorDelegate.f8193d);
        tabBarDecoratorDelegate.k(feedIconConfig);
        if (i11 != 1) {
            RemoteImageView remoteImageView = tabBarDecoratorDelegate.f8192c;
            ViewGroup.LayoutParams layoutParams = remoteImageView != null ? remoteImageView.getLayoutParams() : null;
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            eq0.a aVar = tabBarDecoratorDelegate.f8191b;
            int iA = com.aliexpress.service.utils.a.a(aVar, 8.0f);
            int i12 = com.aliexpress.service.utils.a.i(aVar) / 5;
            int height = bottomNavigationView.getHeight() - (iA * 2);
            if (i12 >= height) {
                i12 = height;
            }
            layoutParams2.width = i12;
            layoutParams2.height = i12;
            RemoteImageView remoteImageView2 = tabBarDecoratorDelegate.f8192c;
            if (remoteImageView2 != null) {
                remoteImageView2.setLayoutParams(layoutParams2);
            }
        }
        navigationBarItemViewFindItemView.removeView(tabBarDecoratorDelegate.f8194e);
        IconToolTip iconToolTip = tabBarDecoratorDelegate.f8196g;
        if (iconToolTip != null) {
            iconToolTip.b.close();
        }
        RemoteImageView remoteImageView3 = tabBarDecoratorDelegate.f8192c;
        if (remoteImageView3 != null) {
            remoteImageView3.setLoadOriginal(true);
        }
        RemoteImageView remoteImageView4 = tabBarDecoratorDelegate.f8192c;
        if (remoteImageView4 != null) {
            remoteImageView4.setImageLoadListener(new s0(tabBarDecoratorDelegate, navigationBarItemViewFindItemView, objectRef));
        }
        RemoteImageView remoteImageView5 = tabBarDecoratorDelegate.f8192c;
        if (remoteImageView5 != null) {
            remoteImageView5.load(str);
        }
        RemoteImageView remoteImageView6 = tabBarDecoratorDelegate.f8192c;
        if (remoteImageView6 == null) {
            return;
        }
        remoteImageView6.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpresshd.home.manager.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                switch (i10) {
                    case 0:
                        TabBarDecoratorDelegate.b((TabBarDecoratorDelegate) tabBarDecoratorDelegate, view3);
                        break;
                    case 1:
                        AmountSummaryDialogFragment.Q2((AmountSummaryDialogFragment) tabBarDecoratorDelegate, view3);
                        break;
                    case 2:
                        VideoFragment videoFragment = (VideoFragment) tabBarDecoratorDelegate;
                        if (videoFragment.getActivity() != null) {
                            videoFragment.N.setVisibility(8);
                            videoFragment.getActivity().getSharedPreferences("photo_picker_prefs", 0).edit().putLong("photo_picker_access_banner_dismiss_time", System.currentTimeMillis()).apply();
                            break;
                        }
                        break;
                    case 3:
                        AEPaymentBaseFragment2.p3(view3, (AEPaymentBaseFragment2) tabBarDecoratorDelegate);
                        break;
                    default:
                        SkyCreatePasskeyActivity.x((SkyCreatePasskeyActivity) tabBarDecoratorDelegate, view3);
                        break;
                }
            }
        });
    }

    public final void e(@NotNull Fragment fragment, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "570169193")) {
            iSurgeon.surgeon$dispatch("570169193", new Object[]{this, Integer.valueOf(i10), fragment});
            return;
        }
        kotlin.jvm.internal.i.f(fragment, "currentFragment");
        if (com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isNewChoiceHome()) {
            DefaultBottomBarDecorator defaultBottomBarDecorator = this.f8201l;
            if (defaultBottomBarDecorator == null) {
                return;
            }
            defaultBottomBarDecorator.b(i10);
            return;
        }
        if (!UgcAdapterServiceFinder.INSTANCE.isUgcModuleInstalled()) {
            System.err.println("ugc_aab, TabBarDecoratorDelegate disable publish btn for feed tab");
            return;
        }
        int selectedItemId = this.f8190a.getSelectedItemId();
        a0 a0Var = this.f8200k;
        if (selectedItemId == 2131365184 || i10 != 2131365184) {
            a0Var.d(i10);
        } else {
            a0Var.c(ContextCompat.c.b(this.f8191b, 2131232601), fragment);
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-218262933")) {
            iSurgeon.surgeon$dispatch("-218262933", new Object[]{this, 2131365184});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1492717967")) {
            iSurgeon2.surgeon$dispatch("-1492717967", new Object[]{this, 2131365184});
            return;
        }
        BottomNavigationView bottomNavigationView = this.f8190a;
        NavigationBarItemView navigationBarItemViewFindItemView = bottomNavigationView.findItemView(2131365184);
        if (navigationBarItemViewFindItemView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365184);
        if (!dq0.g.x()) {
            navigationBarItemViewFindItemView.setLargeLabelTextSize(0, this.f8195f);
            navigationBarItemViewFindItemView.setSmallLabelTextSize(0, this.f8195f);
            navigationBarItemViewFindItemView.setIconVisibility(0);
        }
        navigationBarItemViewFindItemView.removeView(this.f8193d);
        FrameLayout frameLayout = (FrameLayout) navigationBarItemViewFindItemView.findViewById(2131363535);
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            navigationBarItemViewFindItemView.removeView(frameLayout);
        }
        this.f8192c = null;
        IconToolTip iconToolTip = this.f8196g;
        if (iconToolTip == null) {
            return;
        }
        iconToolTip.b.close();
    }

    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615281738")) {
            iSurgeon.surgeon$dispatch("-615281738", new Object[]{this});
            return;
        }
        DefaultBottomBarDecorator defaultBottomBarDecorator = this.f8201l;
        if (defaultBottomBarDecorator == null) {
            return;
        }
        defaultBottomBarDecorator.d();
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1734720796")) {
            iSurgeon.surgeon$dispatch("-1734720796", new Object[]{this});
            return;
        }
        DefaultBottomBarDecorator defaultBottomBarDecorator = this.f8201l;
        if (defaultBottomBarDecorator == null) {
            return;
        }
        defaultBottomBarDecorator.a();
    }

    public final boolean i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1418976288")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1418976288", new Object[]{this})).booleanValue();
        }
        DefaultBottomBarDecorator defaultBottomBarDecorator = this.f8201l;
        if (defaultBottomBarDecorator == null) {
            return false;
        }
        return defaultBottomBarDecorator.f();
    }

    public final void j() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1600706727")) {
            iSurgeon.surgeon$dispatch("-1600706727", new Object[]{this});
            return;
        }
        if (f8188o && LottieMenuManager.f8239e.a()) {
            DefaultBottomBarDecorator defaultBottomBarDecorator = this.f8201l;
            if (defaultBottomBarDecorator != null) {
                defaultBottomBarDecorator.g();
            }
            if (defaultBottomBarDecorator == null) {
                return;
            }
            defaultBottomBarDecorator.R();
        }
    }

    public final void k(FeedIconConfig feedIconConfig) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1285290713")) {
            iSurgeon.surgeon$dispatch("1285290713", new Object[]{this, feedIconConfig});
        } else {
            try {
                ke.i.g("show_custom_feed_tab", (Map) JSON.parseObject(JSON.toJSONString(feedIconConfig), new TypeReference<Map<String, ? extends String>>() { // from class: com.alibaba.aliexpresshd.home.manager.TabBarDecoratorDelegate$onFeedIconExposure$kvMap$1
                }, new Feature[0]));
            } catch (Exception unused) {
            }
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "402867315")) {
            iSurgeon.surgeon$dispatch("402867315", new Object[]{this});
            return;
        }
        if (x40.c.a.i("enableFeedConfigPreload", false)) {
            y.d().e();
            IUgcAdapterService iUgcAdapterServiceFindInFeature$default = UgcAdapterServiceFinder.findInFeature$default(UgcAdapterServiceFinder.INSTANCE, false, 1, (Object) null);
            if (iUgcAdapterServiceFindInFeature$default == null) {
                return;
            }
            iUgcAdapterServiceFindInFeature$default.getTabConfig(new b());
        }
    }

    public final void m(final int i10, @NotNull final MenuItem menuItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "858008834")) {
            iSurgeon.surgeon$dispatch("858008834", new Object[]{this, menuItem, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(menuItem, "item");
        if (x40.e.a.q()) {
            dh0.o.b.b(new Runnable() { // from class: com.alibaba.aliexpresshd.home.manager.p0
                @Override // java.lang.Runnable
                public final void run() {
                    TabBarDecoratorDelegate.c(this.f8287a, menuItem, i10);
                }
            });
            return;
        }
        DefaultBottomBarDecorator defaultBottomBarDecorator = this.f8201l;
        if (defaultBottomBarDecorator == null) {
            return;
        }
        defaultBottomBarDecorator.e(i10, menuItem);
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2007249789")) {
            iSurgeon.surgeon$dispatch("-2007249789", new Object[]{this});
            return;
        }
        DefaultBottomBarDecorator defaultBottomBarDecorator = this.f8201l;
        if (defaultBottomBarDecorator == null) {
            return;
        }
        defaultBottomBarDecorator.q0();
    }

    public final void o() {
        DefaultBottomBarDecorator defaultBottomBarDecorator;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1795564622")) {
            iSurgeon.surgeon$dispatch("1795564622", new Object[]{this});
        } else {
            if (!this.f8202m || (defaultBottomBarDecorator = this.f8201l) == null) {
                return;
            }
            defaultBottomBarDecorator.c();
        }
    }

    @Override // androidx.p002lifecycle.f0
    public final void onChanged(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-83434996")) {
            iSurgeon.surgeon$dispatch("-83434996", new Object[]{this, jSONObject2});
        }
    }

    public final void p(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1243056400")) {
            iSurgeon.surgeon$dispatch("1243056400", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f8202m = z10;
        }
    }
}
