package com.alibaba.aliexpresshd.home.ui;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.d1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.z0;
import androidx.window.core.ExperimentalWindowApi;
import anetwork.channel.aidl.DefaultFinishEvent;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpress.aeui.countdownview.AECountDownTimerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.manager.TabBarDecoratorDelegate;
import com.alibaba.aliexpresshd.home.manager.lottie.LottieMenuManager;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.aliexpresshd.home.ui.view.ActivityTabMainNew;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.taffy.bus.annotation.Subscribe;
import com.aliexpress.adc.module.service.IAdcService;
import com.aliexpress.adc.sre.white.WhiteDetectConfig;
import com.aliexpress.adc.sre.white.WhiteScreenDetectorV2;
import com.aliexpress.anc.core.container.source.DataSourceCallbackManager;
import com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage;
import com.aliexpress.android.aehome.page.NewHomeFragment;
import com.aliexpress.android.aehome.page.preload.HomeFirstScreenRequester;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiSearchImgResultCallback;
import com.aliexpress.android.globalhouyiadapter.service.pojo.GlobalHouyiMainPageViewModel;
import com.aliexpress.android.moduleaidetail.ui.toolbar.AIDetailToolbarHelper;
import com.aliexpress.android.moduleaisku.viewmodel.AISkuPanelViewModel;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitDownloadFontTask;
import com.aliexpress.app.init.tasks.InitSky;
import com.aliexpress.common.util.TimeTracer;
import com.aliexpress.component.ship.service.pojo.SelectedShippingInfo;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.framework.inject.cart.IShoppingCartDIService;
import com.aliexpress.global.arch.material.enhanced.bottomnavigation.BottomNavigationView;
import com.aliexpress.global.arch.material.enhanced.navigation.NavigationBarItemView;
import com.aliexpress.module.addon.anc.engine.ANCAddOnBaseViewModel;
import com.aliexpress.module.cart.dynamic_island.DynamicIslandImpl;
import com.aliexpress.module.home.kr.anc.tab.ANCHomeTabViewPagerFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.home.kr.tab.KRHomeViewPagerFragment;
import com.aliexpress.module.home.service.IHomeBottomTabNavController;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.message.service.IMessageService;
import com.aliexpress.module.myae.MyAEBaseFragment;
import com.aliexpress.module.navigation.AEExecutor;
import com.aliexpress.module.navigation.service.INavigationService;
import com.aliexpress.module.placeorder.biz.ui.DxNetOnActivity;
import com.aliexpress.module.placeorder.engine.galaxy.GalaxyPlaceOrderEngine;
import com.aliexpress.module.qrcode.view.QRScanActivity;
import com.aliexpress.module.shopcart.service.IShopCartService;
import com.aliexpress.module.ugc.adapter.service.IUgcAdapterService;
import com.aliexpress.module.ugc.adapter.service.UgcAdapterServiceFinder;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.nav.NavRegionConfiguration;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.track.TrackHelper;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@PopLayer.PopupAllowedFromFragment
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\b\u0007\u0018\u0000 F2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001GB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\bJ\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001d2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001d2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0016¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\u000bH\u0016¢\u0006\u0004\b*\u0010\bJ\u0011\u0010+\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b-\u0010,J)\u00101\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u001d2\b\u00100\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000bH\u0014¢\u0006\u0004\b3\u0010\bJ\u000f\u00104\u001a\u00020\u000bH\u0015¢\u0006\u0004\b4\u0010\bJ\u000f\u00105\u001a\u00020\u000bH\u0014¢\u0006\u0004\b5\u0010\bJ\u0017\u00108\u001a\u00020\u000b2\u0006\u00107\u001a\u000206H\u0007¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0010H\u0014¢\u0006\u0004\b:\u0010\u0017J\u000f\u0010;\u001a\u00020\u001dH\u0014¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000bH\u0016¢\u0006\u0004\b=\u0010\bJ/\u0010B\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u001d2\u000e\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0>2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020%H\u0016¢\u0006\u0004\bD\u0010,J\u000f\u0010E\u001a\u00020\u000bH\u0016¢\u0006\u0004\bE\u0010\b¨\u0006H"}, d2 = {"Lcom/alibaba/aliexpresshd/home/ui/MainActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Lf61/b$a;", "Lcom/aliexpress/module/home/service/IHomeBottomTabNavController;", "Leq0/a;", "Lue/a;", "Lcom/alibaba/aliexpresshd/home/ui/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", CodeInputView.EMPTY_TEXT, "hasFocus", "onWindowFocusChanged", "(Z)V", "outState", "onSaveInstanceState", "needSpmTrack", "()Z", "setinitialized", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", CodeInputView.EMPTY_TEXT, "position", "Landroid/graphics/drawable/Drawable;", "drawable", "refreshItem", "(ILandroid/graphics/drawable/Drawable;)V", "p0", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, "p1", "onPermissionsDenied", "(ILjava/util/List;)V", "onPermissionsGranted", "onBackPressed", "getPage", "()Ljava/lang/String;", "getSPM_B", "requestCode", "resultCode", AHEScrollableLayout.MSG_PROPERTY_data, "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "onResume", "onPause", "Ldh/m;", "event", "onEventMainThread", "(Ldh/m;)V", "needMaxStackSizeControl", "getMaxStackSize", "()I", "recreateMainUI", CodeInputView.EMPTY_TEXT, "permissions", CodeInputView.EMPTY_TEXT, "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "getSubareaName", "updateStatusBarState", "Companion", "a", "home-entrance_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"RestrictedApi"})
@NavRegionConfiguration(isHomePage = true, region = "GLOBAL")
public final class MainActivity extends AEBasicActivity implements f61.b.a, IHomeBottomTabNavController, eq0.a, ue.a, b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String MY_LOG_TAG = "MainActivity";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f8472s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public TabBarDecoratorDelegate f8476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.alibaba.aliexpresshd.home.manager.t f8477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Fragment f8478e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public BottomNavigationView f8480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public Fragment f8481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public com.alibaba.aliexpresshd.home.manager.p f8482i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public Boolean f8486m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public String f8487n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8488o;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final String[] f8471r = {"android.permission.READ_PHONE_STATE"};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f8473t = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 13.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SparseArray<Fragment> f8474a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Handler f8475b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8479f = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public String f8483j = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public String f8484k = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final ArrayList f8485l = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final kotlin.e f8489p = kotlin.f.b(new kv1.a<com.alibaba.aliexpresshd.home.manager.c0>() { // from class: com.alibaba.aliexpresshd.home.ui.MainActivity$mHomeSubscriber$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.FragmentActivity, com.alibaba.aliexpresshd.home.ui.MainActivity] */
        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final com.alibaba.aliexpresshd.home.manager.c0 m186invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "106345072")) {
                return (com.alibaba.aliexpresshd.home.manager.c0) iSurgeon.surgeon$dispatch("106345072", new Object[]{this});
            }
            ?? r1 = this.this$0;
            return new com.alibaba.aliexpresshd.home.manager.c0(r1, r1.f8482i);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final u0 f8490q = new u0();

    /* JADX INFO: renamed from: com.alibaba.aliexpresshd.home.ui.MainActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1448947500") ? ((Integer) iSurgeon.surgeon$dispatch("1448947500", new Object[]{this})).intValue() : MainActivity.f8473t;
        }
    }

    public static void A(MainActivity mainActivity, EventBean eventBean) {
        TabBarDecoratorDelegate tabBarDecoratorDelegate;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339039205")) {
            iSurgeon.surgeon$dispatch("339039205", new Object[]{mainActivity, eventBean});
            return;
        }
        kotlin.jvm.internal.i.f(mainActivity, "this$0");
        if ("home_event_ui_interactive_no_delay".equals(eventBean.getEventName()) && 100 == eventBean.getEventId()) {
            mainActivity.p0();
            if (!LottieMenuManager.f8239e.b() || (tabBarDecoratorDelegate = mainActivity.f8476c) == null) {
                return;
            }
            tabBarDecoratorDelegate.j();
        }
    }

    public static void C(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-446357861")) {
            iSurgeon.surgeon$dispatch("-446357861", new Object[]{mainActivity});
            return;
        }
        kotlin.jvm.internal.i.f(mainActivity, "this$0");
        BottomNavigationView bottomNavigationView = mainActivity.f8480g;
        if (bottomNavigationView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365182);
    }

    public static void D(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-82674145")) {
            iSurgeon.surgeon$dispatch("-82674145", new Object[]{mainActivity});
        } else {
            kotlin.jvm.internal.i.f(mainActivity, "this$0");
            mainActivity.W();
        }
    }

    public static void E(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1215864738")) {
            iSurgeon.surgeon$dispatch("-1215864738", new Object[]{mainActivity});
        } else {
            kotlin.jvm.internal.i.f(mainActivity, "this$0");
            mainActivity.W();
        }
    }

    public static void F(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-794864023")) {
            iSurgeon.surgeon$dispatch("-794864023", new Object[]{mainActivity});
            return;
        }
        Object systemService = mainActivity.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningTaskInfo> runningTasks = activityManager == null ? null : activityManager.getRunningTasks(1);
        List<ActivityManager.RunningTaskInfo> list = runningTasks;
        if (list == null || list.isEmpty()) {
            return;
        }
        ComponentName componentName = runningTasks.get(0).topActivity;
        String className = componentName != null ? componentName.getClassName() : null;
        if (runningTasks.get(0).numActivities == 1) {
            if ((className != null && kotlin.text.w.u(className, "PlaceholderActivity", false)) || mainActivity.isFinishing()) {
                return;
            }
            mainActivity.startActivity(new Intent((Context) mainActivity, (Class<?>) PlaceholderActivity.class));
        }
    }

    public static void G() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1168780955")) {
            iSurgeon.surgeon$dispatch("-1168780955", new Object[0]);
        } else {
            ke.i.f("Home", "Page_CategoryTab_Exposure", null);
        }
    }

    public static void H(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "697887306")) {
            iSurgeon.surgeon$dispatch("697887306", new Object[]{mainActivity});
            return;
        }
        kotlin.jvm.internal.i.f(mainActivity, "this$0");
        TabBarDecoratorDelegate tabBarDecoratorDelegate = mainActivity.f8476c;
        if (tabBarDecoratorDelegate == null) {
            return;
        }
        tabBarDecoratorDelegate.l();
    }

    public static void J(Intent intent, MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "47462202")) {
            iSurgeon.surgeon$dispatch("47462202", new Object[]{intent, mainActivity});
            return;
        }
        kotlin.jvm.internal.i.f(mainActivity, "this$0");
        if (!com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isNewChoiceHome()) {
            BottomNavigationView bottomNavigationView = mainActivity.f8480g;
            if (bottomNavigationView == null) {
                return;
            }
            bottomNavigationView.setSelectedItemId(2131365184);
            return;
        }
        intent.putExtra("home_mall_tab", "feed");
        BottomNavigationView bottomNavigationView2 = mainActivity.f8480g;
        if (bottomNavigationView2 != null) {
            bottomNavigationView2.setSelectedItemId(2131365186);
        }
        dq0.d dVar = mainActivity.f8478e;
        if (dVar == null) {
            kotlin.jvm.internal.i.o("currentFragment");
            throw null;
        }
        dq0.d dVar2 = dVar instanceof dq0.d ? dVar : null;
        if (dVar2 == null) {
            return;
        }
        dVar2.routeTab("feed");
    }

    public static void L(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1579548454")) {
            iSurgeon.surgeon$dispatch("-1579548454", new Object[]{mainActivity});
        } else {
            kotlin.jvm.internal.i.f(mainActivity, "this$0");
            Nav.d(mainActivity).z("https://msg.aliexpress.com/buyerMsgList.htm");
        }
    }

    public static void N(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1509444601")) {
            iSurgeon.surgeon$dispatch("-1509444601", new Object[]{mainActivity});
        } else {
            kotlin.jvm.internal.i.f(mainActivity, "this$0");
            mainActivity.W();
        }
    }

    public static void O(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582228249")) {
            iSurgeon.surgeon$dispatch("1582228249", new Object[]{mainActivity});
            return;
        }
        kotlin.jvm.internal.i.f(mainActivity, "this$0");
        BottomNavigationView bottomNavigationView = mainActivity.f8480g;
        if (bottomNavigationView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365186);
    }

    public static void R() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693239992")) {
            iSurgeon.surgeon$dispatch("-1693239992", new Object[0]);
        } else {
            t0.f8553a.f();
        }
    }

    public static void T(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449037656")) {
            iSurgeon.surgeon$dispatch("449037656", new Object[]{mainActivity});
            return;
        }
        kotlin.jvm.internal.i.f(mainActivity, "this$0");
        BottomNavigationView bottomNavigationView = mainActivity.f8480g;
        if (bottomNavigationView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365181);
    }

    public static void U(MainActivity mainActivity, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-588701306")) {
            iSurgeon.surgeon$dispatch("-588701306", new Object[]{mainActivity, bool});
        } else {
            kotlin.jvm.internal.i.e(bool, "it");
            mainActivity.f8487n = bool.booleanValue() ? "scene_home_page_launch" : CodeInputView.EMPTY_TEXT;
        }
    }

    public static boolean V(MainActivity mainActivity, MenuItem menuItem) {
        com.alibaba.aliexpresshd.home.manager.p pVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-654256667")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-654256667", new Object[]{mainActivity, menuItem})).booleanValue();
        }
        kotlin.jvm.internal.i.f(mainActivity, "this$0");
        kotlin.jvm.internal.i.f(menuItem, "it");
        if (menuItem.getItemId() != 2131365186) {
            o40.j jVar = o40.j.a;
            jVar.C1(jVar.q(), mainActivity.Z(menuItem.getItemId()));
        }
        TabBarDecoratorDelegate tabBarDecoratorDelegate = mainActivity.f8476c;
        if (tabBarDecoratorDelegate != null) {
            tabBarDecoratorDelegate.m(mainActivity.f8479f, menuItem);
        }
        if (menuItem.getItemId() == 2131365182 && (pVar = mainActivity.f8482i) != null) {
            pVar.i();
        }
        if (menuItem.getItemId() == 2131365181) {
            IShoppingCartDIService iShoppingCartDIService = (IShoppingCartDIService) com.alibaba.droid.ripper.c.getServiceInstance(IShoppingCartDIService.class);
            if (!iShoppingCartDIService.addToCartNeedLogin() || (iShoppingCartDIService.addToCartNeedLogin() && j61.a.b().k())) {
                return mainActivity.n0(menuItem.getItemId());
            }
            bg0.a.c(mainActivity, (HashMap) null, new z(mainActivity));
            return false;
        }
        if (menuItem.getItemId() != 2131365183) {
            boolean zN0 = mainActivity.n0(menuItem.getItemId());
            if (menuItem.getItemId() == 2131365188) {
                b.b.b("AENJMyAERefreshDataNotification", 19993, EventCenter.b());
            }
            return zN0;
        }
        com.alibaba.aliexpresshd.home.manager.t tVar = mainActivity.f8477d;
        if (tVar == null) {
            kotlin.jvm.internal.i.o("choiceTabFragmentManager");
            throw null;
        }
        if (!tVar.f() || j61.a.b().k()) {
            return mainActivity.n0(menuItem.getItemId());
        }
        bg0.a.c(mainActivity, (HashMap) null, new a0(mainActivity));
        return false;
    }

    public static void n(MainActivity mainActivity, Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136606095")) {
            iSurgeon.surgeon$dispatch("2136606095", new Object[]{mainActivity, bundle});
        } else {
            kotlin.jvm.internal.i.f(mainActivity, "this$0");
            mainActivity.h0(bundle);
        }
    }

    public static void o(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-983978565")) {
            iSurgeon.surgeon$dispatch("-983978565", new Object[]{mainActivity});
            return;
        }
        if (mainActivity.f8481h == null) {
            com.aliexpress.module.myae.b bVar = com.aliexpress.module.myae.b.a;
            if (bVar.c()) {
                MyAEBaseFragment myAEBaseFragmentD = bVar.d(mainActivity.Y());
                mainActivity.f8481h = myAEBaseFragmentD;
                if (myAEBaseFragmentD instanceof MyAEBaseFragment) {
                    if (myAEBaseFragmentD == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.aliexpress.module.myae.MyAEBaseFragment");
                    }
                    myAEBaseFragmentD.F2(mainActivity);
                }
            }
        }
    }

    public static void p(MainActivity mainActivity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-156818798")) {
            iSurgeon.surgeon$dispatch("-156818798", new Object[]{mainActivity, str});
        } else {
            kotlin.jvm.internal.i.f(mainActivity, "this$0");
            mainActivity.o0(str);
        }
    }

    public static void q(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1750183746")) {
            iSurgeon.surgeon$dispatch("1750183746", new Object[]{mainActivity});
        } else {
            kotlin.jvm.internal.i.f(mainActivity, "this$0");
            mainActivity.e0();
        }
    }

    public static void r(IGlobalHouyiFacadeService iGlobalHouyiFacadeService, MainActivity mainActivity, Boolean bool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1959227440")) {
            iSurgeon.surgeon$dispatch("-1959227440", new Object[]{iGlobalHouyiFacadeService, mainActivity, bool});
            return;
        }
        kotlin.jvm.internal.i.f(mainActivity, "this$0");
        if (kotlin.jvm.internal.i.a(bool, Boolean.FALSE)) {
            if (iGlobalHouyiFacadeService != null) {
                iGlobalHouyiFacadeService.log(MY_LOG_TAG, "triggerGlobalHouyiPop, enableGlobalHouyi, screenAnimated == false, invokeGlobalHouyiPopLogic", new Object[0]);
            }
            mainActivity.e0();
        }
    }

    public static WindowInsetsCompat s(MainActivity mainActivity, View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "144980317")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("144980317", new Object[]{mainActivity, view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "$noName_0");
        o1.b bVarF = windowInsetsCompat.f1911a.f(7);
        kotlin.jvm.internal.i.e(bVarF, "windowInsets.getInsets(W…Compat.Type.systemBars())");
        int i10 = bVarF.f14918d;
        mainActivity.f8488o = i10;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1030435915")) {
            iSurgeon2.surgeon$dispatch("1030435915", new Object[]{mainActivity, Integer.valueOf(i10)});
        } else {
            int dimensionPixelSize = mainActivity.getResources().getDimensionPixelSize(2131165983);
            View viewFindViewById = mainActivity.findViewById(2131365176);
            if (viewFindViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = dimensionPixelSize + i10;
                    viewFindViewById.setLayoutParams(layoutParams);
                }
                viewFindViewById.setPadding(0, 0, 0, i10);
            }
            mainActivity.j0(2131366683, i10);
            mainActivity.j0(2131363800, com.aliexpress.service.utils.a.a(mainActivity, 54.0f) + i10);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1821537156")) {
            iSurgeon3.surgeon$dispatch("1821537156", new Object[]{mainActivity});
            return windowInsetsCompat;
        }
        View viewFindViewById2 = mainActivity.findViewById(2131363641);
        if (viewFindViewById2 != null) {
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
            FrameLayout.LayoutParams layoutParams3 = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                layoutParams3.bottomMargin = mainActivity.f8479f == 2131365183 ? mainActivity.f8488o : mainActivity.f8488o + com.aliexpress.service.utils.a.a(mainActivity, 54.0f);
                viewFindViewById2.setLayoutParams(layoutParams3);
                return windowInsetsCompat;
            }
        }
        return windowInsetsCompat;
    }

    public static void t(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-629766063")) {
            iSurgeon.surgeon$dispatch("-629766063", new Object[]{mainActivity});
            return;
        }
        dq0.c cVar = mainActivity.f8478e;
        if (cVar == null) {
            kotlin.jvm.internal.i.o("currentFragment");
            throw null;
        }
        boolean z10 = cVar instanceof dq0.c;
        if (z10) {
            dq0.c cVar2 = z10 ? cVar : null;
            if (cVar2 == null) {
                return;
            }
            cVar2.setHomeDetainState(true);
        }
    }

    public static void u(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-606243703")) {
            iSurgeon.surgeon$dispatch("-606243703", new Object[]{mainActivity});
            return;
        }
        kotlin.jvm.internal.i.f(mainActivity, "this$0");
        try {
            FragmentManager supportFragmentManager = mainActivity.getSupportFragmentManager();
            supportFragmentManager.x(true);
            supportFragmentManager.C();
        } catch (Exception e10) {
            e10.printStackTrace();
            o40.h hVar = o40.h.a;
            String strC0 = o40.j.a.c0();
            if (hVar.c()) {
                StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(strC0, ": ");
                sbB.append(kotlin.jvm.internal.i.l(e10.getMessage(), "MainActivity executePendingTransactions error: "));
                System.out.println((Object) sbB.toString());
                if (hVar.d()) {
                    hVar.a().add(kotlin.jvm.internal.i.l(e10.getMessage(), "MainActivity executePendingTransactions error: "));
                }
            }
        }
    }

    public static void v(final MainActivity mainActivity, EventBean eventBean) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1327038917")) {
            iSurgeon.surgeon$dispatch("1327038917", new Object[]{mainActivity, eventBean});
        } else {
            mainActivity.f8475b.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.r
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            MainActivity.o((MainActivity) mainActivity);
                            break;
                        default:
                            KRHomeFragmentV5.d3((KRHomeFragmentV5) mainActivity);
                            break;
                    }
                }
            });
            EventCenter.b().f(mainActivity);
        }
    }

    public static void w(MainActivity mainActivity, EventBean eventBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826534277")) {
            iSurgeon.surgeon$dispatch("-1826534277", new Object[]{mainActivity, eventBean});
            return;
        }
        kotlin.jvm.internal.i.f(mainActivity, "this$0");
        if ("on_first_time_get_popx_data_event".equals(eventBean.getEventName()) && 1111 == eventBean.getEventId()) {
            mainActivity.f8485l.remove(mainActivity);
            EventCenter.b().f(mainActivity);
            if (mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                return;
            }
            com.aliexpress.module.launcher.monitor.util.a.d(MY_LOG_TAG, "subscribePopxDataGet, triggerGlobalHouyiPop", new Object[0]);
            mainActivity.p0();
        }
    }

    public static void x(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "686832732")) {
            iSurgeon.surgeon$dispatch("686832732", new Object[]{mainActivity});
            return;
        }
        kotlin.jvm.internal.i.f(mainActivity, "this$0");
        BottomNavigationView bottomNavigationView = mainActivity.f8480g;
        if (bottomNavigationView == null) {
            return;
        }
        bottomNavigationView.setSelectedItemId(2131365188);
    }

    public static void y(MainActivity mainActivity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1945911965")) {
            iSurgeon.surgeon$dispatch("1945911965", new Object[]{mainActivity});
        } else {
            kotlin.jvm.internal.i.f(mainActivity, "this$0");
            mainActivity.W();
        }
    }

    public static WindowInsetsCompat z(View view, WindowInsetsCompat windowInsetsCompat) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2101114064")) {
            return (WindowInsetsCompat) iSurgeon.surgeon$dispatch("2101114064", new Object[]{view, windowInsetsCompat});
        }
        kotlin.jvm.internal.i.f(view, "$noName_0");
        return WindowInsetsCompat.f1910b;
    }

    public final void W() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883325423")) {
            iSurgeon.surgeon$dispatch("1883325423", new Object[]{this});
            return;
        }
        u40.b bVar = (Fragment) this.f8474a.get(2131365186);
        if (bVar instanceof u40.b) {
            bVar.addPoplayerObserver();
        }
    }

    public final void X(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1238289400")) {
            iSurgeon.surgeon$dispatch("-1238289400", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f8475b.postDelayed(new b9.a(this, 1), 5000L);
        }
    }

    public final Bundle Y() {
        Uri data;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1370387546")) {
            return (Bundle) iSurgeon.surgeon$dispatch("-1370387546", new Object[]{this});
        }
        Bundle bundle = new Bundle();
        try {
            Intent intent = getIntent();
            String string2 = null;
            if ((intent == null ? null : intent.getStringExtra("type")) != null) {
                bundle.putString("type", intent.getStringExtra("type"));
            }
            if (intent != null && (data = intent.getData()) != null && (string = data.toString()) != null && kotlin.text.w.u(string, "index", false)) {
                Uri data2 = intent.getData();
                if (data2 != null) {
                    string2 = data2.toString();
                }
                bundle.putString("url", string2);
                return bundle;
            }
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.d(CodeInputView.EMPTY_TEXT, e10, new Object[0]);
        }
        return bundle;
    }

    public final String Z(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1684748387")) {
            return (String) iSurgeon.surgeon$dispatch("1684748387", new Object[]{this, Integer.valueOf(i10)});
        }
        if (i10 == 2131365186) {
            return "Home";
        }
        if (i10 == 2131365182) {
            return "Category_MainPage";
        }
        if (i10 == 2131365183) {
            return "ChoiceTab";
        }
        if (i10 == 2131365181) {
            return "Cart";
        }
        return i10 == 2131365188 ? "MyAE" : CodeInputView.EMPTY_TEXT;
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1699434501")) {
            iSurgeon.surgeon$dispatch("-1699434501", new Object[]{this});
        }
    }

    public final boolean a0(final Intent intent) {
        Uri data;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1284042061")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1284042061", new Object[]{this, intent})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2113656358")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-2113656358", new Object[]{this, intent})).booleanValue();
        }
        String string = null;
        if (intent != null && (data = intent.getData()) != null) {
            string = data.toString();
        }
        Handler handler = this.f8475b;
        if (string != null && kotlin.text.w.u(string, "feed", false)) {
            handler.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.v
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            MainActivity.J((Intent) intent, (MainActivity) this);
                            break;
                        case 1:
                            ANCAddOnBaseViewModel.P0((ANCAddOnBaseViewModel) intent, (com.aliexpress.module.addon.anc.engine.b) this);
                            break;
                        case 2:
                            com.aliexpress.sky.user.ui.newloginandregister.view.q0.c((SkyLoginOrRegisterFragment) intent, (LoginInfo) this);
                            break;
                        default:
                            nr0.f.a.a((String) intent, (b61.b) this);
                            break;
                    }
                }
            });
            return false;
        }
        if (string != null && kotlin.text.w.u(string, "shopcart", false)) {
            handler.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.w
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            MainActivity.T((MainActivity) this);
                            break;
                        case 1:
                            WhiteDetectConfig.q((Map) this);
                            break;
                        default:
                            com.aliexpress.module.cart.dynamic_island.g.K2((RemoteImageView) this);
                            break;
                    }
                }
            });
            return false;
        }
        if (string != null && kotlin.text.w.u(string, "home", false)) {
            handler.post(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.x
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            MainActivity.O((MainActivity) this);
                            break;
                        case 1:
                            WhiteScreenDetectorV2.a((WhiteScreenDetectorV2) this);
                            break;
                        case 2:
                            InitSky.c((Context) this);
                            break;
                        case 3:
                            QRScanActivity qRScanActivity = (QRScanActivity) this;
                            if (!qRScanActivity.h) {
                                qRScanActivity.f.setVisibility(0);
                                qRScanActivity.g.setVisibility(0);
                            }
                            break;
                        default:
                            ((vg0.d.b) this).c();
                            break;
                    }
                }
            });
            return true;
        }
        if (string != null && kotlin.text.w.u(string, "messages", false)) {
            handler.post(new androidx.p001activity.g(this, 1));
            return false;
        }
        if ((string != null && kotlin.text.w.u(string, "/category.html", false)) || (string != null && kotlin.text.w.u(string, "/calp-plus/index.html", false))) {
            handler.post(new y(this, 0));
            return false;
        }
        if (string != null && kotlin.text.w.u(string, "choiceTab", false)) {
            if (com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isNewChoiceHome()) {
                BottomNavigationView bottomNavigationView = this.f8480g;
                if (bottomNavigationView == null) {
                    return false;
                }
                bottomNavigationView.setSelectedItemId(2131365183);
                return false;
            }
        } else if ((string != null && kotlin.text.w.u(string, "/account/index.html", false)) || (string != null && kotlin.text.w.u(string, "index", false))) {
            handler.post(new e(this, 0));
            return false;
        }
        return true;
    }

    public final void b0() {
        Uri data;
        String string;
        Uri data2;
        String string2;
        Uri data3;
        String string3;
        Uri data4;
        String string4;
        Uri data5;
        String string5;
        final int i10 = 0;
        int i11 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-19042784")) {
            iSurgeon.surgeon$dispatch("-19042784", new Object[]{this});
            return;
        }
        boolean z10 = getIntent() != null && "android.intent.action.MAIN".equals(getIntent().getAction());
        Intent intent = getIntent();
        com.aliexpress.service.utils.l.a(MY_LOG_TAG, "hotStartUp, intent.action: %s, mainAction: %s", new Object[]{intent == null ? null : intent.getAction(), Boolean.valueOf(z10)});
        if (z10) {
            g0(false);
            X(false);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1144433840")) {
            iSurgeon2.surgeon$dispatch("1144433840", new Object[]{this});
            return;
        }
        Intent intent2 = getIntent();
        Handler handler = this.f8475b;
        if (intent2 != null && (data5 = intent2.getData()) != null && (string5 = data5.toString()) != null && kotlin.text.w.u(string5, "feed", false)) {
            handler.postDelayed(new b40.e(this, 1), 1000L);
            return;
        }
        Intent intent3 = getIntent();
        if (intent3 != null && (data4 = intent3.getData()) != null && (string4 = data4.toString()) != null && kotlin.text.w.u(string4, "index", false)) {
            handler.postDelayed(new com.alibaba.aliexpress.android.search.image.presenter.g(this, i11), 1000L);
            return;
        }
        Intent intent4 = getIntent();
        if (intent4 != null && (data3 = intent4.getData()) != null && (string3 = data3.toString()) != null && kotlin.text.w.u(string3, "shopcart", false)) {
            handler.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.g
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            MainActivity.E((MainActivity) this);
                            break;
                        case 1:
                            InitDownloadFontTask.a((Application) this);
                            break;
                        case 2:
                            FirebaseMessaging.e((FirebaseMessaging) this);
                            break;
                        default:
                            h40.b.a((Ref.ObjectRef) this);
                            break;
                    }
                }
            }, 1000L);
            return;
        }
        Intent intent5 = getIntent();
        if (intent5 != null && (data2 = intent5.getData()) != null && (string2 = data2.toString()) != null && kotlin.text.w.u(string2, "home", false)) {
            W();
            return;
        }
        Intent intent6 = getIntent();
        if (intent6 == null || (data = intent6.getData()) == null || (string = data.toString()) == null || !kotlin.text.w.u(string, "messages", false)) {
            return;
        }
        handler.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.h
            @Override // java.lang.Runnable
            public final void run() {
                Object obj = this;
                switch (i10) {
                    case 0:
                        MainActivity.D((MainActivity) obj);
                        break;
                    case 1:
                        InitDownloadFontTask.b.a((Application) obj);
                        break;
                    case 2:
                        lm1.g.h((lm1.g) obj);
                        break;
                    default:
                        wg1.f fVar = (wg1.f) obj;
                        if (!dh1.a.b(wg1.f.class)) {
                            try {
                                kotlin.jvm.internal.i.f(fVar, "this$0");
                                try {
                                    int i12 = com.facebook.appevents.internal.f.a;
                                    WeakReference weakReference = fVar.a;
                                    View viewB = com.facebook.appevents.internal.f.b((Activity) weakReference.get());
                                    Activity activity = (Activity) weakReference.get();
                                    if (viewB != null && activity != null) {
                                        for (View view : wg1.c.a(viewB)) {
                                            if (!qg1.b.b(view)) {
                                                String strD = wg1.c.d(view);
                                                if (strD.length() > 0 && strD.length() <= 300) {
                                                    HashSet hashSet = wg1.h.e;
                                                    String localClassName = activity.getLocalClassName();
                                                    kotlin.jvm.internal.i.e(localClassName, "activity.localClassName");
                                                    wg1.h.a.b(view, viewB, localClassName);
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception unused) {
                                    return;
                                }
                            } catch (Throwable th2) {
                                dh1.a.a(wg1.f.class, th2);
                            }
                            break;
                        }
                        break;
                }
            }
        }, 1000L);
    }

    public final void c0(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1846378776")) {
            iSurgeon.surgeon$dispatch("-1846378776", new Object[]{this, bundle});
            return;
        }
        BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(2131365176);
        this.f8480g = bottomNavigationView;
        if (bottomNavigationView != null) {
            this.f8476c = new TabBarDecoratorDelegate(this, bottomNavigationView, (FrameLayout) findViewById(2131366683));
        }
        this.f8490q.g(this.f8476c);
        o40.j jVar = o40.j.a;
        jVar.j2("MainCreateMenu");
        TabBarDecoratorDelegate tabBarDecoratorDelegate = this.f8476c;
        if (tabBarDecoratorDelegate != null) {
            tabBarDecoratorDelegate.g();
        }
        TabBarDecoratorDelegate tabBarDecoratorDelegate2 = this.f8476c;
        if (tabBarDecoratorDelegate2 != null) {
            tabBarDecoratorDelegate2.h();
        }
        jVar.i2("MainCreateMenu");
        BottomNavigationView bottomNavigationView2 = this.f8480g;
        if (bottomNavigationView2 != null) {
            bottomNavigationView2.setOnNavigationItemSelectedListener(new n(this));
        }
        com.alibaba.aliexpresshd.home.manager.p pVar = this.f8482i;
        if (pVar != null) {
            pVar.h(this.f8480g);
        }
        com.alibaba.aliexpresshd.home.manager.p pVar2 = this.f8482i;
        if (pVar2 != null) {
            pVar2.l(this.f8480g);
        }
        jVar.j2("MainNavSelectItem");
        if (x40.e.a.q()) {
            dh0.o.b.b(new com.alibaba.aliexpress.android.search.recommend.i(this, bundle, 1));
        } else {
            h0(bundle);
        }
        jVar.i2("MainNavSelectItem");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "41387018")) {
            iSurgeon2.surgeon$dispatch("41387018", new Object[]{this});
            return;
        }
        if (com.aliexpress.service.utils.t.a) {
            hh0.a.d.a().f9321a.execute(new ba0.d(1));
        } else {
            ke.i.f("Home", "Page_CategoryTab_Exposure", null);
        }
        if (((IHomeService) com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class)).isNewChoiceHome()) {
            ke.i.f("Home", "TabBarExposure", kotlin.collections.i0.k(new Pair[]{new Pair("expTab", "{home,category,choice,cart,account}")}));
        } else {
            ke.i.f("Home", "TabBarExposure", kotlin.collections.i0.k(new Pair[]{new Pair("expTab", "{home,category,feed,cart,account}")}));
        }
    }

    public final void d0() {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "475245928")) {
            iSurgeon.surgeon$dispatch("475245928", new Object[]{this});
            return;
        }
        try {
            o40.j jVar = o40.j.a;
            jVar.j2("innerSetContentView");
            long jCurrentTimeMillis = System.currentTimeMillis();
            View viewB = e20.a.b(com.aidc.immortal.a.f6247a, 2131558527);
            if (viewB != null) {
                setContentView(viewB);
                x40.e.a.n0(true);
                o40.h hVar = o40.h.a;
                String strC0 = jVar.c0();
                if (hVar.c()) {
                    System.out.println((Object) (strC0 + ": " + kotlin.jvm.internal.i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "lifecycle--MainActivity layout AsyncInflate success, cost = ")));
                    if (hVar.d()) {
                        hVar.a().add(kotlin.jvm.internal.i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "lifecycle--MainActivity layout AsyncInflate success, cost = "));
                    }
                }
            } else {
                setContentView(new ActivityTabMainNew(this));
                x40.e.a.n0(false);
                o40.h hVar2 = o40.h.a;
                String strC1 = jVar.c0();
                if (hVar2.c()) {
                    System.out.println((Object) (strC1 + ": " + kotlin.jvm.internal.i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "lifecycle--MainActivity layout AsyncInflate fail, cost = ")));
                    if (hVar2.d()) {
                        hVar2.a().add(kotlin.jvm.internal.i.l(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "lifecycle--MainActivity layout AsyncInflate fail, cost = "));
                    }
                }
            }
            jVar.i2("innerSetContentView");
            obj = Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            obj = Result.constructor-impl(kotlin.g.a(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            q40.b.a.a("bindView", "set_main_view", th3.getMessage());
        }
    }

    public final void e0() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-552619318")) {
            iSurgeon.surgeon$dispatch("-552619318", new Object[]{this});
            return;
        }
        Nav.d(this).z("aecmd://app/poplayer?event=home");
        C0250e0 tabName = ((GlobalHouyiMainPageViewModel) new z0(this).a(GlobalHouyiMainPageViewModel.class)).getTabName();
        int i10 = this.f8479f;
        if (i10 == 2131365186) {
            str = "Home";
        } else if (i10 == 2131365189) {
            str = "Search";
        } else if (i10 == 2131365184) {
            str = "Feeds";
        } else if (i10 == 2131365181) {
            str = "Cart";
        } else {
            str = i10 == 2131365188 ? "MyAE" : CodeInputView.EMPTY_TEXT;
        }
        tabName.m(str);
        W();
    }

    public final void f0(final String str) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811169526")) {
            iSurgeon.surgeon$dispatch("811169526", new Object[]{this, str});
        } else if (com.aliexpress.service.utils.t.a) {
            hh0.a.d.a().f9321a.execute(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.s
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            MainActivity.p((MainActivity) this, (String) str);
                            break;
                        default:
                            ur.a.b.a((ur.a.b) this, (DefaultFinishEvent) str);
                            break;
                    }
                }
            });
        } else {
            o0(str);
        }
    }

    public final void g0(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1961822241")) {
            iSurgeon.surgeon$dispatch("-1961822241", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        if (!z10) {
            p0();
            return;
        }
        IHomeService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class);
        if (serviceInstance != null && serviceInstance.isSendHomeUiInteractiveNoDelayEvent()) {
            p0();
            return;
        }
        com.aliexpress.service.eventcenter.a aVar = new com.aliexpress.service.eventcenter.a() { // from class: com.alibaba.aliexpresshd.home.ui.k
            public final void onEventHandler(EventBean eventBean) {
                MainActivity.A(this.f8524a, eventBean);
            }
        };
        this.f8485l.add(aVar);
        EventCenter.b().e(aVar, new EventType[]{EventType.build("home_event_ui_interactive_no_delay", 100)});
    }

    public int getMaxStackSize() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432608786")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1432608786", new Object[]{this})).intValue();
        }
        return 1;
    }

    @Nullable
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-947494069")) {
            return (String) iSurgeon.surgeon$dispatch("-947494069", new Object[]{this});
        }
        AEBasicFragment aEBasicFragment = this.f8478e;
        if (aEBasicFragment != null) {
            if (aEBasicFragment == null) {
                kotlin.jvm.internal.i.o("currentFragment");
                throw null;
            }
            if (aEBasicFragment instanceof AEBasicFragment) {
                if (aEBasicFragment == null) {
                    kotlin.jvm.internal.i.o("currentFragment");
                    throw null;
                }
                AEBasicFragment aEBasicFragment2 = aEBasicFragment instanceof AEBasicFragment ? aEBasicFragment : null;
                if (aEBasicFragment2 == null) {
                    return null;
                }
                return aEBasicFragment2.getPage();
            }
        }
        return super/*com.aliexpress.framework.AlgBaseActivity*/.getPage();
    }

    @Nullable
    public String getSPM_B() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-155470483")) {
            return (String) iSurgeon.surgeon$dispatch("-155470483", new Object[]{this});
        }
        AEBasicFragment aEBasicFragment = this.f8478e;
        if (aEBasicFragment != null) {
            if (aEBasicFragment == null) {
                kotlin.jvm.internal.i.o("currentFragment");
                throw null;
            }
            if (aEBasicFragment instanceof AEBasicFragment) {
                if (aEBasicFragment == null) {
                    kotlin.jvm.internal.i.o("currentFragment");
                    throw null;
                }
                AEBasicFragment aEBasicFragment2 = aEBasicFragment instanceof AEBasicFragment ? aEBasicFragment : null;
                if (aEBasicFragment2 == null) {
                    return null;
                }
                return aEBasicFragment2.getSPM_B();
            }
        }
        return super.getSPM_B();
    }

    @Override // ue.a
    @NotNull
    public String getSubareaName() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "974624562")) {
            return (String) iSurgeon.surgeon$dispatch("974624562", new Object[]{this});
        }
        return (o40.e.a.j() || (str = this.f8487n) == null) ? CodeInputView.EMPTY_TEXT : str;
    }

    public final void h0(Bundle bundle) {
        int iIntValue;
        Menu menu;
        MenuItem menuItemFindItem;
        TabBarDecoratorDelegate tabBarDecoratorDelegate;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1572953055")) {
            iSurgeon.surgeon$dispatch("-1572953055", new Object[]{this, bundle});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "780524345")) {
            iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("780524345", new Object[]{this, bundle})).intValue();
        } else {
            if (bundle != null) {
                int i10 = bundle.getInt("currentSelectItemId");
                ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("array");
                if (integerArrayList != null) {
                    FragmentManager supportFragmentManager = getSupportFragmentManager();
                    androidx.fragment.app.b bVarA = androidx.appcompat.app.t.a(supportFragmentManager, supportFragmentManager);
                    for (Integer num : integerArrayList) {
                        Fragment fragmentB = getSupportFragmentManager().B(String.valueOf(num));
                        if (fragmentB != null) {
                            SparseArray<Fragment> sparseArray = this.f8474a;
                            kotlin.jvm.internal.i.e(num, "id");
                            sparseArray.put(num.intValue(), fragmentB);
                            if (num.intValue() != i10) {
                                bVarA.h(fragmentB);
                            }
                        }
                    }
                    bVarA.o(true);
                }
                iIntValue = i10;
            } else {
                iIntValue = -1;
            }
            if (iIntValue < 0) {
                iIntValue = 2131365186;
            }
        }
        BottomNavigationView bottomNavigationView = this.f8480g;
        if (bottomNavigationView != null) {
            bottomNavigationView.setEnableSelectedTransition(false);
        }
        BottomNavigationView bottomNavigationView2 = this.f8480g;
        if (bottomNavigationView2 != null) {
            bottomNavigationView2.setSelectedItemId(iIntValue);
        }
        BottomNavigationView bottomNavigationView3 = this.f8480g;
        if (bottomNavigationView3 != null && (menu = bottomNavigationView3.getMenu()) != null && (menuItemFindItem = menu.findItem(iIntValue)) != null && (tabBarDecoratorDelegate = this.f8476c) != null) {
            tabBarDecoratorDelegate.m(-1, menuItemFindItem);
        }
        this.f8479f = iIntValue;
    }

    public final void j0(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "171920287")) {
            iSurgeon.surgeon$dispatch("171920287", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        View viewFindViewById = findViewById(i10);
        if (viewFindViewById == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        layoutParams2.bottomMargin = i11;
        viewFindViewById.setLayoutParams(layoutParams2);
    }

    public final void k0(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1665819579")) {
            iSurgeon.surgeon$dispatch("1665819579", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 == 2131365186 || i10 == 2131365188 || i10 == 2131365187 || i10 == 2131365184 || i10 == 2131365182 || i10 == 2131365183 || i10 == 2131365181) {
            oi.d.d(this, (FrameLayout) findViewById(2131364635));
        } else {
            oi.d.j(this, (FrameLayout) findViewById(2131364635));
            if (Build.VERSION.SDK_INT >= 23 || oi.d.c()) {
                oi.d.e(getResources().getColor(2131101134), 0, this);
            } else {
                oi.d.e(getResources().getColor(2131099903), 112, this);
            }
        }
        oi.d.g(this);
    }

    public final void m0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-360755019")) {
            iSurgeon.surgeon$dispatch("-360755019", new Object[]{this});
        } else if (com.aliexpress.service.utils.t.a) {
            com.aliexpress.service.eventcenter.a aVar = new com.aliexpress.service.eventcenter.a() { // from class: com.alibaba.aliexpresshd.home.ui.f
                public final void onEventHandler(EventBean eventBean) {
                    MainActivity.w(this.f8507a, eventBean);
                }
            };
            this.f8485l.add(aVar);
            EventCenter.b().e(aVar, new EventType[]{EventType.build("on_first_time_get_popx_data_event", 1111)});
        }
    }

    /* JADX WARN: Code duplicated, block: B:162:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:83:0x013f  */
    public final boolean n0(@IdRes int i10) {
        boolean z10;
        IUgcAdapterService iUgcAdapterServiceFindInFeature$default;
        com.alibaba.aliexpress.masonry.track.visibility.c fragmentVisibilityObserver;
        eg0.d dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1714277499")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1714277499", new Object[]{this, Integer.valueOf(i10)})).booleanValue();
        }
        if (i10 == this.f8479f) {
            if (this.f8478e != null) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-980517635")) {
                    iSurgeon2.surgeon$dispatch("-980517635", new Object[]{this});
                    return false;
                }
                if (this.f8479f != 2131365184 || com.alibaba.aliexpresshd.home.manager.y.d().c() == null) {
                    Fragment fragment = this.f8478e;
                    if (fragment == null) {
                        kotlin.jvm.internal.i.o("currentFragment");
                        throw null;
                    }
                    if (fragment instanceof dq0.c) {
                        ((dq0.c) fragment).reselectHomeTab();
                        return false;
                    }
                    dVar = fragment instanceof eg0.d ? (eg0.d) fragment : null;
                    if (dVar != null) {
                        dVar.scrollviewTop();
                        return false;
                    }
                } else {
                    String strA = com.alibaba.aliexpresshd.home.manager.y.d().a();
                    int iB = com.alibaba.aliexpresshd.home.manager.y.d().b();
                    Integer numValueOf = Integer.valueOf(iB);
                    if (!TextUtils.isEmpty(strA)) {
                        HashMap map = new HashMap();
                        kotlin.jvm.internal.i.c(strA);
                        map.put("postId", strA);
                        Fragment fragment2 = this.f8478e;
                        if (fragment2 == null) {
                            kotlin.jvm.internal.i.o("currentFragment");
                            throw null;
                        }
                        dVar = fragment2 instanceof eg0.d ? (eg0.d) fragment2 : null;
                        if (dVar != null) {
                            dVar.refreshView(map);
                            return false;
                        }
                    } else if (iB > 0) {
                        HashMap map2 = new HashMap();
                        map2.put("iconType", numValueOf.toString());
                        Fragment fragment3 = this.f8478e;
                        if (fragment3 == null) {
                            kotlin.jvm.internal.i.o("currentFragment");
                            throw null;
                        }
                        dVar = fragment3 instanceof eg0.d ? (eg0.d) fragment3 : null;
                        if (dVar != null) {
                            dVar.refreshView(map2);
                            return false;
                        }
                    } else {
                        Fragment fragment4 = this.f8478e;
                        if (fragment4 == null) {
                            kotlin.jvm.internal.i.o("currentFragment");
                            throw null;
                        }
                        dVar = fragment4 instanceof eg0.d ? (eg0.d) fragment4 : null;
                        if (dVar != null) {
                            dVar.scrollviewTop();
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        androidx.fragment.app.b bVarA = androidx.appcompat.app.t.a(supportFragmentManager, supportFragmentManager);
        Fragment fragment5 = this.f8478e;
        if (fragment5 != null) {
            bVarA.h(fragment5);
        }
        SparseArray<Fragment> sparseArray = this.f8474a;
        Fragment fragment6 = sparseArray.get(i10);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1902316552")) {
            fragment6 = (Fragment) iSurgeon3.surgeon$dispatch("-1902316552", new Object[]{this, fragment6, Integer.valueOf(i10)});
        } else if (fragment6 != null && i10 == 2131365184) {
            UgcAdapterServiceFinder ugcAdapterServiceFinder = UgcAdapterServiceFinder.INSTANCE;
            IUgcAdapterService iUgcAdapterServiceFindInFeature$default2 = UgcAdapterServiceFinder.findInFeature$default(ugcAdapterServiceFinder, false, 1, (Object) null);
            if (ugcAdapterServiceFinder.isDowngradeFeedsFragment(fragment6) && ugcAdapterServiceFinder.isUgcModuleInstalled()) {
                fragment6 = null;
            } else {
                if (iUgcAdapterServiceFindInFeature$default2 != null && iUgcAdapterServiceFindInFeature$default2.feedSaleLoadFailed() && iUgcAdapterServiceFindInFeature$default2.getTabConfigInFeed() != null) {
                    fragment6 = null;
                }
                if (iUgcAdapterServiceFindInFeature$default2 != null && iUgcAdapterServiceFindInFeature$default2.checkNeedReset()) {
                    fragment6 = null;
                }
            }
        }
        com.alibaba.aliexpresshd.home.manager.t tVar = this.f8477d;
        if (tVar == null) {
            kotlin.jvm.internal.i.o("choiceTabFragmentManager");
            throw null;
        }
        Fragment fragmentI = tVar.i(fragment6, i10);
        if (fragmentI == null) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1763599947")) {
                fragmentI = (Fragment) iSurgeon4.surgeon$dispatch("-1763599947", new Object[]{this, Integer.valueOf(i10)});
            } else if (i10 != 2131365186) {
                if (i10 == 2131365183) {
                    com.alibaba.aliexpresshd.home.manager.t tVar2 = this.f8477d;
                    if (tVar2 == null) {
                        kotlin.jvm.internal.i.o("choiceTabFragmentManager");
                        throw null;
                    }
                    View viewFindViewById = findViewById(2131362368);
                    kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.bottom_container)");
                    fragmentI = tVar2.b(viewFindViewById);
                } else if (i10 == 2131365182) {
                    com.alibaba.aliexpresshd.home.manager.p pVar = this.f8482i;
                    fragmentI = pVar == null ? null : pVar.j();
                } else if (i10 == 2131365184) {
                    if (com.alibaba.aliexpresshd.home.manager.y.d().c() != null) {
                        String strA2 = com.alibaba.aliexpresshd.home.manager.y.d().a();
                        int iB2 = com.alibaba.aliexpresshd.home.manager.y.d().b();
                        Integer numValueOf2 = Integer.valueOf(iB2);
                        if (!TextUtils.isEmpty(strA2)) {
                            if (getIntent() == null) {
                                setIntent(new Intent());
                            }
                            getIntent().putExtra("postId", strA2);
                        }
                        if (iB2 > 0) {
                            if (getIntent() == null) {
                                setIntent(new Intent());
                            }
                            getIntent().putExtra("iconType", numValueOf2.toString());
                        }
                    }
                    UgcAdapterServiceFinder ugcAdapterServiceFinder2 = UgcAdapterServiceFinder.INSTANCE;
                    IUgcAdapterService iUgcAdapterServiceFindInFeature$default3 = UgcAdapterServiceFinder.findInFeature$default(ugcAdapterServiceFinder2, false, 1, (Object) null);
                    fragmentI = iUgcAdapterServiceFindInFeature$default3 != null ? iUgcAdapterServiceFindInFeature$default3.newFeeds(getIntent()) : ugcAdapterServiceFinder2.getDowngradeFeedsFragment();
                } else if (i10 == 2131365187) {
                    IMessageService iMessageService = (IMessageService) li.a.f14610b.a(IMessageService.class);
                    if (iMessageService == null) {
                        fragmentI = null;
                    } else {
                        fragmentI = iMessageService.getImListFragment();
                    }
                } else if (i10 == 2131365181) {
                    Bundle bundleY = Y();
                    bundleY.putBoolean("enterShopCartFromHomeTab", true);
                    Intent intent = getIntent();
                    if ((intent == null ? null : intent.getStringExtra("shopcart_mergeorder_selected_ids")) != null) {
                        Intent intent2 = getIntent();
                        bundleY.putString("shopcart_mergeorder_selected_ids", intent2 == null ? null : intent2.getStringExtra("shopcart_mergeorder_selected_ids"));
                    }
                    IShopCartService iShopCartService = (IShopCartService) com.alibaba.droid.ripper.c.getServiceInstance(IShopCartService.class);
                    if (iShopCartService == null) {
                        fragmentI = null;
                    } else {
                        fragmentI = iShopCartService.getNewFragment(bundleY);
                    }
                } else if (i10 == 2131365188) {
                    if (this.f8481h == null) {
                        this.f8481h = com.aliexpress.module.myae.b.a.d(Y());
                    }
                    fragmentI = this.f8481h;
                } else {
                    fragmentI = null;
                }
                if ((fragmentI instanceof AEBasicFragment) && !(fragmentI instanceof u40.b)) {
                    ISurgeon iSurgeon5 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon5, "1171230612")) {
                        fragmentVisibilityObserver = (com.alibaba.aliexpress.masonry.track.visibility.c) iSurgeon5.surgeon$dispatch("1171230612", new Object[]{this});
                    } else {
                        IGlobalHouyiFacadeService iGlobalHouyiFacadeService = (IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
                        fragmentVisibilityObserver = iGlobalHouyiFacadeService == null ? null : iGlobalHouyiFacadeService.getFragmentVisibilityObserver();
                    }
                    if (fragmentVisibilityObserver != null) {
                        ((AEBasicFragment) fragmentI).getVisibilityLifecycle().b(fragmentVisibilityObserver);
                    }
                }
                if (fragmentI == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.fragment.app.Fragment");
                }
            } else if (x40.d.a.g()) {
                fragmentI = new NewHomeFragment();
                BottomNavigationView bottomNavigationView = this.f8480g;
                if (bottomNavigationView != null) {
                    bottomNavigationView.setImportantForAccessibility(1);
                }
            } else if (((IHomeService) com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class)).isNewKRHome() || ((IHomeService) com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class)).isNewJPHome()) {
                fragmentI = new KRHomeViewPagerFragment();
                BottomNavigationView bottomNavigationView2 = this.f8480g;
                if (bottomNavigationView2 != null) {
                    bottomNavigationView2.setImportantForAccessibility(1);
                }
                fragmentI.setBottomNavigationViewID(this.f8480g);
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "465487053")) {
                    iSurgeon6.surgeon$dispatch("465487053", new Object[]{this, fragmentI});
                }
            } else {
                fragmentI = new ANCHomeTabViewPagerFragment();
                BottomNavigationView bottomNavigationView3 = this.f8480g;
                if (bottomNavigationView3 != null) {
                    bottomNavigationView3.setImportantForAccessibility(1);
                }
                fragmentI.setBottomNavigationViewID(this.f8480g);
                ISurgeon iSurgeon7 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon7, "465487053")) {
                    iSurgeon7.surgeon$dispatch("465487053", new Object[]{this, fragmentI});
                }
            }
            sparseArray.put(i10, fragmentI);
            z10 = true;
        } else {
            z10 = false;
        }
        if (i10 == 2131365188) {
            dh.f.f12924a.d(this);
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-1284809031")) {
            iSurgeon8.surgeon$dispatch("-1284809031", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
        } else {
            String strZ = Z(i10);
            if (!kotlin.jvm.internal.i.a(strZ, this.f8484k)) {
                this.f8483j = this.f8484k;
                this.f8484k = strZ;
                Intent intentB = android.taobao.windvane.jsbridge.api.c.b("app_switch_tab_broadcast_event");
                intentB.putExtra("currentSelectTab", this.f8484k);
                intentB.putExtra("preSelectTab", this.f8483j);
                intentB.putExtra("isFirstCreate", z10);
                l2.a.b(com.aidc.immortal.a.f6247a).d(intentB);
            }
        }
        kotlin.jvm.internal.i.e(fragmentI, "fragment");
        this.f8478e = fragmentI;
        if (!fragmentI.isAdded()) {
            bVarA.g(2131363641, fragmentI, String.valueOf(i10), 1);
        }
        int i11 = this.f8479f;
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "1868634423")) {
            iSurgeon9.surgeon$dispatch("1868634423", new Object[]{this, Integer.valueOf(i11), Integer.valueOf(i10)});
        } else {
            BottomNavigationView bottomNavigationView4 = this.f8480g;
            if (bottomNavigationView4 != null) {
                View viewFindViewById2 = bottomNavigationView4.findViewById(i10);
                kotlin.jvm.internal.i.e(viewFindViewById2, "it.findViewById(id)");
                View viewFindViewById3 = viewFindViewById2.findViewById(2131363667);
                kotlin.jvm.internal.i.e(viewFindViewById3, "itemhome.findViewById(R.…ation_bar_item_icon_view)");
                viewFindViewById3.refreshDrawableState();
            }
            TabBarDecoratorDelegate tabBarDecoratorDelegate = this.f8476c;
            if (tabBarDecoratorDelegate != null) {
                Fragment fragment7 = this.f8478e;
                if (fragment7 == null) {
                    kotlin.jvm.internal.i.o("currentFragment");
                    throw null;
                }
                tabBarDecoratorDelegate.e(fragment7, i10);
            }
        }
        bVarA.m(fragmentI);
        bVarA.o(true);
        final int i12 = 0;
        runOnUiThread(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.q
            @Override // java.lang.Runnable
            public final void run() {
                switch (i12) {
                    case 0:
                        MainActivity.u((MainActivity) this);
                        break;
                    case 1:
                        DataSourceCallbackManager.c((DataSourceCallbackManager) this);
                        break;
                    default:
                        y30.b.b((Ref.ObjectRef) this);
                        break;
                }
            }
        });
        this.f8479f = i10;
        ISurgeon iSurgeon10 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon10, "1194071521")) {
            iSurgeon10.surgeon$dispatch("1194071521", new Object[]{this, Integer.valueOf(i10)});
        } else {
            k0(this.f8479f);
            ViewGroup.LayoutParams layoutParams = ((FrameLayout) findViewById(2131363641)).getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.bottomMargin = i10 == 2131365183 ? this.f8488o : com.aliexpress.service.utils.a.a(this, 54.0f) + this.f8488o;
            }
        }
        ISurgeon iSurgeon11 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon11, "-402405251")) {
            iSurgeon11.surgeon$dispatch("-402405251", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
        } else {
            if (i10 == 2131365184 && (iUgcAdapterServiceFindInFeature$default = UgcAdapterServiceFinder.findInFeature$default(UgcAdapterServiceFinder.INSTANCE, false, 1, (Object) null)) != null) {
                iUgcAdapterServiceFindInFeature$default.recordSwitchFeedTabAction();
            }
            if (i10 == 2131365184 && !z10 && com.alibaba.aliexpresshd.home.manager.y.d().c() != null) {
                String strA3 = com.alibaba.aliexpresshd.home.manager.y.d().a();
                int iB3 = com.alibaba.aliexpresshd.home.manager.y.d().b();
                Integer numValueOf3 = Integer.valueOf(iB3);
                if (!TextUtils.isEmpty(strA3)) {
                    HashMap map3 = new HashMap();
                    kotlin.jvm.internal.i.c(strA3);
                    map3.put("postId", strA3);
                    Fragment fragment8 = this.f8478e;
                    if (fragment8 == null) {
                        kotlin.jvm.internal.i.o("currentFragment");
                        throw null;
                    }
                    eg0.d dVar2 = fragment8 instanceof eg0.d ? (eg0.d) fragment8 : null;
                    if (dVar2 != null) {
                        dVar2.refreshView(map3);
                    }
                } else if (iB3 > 0) {
                    HashMap map4 = new HashMap();
                    map4.put("iconType", numValueOf3.toString());
                    Fragment fragment9 = this.f8478e;
                    if (fragment9 == null) {
                        kotlin.jvm.internal.i.o("currentFragment");
                        throw null;
                    }
                    eg0.d dVar3 = fragment9 instanceof eg0.d ? (eg0.d) fragment9 : null;
                    if (dVar3 != null) {
                        dVar3.refreshView(map4);
                    }
                } else {
                    Fragment fragment10 = this.f8478e;
                    if (fragment10 == null) {
                        kotlin.jvm.internal.i.o("currentFragment");
                        throw null;
                    }
                    eg0.d dVar4 = fragment10 instanceof eg0.d ? (eg0.d) fragment10 : null;
                    if (dVar4 != null) {
                        dVar4.scrollviewTop();
                    }
                }
            }
        }
        if (i10 == 2131365187) {
            f0("IM");
            return true;
        }
        if (i10 == 2131365184) {
            f0("Feeds");
            return true;
        }
        if (i10 == 2131365189) {
            f0("Search");
            return true;
        }
        if (i10 == 2131365181) {
            f0("Cart");
            return true;
        }
        if (i10 == 2131365186) {
            f0("Home");
            return true;
        }
        if (i10 == 2131365188) {
            f0("MyAE");
            return true;
        }
        if (i10 == 2131365182) {
            f0("CategoryTab");
            return true;
        }
        if (i10 == 2131365183) {
            f0("Choice");
        }
        return true;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needMaxStackSizeControl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1043924572")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1043924572", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1274858205")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1274858205", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final void o0(String str) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1425078471")) {
            iSurgeon.surgeon$dispatch("-1425078471", new Object[]{this, str});
            return;
        }
        if (TextUtils.equals(str, "MyAE")) {
            ke.i.d("DidEnterMyAEPage", null);
        }
        if (TextUtils.equals(str, "CategoryTab")) {
            ke.i.D("Home", kotlin.jvm.internal.i.l("_Click", str));
            return;
        }
        HashMap map = new HashMap();
        TabBarDecoratorDelegate tabBarDecoratorDelegate = this.f8476c;
        String str2 = "false";
        if (tabBarDecoratorDelegate != null && (string = Boolean.valueOf(tabBarDecoratorDelegate.i()).toString()) != null) {
            str2 = string;
        }
        map.put("isChoiceCountDown", str2);
        com.alibaba.aliexpresshd.home.manager.t tVar = this.f8477d;
        if (tVar == null) {
            kotlin.jvm.internal.i.o("choiceTabFragmentManager");
            throw null;
        }
        if (kotlin.jvm.internal.i.a(tVar.d(), "adc")) {
            com.alibaba.aliexpresshd.home.manager.t tVar2 = this.f8477d;
            if (tVar2 == null) {
                kotlin.jvm.internal.i.o("choiceTabFragmentManager");
                throw null;
            }
            map.putAll(tVar2.e());
        }
        ke.i.F("Home", kotlin.jvm.internal.i.l("_tab_Click", str), map);
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1643892130")) {
            iSurgeon.surgeon$dispatch("1643892130", new Object[]{this, Integer.valueOf(requestCode), Integer.valueOf(resultCode), data});
            return;
        }
        super.onActivityResult(requestCode, resultCode, data);
        List<Fragment> listF = getSupportFragmentManager().f2474c.f();
        if (listF == null) {
            return;
        }
        for (Fragment fragment : listF) {
            if ((fragment instanceof u40.b) && (fragment instanceof AEBasicFragment)) {
                AEBasicFragment aEBasicFragment = (AEBasicFragment) fragment;
                if (aEBasicFragment.isVisible() && aEBasicFragment.isAdded() && aEBasicFragment.isAlive()) {
                    ((u40.b) fragment).onActivityResult(requestCode, resultCode, data);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    public void onBackPressed() {
        boolean z10;
        boolean zBooleanValue = true;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-50623490")) {
            iSurgeon.surgeon$dispatch("-50623490", new Object[]{this});
            return;
        }
        Intent intent = getIntent();
        Uri data = intent == null ? null : intent.getData();
        INavigationService iNavigationService = (INavigationService) com.alibaba.droid.ripper.c.getServiceInstance(INavigationService.class);
        if (iNavigationService != null && !iNavigationService.needStayInAeFromTraffic(data)) {
            super.onBackPressed();
            return;
        }
        if (this.f8479f != 2131365186) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1750798964")) {
                iSurgeon2.surgeon$dispatch("-1750798964", new Object[]{this});
            } else {
                Fragment fragment = this.f8478e;
                if (fragment != null && ((z10 = fragment instanceof lm0.k))) {
                    lm0.k kVar = z10 ? (lm0.k) fragment : null;
                    if (kVar != null) {
                        kVar.s1();
                    }
                }
            }
            BottomNavigationView bottomNavigationView = this.f8480g;
            if (bottomNavigationView == null) {
                return;
            }
            bottomNavigationView.setSelectedItemId(2131365186);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "921678434")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("921678434", new Object[]{this})).booleanValue();
        } else if (dq0.g.a.n()) {
            Fragment fragment2 = this.f8478e;
            if (fragment2 == null) {
                kotlin.jvm.internal.i.o("currentFragment");
                throw null;
            }
            if ((fragment2 instanceof dq0.c) && ((dq0.c) fragment2).getHomeDetainState()) {
                Fragment fragment3 = this.f8478e;
                if (fragment3 == null) {
                    kotlin.jvm.internal.i.o("currentFragment");
                    throw null;
                }
                ((dq0.c) fragment3).scrollToOutSideTop();
                Fragment fragment4 = this.f8478e;
                if (fragment4 == null) {
                    kotlin.jvm.internal.i.o("currentFragment");
                    throw null;
                }
                ((dq0.c) fragment4).setHomeDetainState(false);
                this.f8475b.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                MainActivity.t((MainActivity) this);
                                break;
                            case 1:
                                AddOnRecommendListPage.b((AddOnRecommendListPage) this);
                                break;
                            case 2:
                                com.aliexpress.module.cart.dynamic_island.b.a((DynamicIslandImpl) this);
                                break;
                            case 3:
                                KRHomeFragmentV5.j3((KRHomeFragmentV5) this);
                                break;
                            case 4:
                                DxNetOnActivity.r((DxNetOnActivity) this);
                                break;
                            case 5:
                                com.aliexpress.sky.user.ui.newloginandregister.view.o0.a((SkyLoginOrRegisterFragment) this);
                                break;
                            default:
                                ur.b.c((JSONObject) this);
                                break;
                        }
                    }
                }, 2000L);
            } else {
                zBooleanValue = false;
            }
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            return;
        }
        super.onBackPressed();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        SplashScreen.Screen screenC;
        SplashScreen.AnimationPojo animationPojo;
        final int i10 = 0;
        q40.b bVar = q40.b.a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1849840673")) {
            iSurgeon.surgeon$dispatch("-1849840673", new Object[]{this, savedInstanceState});
            return;
        }
        if (dh0.k.c()) {
            setTheme(2131951710);
        } else {
            setTheme(2131951709);
        }
        o40.j jVar = o40.j.a;
        jVar.N1();
        o40.n.a.o();
        jVar.j2("MainOnCreate");
        AtomicBoolean atomicBoolean = com.aliexpress.module.launcher.monitor.d.b;
        com.aliexpress.module.launcher.monitor.d.a.a.getClass();
        com.aliexpress.module.launcher.monitor.d.d();
        com.aliexpress.module.launcher.monitor.util.a.b(MY_LOG_TAG, "lifecycle--System.onCreate, start, cost: %s >>>>>>>>>", new Object[]{Long.valueOf(com.aliexpress.module.launcher.monitor.util.b.a())});
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.aliexpress.framework.base.g.g().r(this);
        com.aliexpress.framework.base.g.g().s();
        eq0.b.a.a();
        com.alibaba.aliexpresshd.home.manager.p pVar = new com.alibaba.aliexpresshd.home.manager.p();
        pVar.f8279d = Integer.MIN_VALUE;
        pVar.f8280e = Integer.MIN_VALUE;
        this.f8482i = pVar;
        final com.alibaba.aliexpresshd.home.manager.t tVar = new com.alibaba.aliexpresshd.home.manager.t();
        tVar.f8303a = "choiceTab";
        tVar.f8304b = "choiceTab";
        tVar.f8305c = CodeInputView.EMPTY_TEXT;
        tVar.f8306d = CodeInputView.EMPTY_TEXT;
        tVar.f8308f = "choice";
        ((com.aliexpress.android.home.base.vm.a) new z0(this).a(com.aliexpress.android.home.base.vm.a.class)).O0().f(this, new androidx.p002lifecycle.f0() { // from class: com.alibaba.aliexpresshd.home.manager.s
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                switch (i10) {
                    case 0:
                        t.a((t) tVar, (com.aliexpress.android.home.base.vm.b) obj);
                        break;
                    case 1:
                        AISkuPanelViewModel.e1((androidx.p002lifecycle.d0) tVar, (SelectedShippingInfo) obj);
                        break;
                    default:
                        GalaxyPlaceOrderEngine.k((GalaxyPlaceOrderEngine) tVar, (String) obj);
                        break;
                }
            }
        });
        this.f8477d = tVar;
        boolean zG = gg.a.b().g();
        u0 u0Var = this.f8490q;
        if (zG) {
            jVar.j2("Splash");
            screenC = u0Var.c(this, f8472s);
            jVar.i2("Splash");
        } else {
            screenC = null;
        }
        String str = (!kotlin.jvm.internal.i.a((screenC != null && (animationPojo = screenC.animation) != null) ? animationPojo.animationTarget : null, "homeGuessYouLike") || screenC == null) ? null : screenC.bizParam;
        if (x40.d.a.g()) {
            HomeFirstScreenRequester.a.b(str);
        } else {
            xq0.h hVar = new xq0.h();
            Application application = getApplication();
            kotlin.jvm.internal.i.e(application, "application");
            hVar.d(application);
        }
        jVar.j2("superOnCreateStart");
        super.onCreate(savedInstanceState);
        jVar.i2("superOnCreateStart");
        try {
            dh0.r.b(true);
            TimeTracer.TimeRecord timeRecordA = TimeTracer.a("MainActivity.initView");
            kotlin.jvm.internal.i.e(timeRecordA, "start(\"MainActivity.initView\")");
            jVar.x0(this);
            if (!gg.a.b().g()) {
                jVar.j2("Splash");
                u0Var.c(this, f8472s);
                jVar.i2("Splash");
            }
            d0();
            if (Build.VERSION.SDK_INT >= 35) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "27843113")) {
                    iSurgeon2.surgeon$dispatch("27843113", new Object[]{this});
                } else {
                    View viewFindViewById = findViewById(2131362368);
                    i iVar = new i(this);
                    WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
                    ViewCompat.i.u(viewFindViewById, iVar);
                    ViewCompat.i.u(findViewById(2131365176), new j());
                }
            }
            try {
                jVar.j2("MainInitNavigation");
                c0(savedInstanceState);
                jVar.i2("MainInitNavigation");
                getWindow().setBackgroundDrawableResource(2131231827);
                jVar.W1();
            } catch (Exception e10) {
                e10.printStackTrace();
                bVar.a("50", MY_LOG_TAG, e10.getMessage());
            }
            TimeTracer.b(timeRecordA);
            u0Var.h(this);
            TimeTracer.TimeRecord timeRecordA2 = TimeTracer.a("MainActivity.saveAppFirstStartTime");
            kotlin.jvm.internal.i.e(timeRecordA2, "start(\"MainActivity.saveAppFirstStartTime\")");
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2123384432")) {
                iSurgeon3.surgeon$dispatch("2123384432", new Object[]{this});
            } else {
                try {
                    this.f8475b.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i10) {
                                case 0:
                                    MainActivity.R();
                                    break;
                                default:
                                    com.aliexpress.app.launch.a.a();
                                    break;
                            }
                        }
                    }, 2000L);
                } catch (Exception unused) {
                }
            }
            TimeTracer.b(timeRecordA2);
            if (f8472s) {
                TimeTracer.TimeRecord timeRecordA3 = TimeTracer.a("MainActivity.hotStartUp");
                kotlin.jvm.internal.i.e(timeRecordA3, "start(\"MainActivity.hotStartUp\")");
                b0();
                o0.f8537a.o(getIntent(), this);
                TimeTracer.b(timeRecordA3);
            } else {
                TimeTracer.TimeRecord timeRecordA4 = TimeTracer.a("MainActivity.coldStartUp");
                kotlin.jvm.internal.i.e(timeRecordA4, "start(\"MainActivity.coldStartUp\")");
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-2138783007")) {
                    iSurgeon4.surgeon$dispatch("-2138783007", new Object[]{this});
                } else {
                    g0(true);
                    X(true);
                    setinitialized();
                }
                o0.f8537a.l(getIntent(), this, this.f8482i);
                TimeTracer.b(timeRecordA4);
            }
            m0();
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "783169202")) {
                iSurgeon5.surgeon$dispatch("783169202", new Object[]{this});
            } else {
                Intent intent = getIntent();
                if (intent != null && intent.getAction() != null) {
                    u0Var.f(a0(intent));
                }
            }
            boolean z10 = com.aliexpress.service.utils.t.a;
            t0 t0Var = t0.f8553a;
            if (!z10) {
                t0Var.g();
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "539752238")) {
                iSurgeon6.surgeon$dispatch("539752238", new Object[]{this});
            } else {
                t0Var.j();
                t0Var.h();
                t0Var.i();
                AECountDownTimerView.isFixMemLeak = x40.c.a.i("isFixTimerMemLeak", true);
            }
            com.aliexpress.module.launcher.monitor.util.a.b(MY_LOG_TAG, "onCreate, cost: %s", new Object[]{Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)});
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "1350185436")) {
                iSurgeon7.surgeon$dispatch("1350185436", new Object[]{this});
            } else {
                EventCenter.b().e(new com.aliexpress.service.eventcenter.a() { // from class: com.alibaba.aliexpresshd.home.ui.l
                    public final void onEventHandler(EventBean eventBean) {
                        MainActivity.v(this.f8527a, eventBean);
                    }
                }, new EventType[]{EventType.build("home_event_ui_interactive", 1001)});
            }
            ISurgeon iSurgeon8 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon8, "-354358487")) {
                iSurgeon8.surgeon$dispatch("-354358487", new Object[]{this});
            } else {
                AEExecutor.i("home/nav/switch_bottom_bar", new MainActivity$registerHomeTabCmd$1(this));
            }
            TrackHelper.e();
            if (x40.e.a.X()) {
                oq0.a.a.a().f(this, new t(this, 0));
            }
            EventCenter eventCenterB = EventCenter.b();
            ISurgeon iSurgeon9 = $surgeonFlag;
            eventCenterB.e(InstrumentAPI.support(iSurgeon9, "-1461049720") ? (com.alibaba.aliexpresshd.home.manager.c0) iSurgeon9.surgeon$dispatch("-1461049720", new Object[]{this}) : (com.alibaba.aliexpresshd.home.manager.c0) this.f8489p.getValue(), new EventType[]{EventType.build("home_event_ui_render_callback_delay_5000ms", 1000)});
            o40.j.a.i2("MainOnCreate");
        } catch (Exception e11) {
            e11.printStackTrace();
            ISurgeon iSurgeon10 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon10, "-1939194087")) {
                iSurgeon10.surgeon$dispatch("-1939194087", new Object[]{this, e11});
                return;
            }
            if (x40.c.a.i("enableHomeH5", true)) {
                FrameLayout frameLayout = new FrameLayout(this);
                frameLayout.setId(View.generateViewId());
                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                setContentView(frameLayout);
                IAdcService iAdcService = (IAdcService) com.alibaba.droid.ripper.c.getServiceInstance(IAdcService.class);
                Fragment fragment = iAdcService == null ? null : iAdcService.getFragment("https://m.aliexpress.com/p/ahe-page-10393535/index.html", (JSONObject) null);
                try {
                    if (fragment != null) {
                        FragmentManager supportFragmentManager = getSupportFragmentManager();
                        kotlin.jvm.internal.i.e(supportFragmentManager, "supportFragmentManager");
                        androidx.fragment.app.b bVar2 = new androidx.fragment.app.b(supportFragmentManager);
                        bVar2.j(frameLayout.getId(), fragment, null);
                        bVar2.o(true);
                        bVar.a("enableHomeH5", "Load H5 Fragment Success", e11.getMessage());
                    } else {
                        bVar.a("enableHomeH5", "Fail to Load H5 Fragment", e11.getMessage());
                    }
                } catch (Exception e12) {
                    bVar.a("enableHomeH5", "Fail to Load H5 Fragment", e12.getMessage());
                }
            }
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-851956001")) {
            iSurgeon.surgeon$dispatch("-851956001", new Object[]{this});
            return;
        }
        super.onDestroy();
        EventCenter eventCenterB = EventCenter.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        eventCenterB.f(InstrumentAPI.support(iSurgeon2, "-1461049720") ? (com.alibaba.aliexpresshd.home.manager.c0) iSurgeon2.surgeon$dispatch("-1461049720", new Object[]{this}) : (com.alibaba.aliexpresshd.home.manager.c0) this.f8489p.getValue());
        ArrayList arrayList = this.f8485l;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                EventCenter.b().f((com.aliexpress.service.eventcenter.a) it.next());
            }
            arrayList.clear();
        }
        this.f8490q.a();
        com.alibaba.aliexpresshd.home.manager.p pVar = this.f8482i;
        if (pVar != null) {
            pVar.k();
        }
        o0.f8537a.p();
        if (com.aliexpress.service.utils.k.a()) {
            ArrayList arrayList2 = (ArrayList) AEBasicActivity.sActivityHashMap.get(MainActivity.class.getName());
            if (arrayList2 != null && arrayList2.isEmpty()) {
                dh0.r.b(false);
            }
        } else {
            dh0.r.b(false);
        }
        bc0.a.a.b();
        e20.a.a(com.aidc.immortal.a.f6247a);
        e20.a.a(this);
        com.aliexpress.module.home.kr.tab.c.a.b();
    }

    @Subscribe
    public final void onEventMainThread(@NotNull dh.m event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-586621762")) {
            iSurgeon.surgeon$dispatch("-586621762", new Object[]{this, event});
            return;
        }
        kotlin.jvm.internal.i.f(event, "event");
        if (com.aliexpress.service.utils.k.a()) {
            onBackPressed();
        }
    }

    public void onNewIntent(@Nullable Intent intent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-823603462")) {
            iSurgeon.surgeon$dispatch("-823603462", new Object[]{this, intent});
        } else {
            super.onNewIntent(intent);
            a0(intent);
        }
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950560355")) {
            iSurgeon.surgeon$dispatch("1950560355", new Object[]{this});
            return;
        }
        super.onPause();
        if (com.aliexpress.service.utils.k.a()) {
            vm.e.a().f(this);
        }
    }

    public void onPermissionsDenied(int p9, @Nullable List<String> p10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1347106490")) {
            iSurgeon.surgeon$dispatch("1347106490", new Object[]{this, Integer.valueOf(p9), p10});
        } else {
            ke.i.u("Permission_On_Must_Permissions_Denied", null);
        }
    }

    public void onPermissionsGranted(int p9, @Nullable List<String> p10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-489024806")) {
            iSurgeon.surgeon$dispatch("-489024806", new Object[]{this, Integer.valueOf(p9), p10});
            return;
        }
        try {
            String[] strArr = f8471r;
            if (!f61.b.c(this, (String[]) Arrays.copyOf(strArr, 1)) && !ib0.a.c().H()) {
                ib0.a.c().D();
                ke.i.u("Permission_First_Request_Must_Permission", null);
                com.aliexpress.common.util.b.g(this, getString(2131890563), (String[]) Arrays.copyOf(strArr, 1));
            }
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.d(((AEBasicActivity) this).TAG, e10, new Object[0]);
        }
    }

    public void onRequestPermissionsResult(int requestCode, @NotNull String[] permissions, @NotNull int[] grantResults) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1402965545")) {
            iSurgeon.surgeon$dispatch("1402965545", new Object[]{this, Integer.valueOf(requestCode), permissions, grantResults});
            return;
        }
        kotlin.jvm.internal.i.f(permissions, "permissions");
        kotlin.jvm.internal.i.f(grantResults, "grantResults");
        super/*com.aliexpress.framework.base.BaseTrafficActivity*/.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 20) {
            try {
                if (grantResults.length != 0) {
                    com.alibaba.aliexpresshd.push.permission.b.f8794a.a(grantResults[0]);
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    @ExperimentalWindowApi
    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1985615364")) {
            iSurgeon.surgeon$dispatch("1985615364", new Object[]{this});
            return;
        }
        o40.j jVar = o40.j.a;
        jVar.j2("MainOnResume");
        super.onResume();
        jVar.i2("MainOnResume");
        if (com.aliexpress.service.utils.k.a()) {
            vm.e.a().a(this);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1083621748")) {
                iSurgeon2.surgeon$dispatch("-1083621748", new Object[]{this});
                return;
            }
            if (this.f8486m == null) {
                this.f8486m = Boolean.valueOf(x40.c.a.i("enableOpenFoldSwitch", false));
            }
            if (kotlin.jvm.internal.i.a(this.f8486m, Boolean.TRUE)) {
                androidx.window.embedding.o oVar = androidx.window.embedding.o.f3704b;
                androidx.window.embedding.m mVar = androidx.window.embedding.o.a.a().f3706a;
                mVar.getClass();
                androidx.window.embedding.j jVar2 = mVar.f3699a;
                if (jVar2 != null ? jVar2.a(this) : false) {
                    this.f8475b.postDelayed(new aa0.y(this, 2), 50L);
                }
            }
        }
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-13507238")) {
            iSurgeon.surgeon$dispatch("-13507238", new Object[]{this, outState});
            return;
        }
        kotlin.jvm.internal.i.f(outState, "outState");
        SparseArray<Fragment> sparseArray = this.f8474a;
        int size = sparseArray.size();
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(Integer.valueOf(sparseArray.keyAt(i10)));
        }
        super.onSaveInstanceState(outState);
        int i11 = this.f8479f;
        if (i11 > 0) {
            outState.putInt("currentSelectItemId", i11);
        }
        outState.putIntegerArrayList("array", arrayList);
    }

    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1993665143")) {
            iSurgeon.surgeon$dispatch("1993665143", new Object[]{this});
            return;
        }
        o40.j jVar = o40.j.a;
        jVar.j2("MainOnStart");
        super/*com.aliexpress.framework.base.BaseSupervisorActivity*/.onStart();
        jVar.i2("MainOnStart");
    }

    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1031270129")) {
            iSurgeon.surgeon$dispatch("-1031270129", new Object[]{this});
        } else {
            super/*com.aliexpress.framework.base.BaseSupervisorActivity*/.onStop();
        }
    }

    public void onWindowFocusChanged(boolean hasFocus) {
        NavigationBarItemView navigationBarItemViewFindItemViewAt;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1924750737")) {
            iSurgeon.surgeon$dispatch("-1924750737", new Object[]{this, Boolean.valueOf(hasFocus)});
            return;
        }
        super/*android.app.Activity*/.onWindowFocusChanged(hasFocus);
        try {
            BottomNavigationView bottomNavigationView = this.f8480g;
            if (bottomNavigationView != null && (navigationBarItemViewFindItemViewAt = bottomNavigationView.findItemViewAt(0)) != null) {
                View viewFindViewById = navigationBarItemViewFindItemViewAt.findViewById(2131363670);
                kotlin.jvm.internal.i.e(viewFindViewById, "it.findViewById(R.id.gam…ar_item_small_label_view)");
                View viewFindViewById2 = navigationBarItemViewFindItemViewAt.findViewById(2131363669);
                kotlin.jvm.internal.i.e(viewFindViewById2, "it.findViewById(R.id.gam…ar_item_large_label_view)");
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                viewFindViewById.getLocationOnScreen(iArr);
                viewFindViewById2.getLocationOnScreen(iArr2);
                if (iArr[0] >= 10 || iArr2[0] >= 10) {
                    return;
                }
                bottomNavigationView.setPadding(com.aliexpress.service.utils.a.a(this, 10.0f), 0, 0, 0);
            }
        } catch (Exception unused) {
        }
    }

    public final void p0() {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1329959276")) {
            iSurgeon.surgeon$dispatch("1329959276", new Object[]{this});
            return;
        }
        if (isAlive()) {
            int iC = x40.c.a.c("houyiPopDelayTime", 1000);
            u0 u0Var = this.f8490q;
            if (u0Var.e()) {
                iC = 4000;
            }
            IGlobalHouyiFacadeService iGlobalHouyiFacadeService = (IGlobalHouyiFacadeService) com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
            if (u0Var.e()) {
                if (iGlobalHouyiFacadeService != null) {
                    iGlobalHouyiFacadeService.log(MY_LOG_TAG, "triggerGlobalHouyiPop, enableGlobalHouyi, ll_screen visible", new Object[0]);
                }
                ((GlobalHouyiMainPageViewModel) new z0(this).a(GlobalHouyiMainPageViewModel.class)).getScreenAnimated().f(this, new o(iGlobalHouyiFacadeService, this, 0));
            } else {
                if (iGlobalHouyiFacadeService != null) {
                    iGlobalHouyiFacadeService.log(MY_LOG_TAG, "triggerGlobalHouyiPop, enableGlobalHouyi, ll_screen invisible, invokeGlobalHouyiPopLogic directly", new Object[0]);
                }
                this.f8475b.postDelayed(new Runnable() { // from class: com.alibaba.aliexpresshd.home.ui.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i10) {
                            case 0:
                                MainActivity.q((MainActivity) this);
                                break;
                            case 1:
                                com.aliexpress.adc.monitor.g.a((JSONObject) this);
                                break;
                            case 2:
                                AIDetailToolbarHelper.doSearchHintAnime.1.1.2.a((ValueAnimator) this);
                                break;
                            case 3:
                                AEApp aEApp = ((r90.b) this).b;
                                if (aEApp != null) {
                                    aa0.t0.a.c(aEApp);
                                }
                                break;
                            default:
                                y30.b.c((IGlobalHouyiSearchImgResultCallback) this);
                                break;
                        }
                    }
                }, iC);
            }
        }
    }

    public void recreateMainUI() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "489891540")) {
            iSurgeon.surgeon$dispatch("489891540", new Object[]{this});
        }
    }

    public void refreshItem(int position, @Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1710070491")) {
            iSurgeon.surgeon$dispatch("1710070491", new Object[]{this, Integer.valueOf(position), drawable});
        }
    }

    public final void setinitialized() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "123643326")) {
            iSurgeon.surgeon$dispatch("123643326", new Object[]{this});
        } else {
            f8472s = true;
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }

    @Override // com.alibaba.aliexpresshd.home.ui.b
    public void updateStatusBarState() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "627748311")) {
            iSurgeon.surgeon$dispatch("627748311", new Object[]{this});
        } else {
            k0(this.f8479f);
        }
    }
}
