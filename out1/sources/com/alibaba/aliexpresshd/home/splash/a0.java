package com.alibaba.aliexpresshd.home.splash;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.window.SplashScreenView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.ahe.jscore.sdk.api.AHECallBackContext;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.aliexpresshd.home.splash.view.AnimationListSplashViewPager;
import com.alibaba.aliexpresshd.home.splash.view.ProgressPagerIndicator;
import com.alibaba.aliexpresshd.home.ui.CountDownView;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.aliexpresshd.home.ui.SplashPresenter$initSplashUIController$1;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.types.manage.ReachLimitProduct;
import com.aliexpress.android.aeaicart.ui.floor.CartHeaderComponent;
import com.aliexpress.android.globalhouyi.PopLayer;
import com.aliexpress.android.globalhouyiadapter.service.pojo.GlobalHouyiMainPageViewModel;
import com.aliexpress.android.home.base.vm.HomeMotionViewModel;
import com.aliexpress.android.placeorder.ui.popup.UseCouponDialogFragment;
import com.aliexpress.component.ahe.jscore.uniapi.util.AHEUniAPIUtil;
import com.aliexpress.component.monitor.launch.AppLauncherMonitor;
import com.aliexpress.framework.base.BaseTrafficActivity;
import com.aliexpress.module.addon.anc.biz.components.header.ANCHeaderVH;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.bumptech.glide.Glide;
import com.taobao.monitor.procedure.ViewToken;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a O = new a();

    @NotNull
    public static final AtomicBoolean P = new AtomicBoolean(false);

    @Nullable
    public static String Q;

    @Nullable
    public volatile Bitmap B;

    @Nullable
    public Bitmap[] C;

    @Nullable
    public nf1.c[] D;

    @Nullable
    public Bitmap[] E;

    @NotNull
    public final androidx.credentials.playservices.controllers.CreatePublicKeyCredential.a H;

    @NotNull
    public final com.alibaba.aliexpress.android.search.core.ahe.holder.o I;

    @NotNull
    public final androidx.p002lifecycle.d J;

    @NotNull
    public final androidx.p002lifecycle.e K;

    @NotNull
    public final k L;
    public boolean M;
    public boolean N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SplashPresenter$initSplashUIController$1 f8327a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public FrameLayout f8329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public RelativeLayout f8330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public ImageView f8331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public AppCompatImageView f8332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public ConstraintLayout f8333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public MotionLayout f8334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public ImageView f8335i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public ImageView f8336j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public CountDownView f8337k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public FrameLayout f8338l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public ViewPager f8339m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public ProgressPagerIndicator f8340n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public ConstraintLayout f8341o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public AnimationListSplashViewPager f8342p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public AppCompatTextView f8343q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public ConstraintLayout f8344r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public ConstraintLayout f8345s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public volatile Bitmap f8346t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public ImageView f8347u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public SplashScreen.Screen f8348v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public SplashScreen.GlobalControl f8349w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public WeakReference<FragmentActivity> f8350x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Handler f8328b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f8351y = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public volatile boolean f8352z = true;
    public volatile boolean A = true;

    @NotNull
    public final AtomicBoolean F = new AtomicBoolean(false);

    @NotNull
    public final AtomicBoolean G = new AtomicBoolean(false);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final String a() {
            Object obj;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1038093150")) {
                return (String) iSurgeon.surgeon$dispatch("-1038093150", new Object[]{this});
            }
            if (a0.Q == null) {
                try {
                    obj = Result.constructor-impl(ne.a.b(com.aidc.immortal.a.f6247a));
                } catch (Throwable th2) {
                    obj = Result.constructor-impl(kotlin.g.a(th2));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = CodeInputView.EMPTY_TEXT;
                }
                a0.Q = (String) obj;
            }
            com.aliexpress.service.utils.l.a("AESplash.SplashUIController", kotlin.jvm.internal.i.l(a0.Q, "getPageId: "), new Object[0]);
            String str = a0.Q;
            kotlin.jvm.internal.i.c(str);
            return str;
        }

        public final String b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-824786767")) {
                return (String) iSurgeon.surgeon$dispatch("-824786767", new Object[]{this});
            }
            String str = za0.k.d(za0.b.class).o() + ".SplashScreen.splashscreen.0";
            kotlin.jvm.internal.i.e(str, "StringBuilder()\n        …en.track.spmD).toString()");
            return str;
        }

        @NotNull
        public final AtomicBoolean c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "855809514") ? (AtomicBoolean) iSurgeon.surgeon$dispatch("855809514", new Object[]{this}) : a0.P;
        }

        public final void d(@NotNull String str, @NotNull SplashScreen.Screen screen, @Nullable HashMap<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "475921521")) {
                iSurgeon.surgeon$dispatch("475921521", new Object[]{this, str, screen, map});
                return;
            }
            kotlin.jvm.internal.i.f(screen, "task");
            try {
                a aVar = a0.O;
                String strB = aVar.b();
                Map<String, String> trackParams = SplashScreen.getTrackParams(screen);
                String strA = aVar.a();
                if (com.aliexpress.service.utils.x.f(strA)) {
                    kotlin.jvm.internal.i.e(trackParams, "map");
                    trackParams.put("pageId", strA);
                }
                if (map != null && map.size() > 0) {
                    trackParams.putAll(map);
                }
                ke.i.e(SplashScreen.track.SPLASH, str, strB, trackParams);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    public static final class b implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "988374230")) {
                iSurgeon.surgeon$dispatch("988374230", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-616040935")) {
                iSurgeon.surgeon$dispatch("-616040935", new Object[]{this, animator});
                return;
            }
            kotlin.jvm.internal.i.f(animator, "animation");
            a0 a0Var = a0.this;
            a0.A(a0Var);
            a0Var.f8327a.a(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-993017451")) {
                iSurgeon.surgeon$dispatch("-993017451", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-754253518")) {
                iSurgeon.surgeon$dispatch("-754253518", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }
    }

    public static final class c implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "120500057")) {
                iSurgeon.surgeon$dispatch("120500057", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "682324598")) {
                iSurgeon.surgeon$dispatch("682324598", new Object[]{this, animator});
                return;
            }
            kotlin.jvm.internal.i.f(animator, "animation");
            a0 a0Var = a0.this;
            a0.B(a0Var);
            a0Var.f8327a.a(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1860891624")) {
                iSurgeon.surgeon$dispatch("-1860891624", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1434507855")) {
                iSurgeon.surgeon$dispatch("1434507855", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }
    }

    public static final class d implements Animation.AnimationListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f8356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SplashScreen.Screen f8357c;

        public d(int i10, SplashScreen.Screen screen) {
            this.f8356b = i10;
            this.f8357c = screen;
        }

        public static void a(CountDownView countDownView, a0 a0Var, SplashScreen.Screen screen, View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2009872101")) {
                iSurgeon.surgeon$dispatch("2009872101", new Object[]{countDownView, a0Var, screen, view});
                return;
            }
            kotlin.jvm.internal.i.f(a0Var, "this$0");
            kotlin.jvm.internal.i.f(screen, "$task");
            countDownView.cancel();
            a aVar = a0.O;
            a0Var.S(SplashScreen.track.SKIP, screen, null);
            Handler handler = a0Var.f8328b;
            androidx.credentials.playservices.controllers.CreatePublicKeyCredential.a aVar2 = a0Var.H;
            handler.removeCallbacks(aVar2);
            handler.post(aVar2);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(@Nullable Animation animation) {
            final int i10 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-421561864")) {
                iSurgeon.surgeon$dispatch("-421561864", new Object[]{this, animation});
                return;
            }
            final a0 a0Var = a0.this;
            RelativeLayout relativeLayout = a0Var.f8330d;
            final CountDownView countDownView = relativeLayout == null ? null : (CountDownView) relativeLayout.findViewById(2131366433);
            if (countDownView != null) {
                countDownView.startCountDown(this.f8356b);
            }
            if (countDownView == null) {
                return;
            }
            final SplashScreen.Screen screen = this.f8357c;
            countDownView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpresshd.home.splash.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            a0.d.a((CountDownView) countDownView, (a0) a0Var, (SplashScreen.Screen) screen, view);
                            break;
                        default:
                            CartHeaderComponent.VH.Y((Context) screen, view, (CartHeaderComponent.VH) countDownView, (com.aliexpress.android.aeaicart.viewmodel.floor.b) a0Var);
                            break;
                    }
                }
            });
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(@Nullable Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-777723268")) {
                iSurgeon.surgeon$dispatch("-777723268", new Object[]{this, animation});
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(@Nullable Animation animation) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1396141905")) {
                iSurgeon.surgeon$dispatch("1396141905", new Object[]{this, animation});
            } else {
                AppLauncherMonitor.g(4);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [com.alibaba.aliexpresshd.home.splash.k] */
    public a0(@NotNull SplashPresenter$initSplashUIController$1 splashPresenter$initSplashUIController$1) {
        this.f8327a = splashPresenter$initSplashUIController$1;
        int i10 = 1;
        this.H = new androidx.credentials.playservices.controllers.CreatePublicKeyCredential.a(this, i10);
        this.I = new com.alibaba.aliexpress.android.search.core.ahe.holder.o(this, i10);
        this.J = new androidx.p002lifecycle.d(this, i10);
        this.K = new androidx.p002lifecycle.e(this, i10);
        final int i11 = 0;
        this.L = new Runnable() { // from class: com.alibaba.aliexpresshd.home.splash.k
            @Override // java.lang.Runnable
            public final void run() {
                switch (i11) {
                    case 0:
                        a0.k((a0) this);
                        break;
                    case 1:
                        UseCouponDialogFragment.L2((UseCouponDialogFragment) this);
                        break;
                    case 2:
                        BaseTrafficActivity.l((BaseTrafficActivity) this);
                        break;
                    case 3:
                        o61.g0.B((z61.a.a.a) this);
                        break;
                    default:
                        AHEUniAPIUtil.a((AHECallBackContext) this);
                        break;
                }
            }
        };
    }

    public static final void A(a0 a0Var) {
        a0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1087757938")) {
            iSurgeon.surgeon$dispatch("-1087757938", new Object[]{a0Var});
            return;
        }
        ConstraintLayout constraintLayout = a0Var.f8341o;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        ConstraintLayout constraintLayout2 = a0Var.f8341o;
        ViewParent parent = constraintLayout2 == null ? null : constraintLayout2.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        ConstraintLayout constraintLayout3 = a0Var.f8341o;
        if (constraintLayout3 != null) {
            if (viewGroup != null) {
                viewGroup.removeView(constraintLayout3);
            }
            com.aliexpress.service.utils.l.e("AESplash.SplashUIController", "removeAnimationListLayout, animationListLayout was removed", new Object[0]);
        }
    }

    public static final void B(a0 a0Var) {
        a0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1055032043")) {
            iSurgeon.surgeon$dispatch("1055032043", new Object[]{a0Var});
            return;
        }
        MotionLayout motionLayout = a0Var.f8334h;
        if (motionLayout != null) {
            motionLayout.setVisibility(8);
        }
        ImageView imageView = a0Var.f8335i;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        ImageView imageView2 = a0Var.f8336j;
        if (imageView2 != null) {
            imageView2.setImageBitmap(null);
        }
        MotionLayout motionLayout2 = a0Var.f8334h;
        ViewParent parent = motionLayout2 == null ? null : motionLayout2.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        MotionLayout motionLayout3 = a0Var.f8334h;
        if (motionLayout3 != null) {
            if (viewGroup != null) {
                viewGroup.removeView(motionLayout3);
            }
            com.aliexpress.service.utils.l.e("AESplash.SplashUIController", "removeFullScreenLayout, fullscreenRootLayout was removed", new Object[0]);
        }
    }

    public static final void C(a0 a0Var) {
        a0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1247607947")) {
            iSurgeon.surgeon$dispatch("1247607947", new Object[]{a0Var});
            return;
        }
        FrameLayout frameLayout = a0Var.f8338l;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ProgressPagerIndicator progressPagerIndicator = a0Var.f8340n;
        if (progressPagerIndicator != null) {
            progressPagerIndicator.onDestroy();
        }
        FrameLayout frameLayout2 = a0Var.f8338l;
        ViewParent parent = frameLayout2 == null ? null : frameLayout2.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        FrameLayout frameLayout3 = a0Var.f8338l;
        if (frameLayout3 != null) {
            if (viewGroup != null) {
                viewGroup.removeView(frameLayout3);
            }
            com.aliexpress.service.utils.l.e("AESplash.SplashUIController", "removeOnBoardingLayout, onBoardingRootLayout was removed", new Object[0]);
        }
    }

    public static final void D(a0 a0Var, Rect rect, ImageView imageView, ImageView imageView2) {
        a0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "528894650")) {
            iSurgeon.surgeon$dispatch("528894650", new Object[]{a0Var, rect, imageView, imageView2});
            return;
        }
        float fHeight = rect.height() / imageView.getHeight();
        float height = rect.top - ((imageView.getHeight() - rect.height()) / 2);
        imageView.animate().alpha(0.0f).scaleY(fHeight).translationY(height).setDuration(420L).start();
        imageView2.animate().scaleY(fHeight).translationY(height).setDuration(420L).start();
        ViewPropertyAnimator duration = imageView2.animate().alpha(1.0f).setDuration(280L);
        kotlin.jvm.internal.i.e(duration, "animImgView.animate().alpha(1F).setDuration(time1)");
        duration.setListener(new k0(duration, imageView2, a0Var));
        duration.start();
    }

    public static final void E(a0 a0Var, Rect rect, ImageView imageView) {
        a0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "653493173")) {
            iSurgeon.surgeon$dispatch("653493173", new Object[]{a0Var, rect, imageView});
            return;
        }
        com.aliexpress.service.utils.l.e("AESplash.SplashUIController", "toHomeFloorCenterAnim", new Object[0]);
        MotionLayout motionLayout = a0Var.f8334h;
        if (motionLayout == null) {
            return;
        }
        androidx.constraintlayout.motion.widget.r rVar = new androidx.constraintlayout.motion.widget.r(motionLayout);
        androidx.constraintlayout.motion.widget.r.b bVarA = fg.a.f13346a.a(rect, imageView, rVar);
        rVar.a(bVarA);
        motionLayout.setScene(rVar);
        motionLayout.setTransition(bVarA.f1093a);
        motionLayout.setTransitionDuration(400);
        motionLayout.setTransitionListener(new m0(a0Var));
        motionLayout.transitionToEnd();
    }

    public static final void F(a0 a0Var, Rect rect) {
        a0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-416111882")) {
            iSurgeon.surgeon$dispatch("-416111882", new Object[]{a0Var, rect});
            return;
        }
        com.aliexpress.service.utils.l.e("AESplash.SplashUIController", "toHomeFloorCircleAnim", new Object[0]);
        MotionLayout motionLayout = a0Var.f8334h;
        if (motionLayout == null) {
            return;
        }
        androidx.constraintlayout.motion.widget.r rVar = new androidx.constraintlayout.motion.widget.r(motionLayout);
        androidx.constraintlayout.motion.widget.r.b bVarA = fg.b.f13347a.a(rect, rVar);
        rVar.a(bVarA);
        motionLayout.setScene(rVar);
        motionLayout.setTransition(bVarA.f1093a);
        motionLayout.setTransitionDuration(800);
        motionLayout.setTransitionListener(new n0(a0Var));
        motionLayout.transitionToEnd();
    }

    public static final void G(a0 a0Var, Rect rect, final ImageView imageView, ImageView imageView2) {
        a0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2080147779")) {
            iSurgeon.surgeon$dispatch("2080147779", new Object[]{a0Var, rect, imageView, imageView2});
            return;
        }
        float width = imageView.getWidth();
        final float height = imageView.getHeight();
        final float fWidth = rect.width() / width;
        final float fCenterX = rect.centerX() - (width / 2.0f);
        final float fCenterY = rect.centerY() - (height / 2.0f);
        final float fHeight = rect.height() / fWidth;
        final int i10 = (int) width;
        final Rect rect2 = new Rect();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.aliexpresshd.home.splash.t
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Rect rect3 = rect2;
                a0.l(fWidth, imageView, fCenterX, fCenterY, height, fHeight, height, rect3, i10, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new o0(valueAnimatorOfFloat, a0Var));
        valueAnimatorOfFloat.start();
    }

    public static void a(ValueAnimator valueAnimator, a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2058222688")) {
            iSurgeon.surgeon$dispatch("-2058222688", new Object[]{a0Var, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(valueAnimator, "animation");
        ConstraintLayout constraintLayout = a0Var.f8345s;
        if (constraintLayout == null) {
            return;
        }
        float height = constraintLayout.getHeight();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        float fFloatValue = ((Float) animatedValue).floatValue();
        constraintLayout.setTranslationY((-fFloatValue) * height);
        constraintLayout.setAlpha(1.0f - fFloatValue);
    }

    public static void b(ValueAnimator valueAnimator, a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1733730006")) {
            iSurgeon.surgeon$dispatch("1733730006", new Object[]{a0Var, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(valueAnimator, "animation");
        RelativeLayout relativeLayout = a0Var.f8330d;
        if (relativeLayout == null) {
            return;
        }
        float width = relativeLayout.getWidth();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        float f10 = (-((Float) animatedValue).floatValue()) * width;
        relativeLayout.setTranslationX(f10);
        FrameLayout frameLayout = a0Var.f8329c;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setTranslationX(f10 + width);
    }

    public static void c(final a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-840905306")) {
            iSurgeon.surgeon$dispatch("-840905306", new Object[]{a0Var});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1702929719")) {
            iSurgeon2.surgeon$dispatch("1702929719", new Object[]{a0Var});
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.aliexpresshd.home.splash.p
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                a0.b(valueAnimator, this.f8418a);
            }
        });
        duration.addListener(new b0(a0Var));
        a0Var.W();
        duration.start();
    }

    public static void d(a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "506844260")) {
            iSurgeon.surgeon$dispatch("506844260", new Object[]{a0Var});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2054633723")) {
            iSurgeon2.surgeon$dispatch("2054633723", new Object[]{a0Var});
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
        duration.addUpdateListener(new com.alibaba.aliexpress.android.search.core.pop.feedback.c(a0Var, 1));
        duration.addListener(new c0(a0Var));
        a0Var.W();
        duration.start();
    }

    public static void e(ValueAnimator valueAnimator, a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258713565")) {
            iSurgeon.surgeon$dispatch("1258713565", new Object[]{a0Var, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(valueAnimator, "animation");
        FrameLayout frameLayout = a0Var.f8338l;
        if (frameLayout == null) {
            return;
        }
        float width = frameLayout.getWidth();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        float f10 = (-((Float) animatedValue).floatValue()) * width;
        frameLayout.setTranslationX(f10);
        FrameLayout frameLayout2 = a0Var.f8329c;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.setTranslationX(f10 + width);
    }

    public static void f(a0 a0Var, int i10, SplashScreen.Screen screen, int i11, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1328934341")) {
            iSurgeon.surgeon$dispatch("-1328934341", new Object[]{a0Var, Integer.valueOf(i10), screen, Integer.valueOf(i11), Boolean.valueOf(z10)});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(screen, "$task");
        if (z10) {
            a0Var.c0();
        } else {
            ViewPager viewPager = a0Var.f8339m;
            if (viewPager != null) {
                viewPager.setCurrentItem(i11 + 1);
            }
        }
        HashMap<String, String> mapB = androidx.appcompat.widget.k.b("splash_screen_type", "onboarding");
        mapB.put("image_num", String.valueOf(i10));
        mapB.put("image_order", String.valueOf(i11 + 1));
        a0Var.S(SplashScreen.track.CLICK, screen, mapB);
    }

    public static Pair g(Ref.LongRef longRef, long j10, a0 a0Var, MainActivity mainActivity, String str, int i10, Ref.LongRef longRef2, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139941949")) {
            return (Pair) iSurgeon.surgeon$dispatch("139941949", new Object[]{longRef, Long.valueOf(j10), a0Var, mainActivity, str, Integer.valueOf(i10), longRef2, eVar});
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        longRef.element = jElapsedRealtime - j10;
        String path = com.alibaba.aliexpresshd.home.splash.d.l(str).getPath();
        kotlin.jvm.internal.i.e(path, "getScreenCacheFile(imageUrl).path");
        Bitmap bitmapP = a0Var.P(mainActivity, path);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        StringBuilder sb2 = new StringBuilder("loadScreenMultipleImages, getBitmap index: ");
        sb2.append(i10);
        sb2.append(" cost: ");
        sb2.append(jElapsedRealtime2);
        sb2.append("ms, bitmap not null: ");
        sb2.append(bitmapP != null);
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", sb2.toString(), new Object[0]);
        longRef2.element = SystemClock.elapsedRealtime();
        return new Pair(Integer.valueOf(i10), bitmapP);
    }

    public static void h(ValueAnimator valueAnimator, a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541782376")) {
            iSurgeon.surgeon$dispatch("541782376", new Object[]{a0Var, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(valueAnimator, "animation");
        ConstraintLayout constraintLayout = a0Var.f8345s;
        if (constraintLayout == null) {
            return;
        }
        float height = constraintLayout.getHeight();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        float fFloatValue = ((Float) animatedValue).floatValue();
        constraintLayout.setTranslationY((-fFloatValue) * height);
        constraintLayout.setAlpha(1.0f - fFloatValue);
    }

    public static Bitmap i(Ref.LongRef longRef, long j10, a0 a0Var, MainActivity mainActivity, SplashScreen.Screen screen, Ref.LongRef longRef2, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-596065437")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-596065437", new Object[]{longRef, Long.valueOf(j10), a0Var, mainActivity, screen, longRef2, eVar});
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(screen, "$task");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        longRef.element = jElapsedRealtime - j10;
        String path = com.alibaba.aliexpresshd.home.splash.d.k(screen).getPath();
        kotlin.jvm.internal.i.e(path, "getScreenCacheFile(task).path");
        Bitmap bitmapP = a0Var.P(mainActivity, path);
        StringBuilder sbA = androidx.concurrent.futures.a.a(SystemClock.elapsedRealtime() - jElapsedRealtime, "loadScreenSingleImage, getBitmap cost: ", "ms, bitmap not null: ");
        sbA.append(bitmapP != null);
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", sbA.toString(), new Object[0]);
        longRef2.element = SystemClock.elapsedRealtime();
        return bitmapP;
    }

    public static void j(a0 a0Var, SplashScreen.Screen screen) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-523545952")) {
            iSurgeon.surgeon$dispatch("-523545952", new Object[]{a0Var, screen});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(screen, "$task");
        a0Var.c0();
        HashMap<String, String> map = new HashMap<>();
        map.put("splash_screen_type", "onboarding");
        a0Var.S(SplashScreen.track.AUTO_SKIP, screen, map);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0198  */
    /* JADX WARN: Code duplicated, block: B:129:0x024a  */
    public static void k(final a0 a0Var) {
        SplashScreen.AnimationPojo animationPojo;
        String str;
        SplashScreen.AnimationPojo animationPojo2;
        boolean z10;
        String str2;
        List<String> list;
        FragmentActivity fragmentActivity;
        SplashScreen.AnimationPojo animationPojo3;
        boolean z11;
        SplashScreen.AnimationPojo animationPojo4;
        List<String> list2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1410966837")) {
            iSurgeon.surgeon$dispatch("1410966837", new Object[]{a0Var});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        SplashScreen.Screen screen = a0Var.f8348v;
        final HomeMotionViewModel.b bVarT0 = null;
        if (a0Var.N(screen == null ? null : screen.interactiveType)) {
            com.aliexpress.service.utils.l.e("AESplash.SplashUIController", "runnableFullScreen, isNormalInteractiveTypeCompat, use normal", new Object[0]);
            a0Var.I();
            return;
        }
        SplashScreen.Screen screen2 = a0Var.f8348v;
        String str3 = screen2 == null ? null : screen2.interactiveType;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1602026816") ? ((Boolean) iSurgeon2.surgeon$dispatch("1602026816", new Object[]{a0Var, str3})).booleanValue() : "animation".equals(str3)) {
            a0Var.U(SplashScreen.track.TECH_ANIMATION_SHOULD_DISPLAY, a0Var.f8348v, null);
            CountDownView countDownView = a0Var.f8337k;
            if (countDownView != null) {
                countDownView.setVisibility(8);
            }
            if (!gg.a.b().f()) {
                a0Var.T("animation_not_enable_home_floor_motion", null);
                com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableFullScreen, animation not enable home floor motion, use normal", new Object[0]);
                a0Var.I();
                return;
            }
            SplashScreen.GlobalControl globalControl = a0Var.f8349w;
            long jLongValue = (globalControl != null ? Long.valueOf(globalControl.animationSplashInterval) : 0L).longValue();
            long jC = com.alibaba.aliexpresshd.home.splash.b.a().c();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jLongValue > 0 && jC > 0 && jCurrentTimeMillis - jC < jLongValue) {
                a0Var.T("animationSplashInterval_limit", null);
                com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableFullScreen, limitResult, use normal", new Object[0]);
                a0Var.I();
                return;
            }
            SplashScreen.Screen screen3 = a0Var.f8348v;
            if (screen3 == null || (animationPojo4 = screen3.animation) == null || (list2 = animationPojo4.animationBizIds) == null || list2.size() != 0) {
                SplashScreen.Screen screen4 = a0Var.f8348v;
                if (screen4 == null || (animationPojo = screen4.animation) == null || (str = animationPojo.animationTarget) == null) {
                    str = CodeInputView.EMPTY_TEXT;
                }
                if (!TextUtils.isEmpty(str)) {
                    SplashScreen.Screen screen5 = a0Var.f8348v;
                    final String str4 = (screen5 == null || (animationPojo2 = screen5.animation) == null) ? null : animationPojo2.animationTarget;
                    if (!"homeFloor".equals(str4) && !"homeFloorCircle".equals(str4) && !"homeFloorCenter".equals(str4) && !"homeGuessYouLike".equals(str4)) {
                        a0Var.T("animationTarget_not_homeFloor", null);
                        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableFullScreen, animationTarget not homeFloor, use normal", new Object[0]);
                        a0Var.I();
                        return;
                    }
                    if (!a0Var.f8351y) {
                        a0Var.T("isSelectedHomeTab_false", null);
                        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableFullScreen, isSelectedHomeTab false, use normal", new Object[0]);
                        a0Var.I();
                        return;
                    }
                    if ("homeGuessYouLike".equals(str4) && !gg.a.b().g()) {
                        a0Var.T("homeGuessYouLike_switch_off", null);
                        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableFullScreen, homeGuessYouLike switch off, use normal", new Object[0]);
                        a0Var.I();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    WeakReference<FragmentActivity> weakReference = a0Var.f8350x;
                    if (weakReference == null || (fragmentActivity = weakReference.get()) == null) {
                        z10 = false;
                    } else {
                        HomeMotionViewModel homeMotionViewModelA = androidx.fragment.app.p.a(fragmentActivity, HomeMotionViewModel.class);
                        SplashScreen.Screen screen6 = a0Var.f8348v;
                        List<String> list3 = (screen6 == null || (animationPojo3 = screen6.animation) == null) ? null : animationPojo3.animationBizIds;
                        if (list3 == null) {
                            z10 = false;
                        } else {
                            z10 = false;
                            for (String str5 : list3) {
                                kotlin.jvm.internal.i.e(str5, "id");
                                bVarT0 = homeMotionViewModelA.T0(str5);
                                com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "runnableFullScreen, getMotionModel, id: " + ((Object) str5) + ", model: " + bVarT0, new Object[0]);
                                if (bVarT0 != null) {
                                    com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "runnableFullScreen, check homeFloor model, [rect: " + bVarT0.d() + ", backgroundColor: " + ((Object) bVarT0.a()) + ", curStatusMsg: " + bVarT0.b() + ']', new Object[0]);
                                    if (bVarT0.d().isEmpty()) {
                                        z11 = false;
                                    } else {
                                        if ("homeFloor".equals(str4)) {
                                            String strA = bVarT0.a();
                                            if (strA == null) {
                                                strA = CodeInputView.EMPTY_TEXT;
                                            }
                                            if (TextUtils.isEmpty(strA)) {
                                                z11 = false;
                                            } else {
                                                z11 = true;
                                            }
                                        } else {
                                            z11 = true;
                                        }
                                        z10 = true;
                                    }
                                    if (!z11 && !TextUtils.isEmpty(bVarT0.b())) {
                                        arrayList.add(bVarT0.b());
                                    }
                                }
                            }
                        }
                    }
                    if (!z10) {
                        a0Var.T("homeFloor_not_ready", TextUtils.join("_", arrayList));
                        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableFullScreen, homeFloorReady false, use normal", new Object[0]);
                        a0Var.I();
                        return;
                    }
                    com.aliexpress.service.utils.l.e("AESplash.SplashUIController", "runnableFullScreen, homeFloorReady true, use animation to homeFloor", new Object[0]);
                    SplashScreen.Screen screen7 = a0Var.f8348v;
                    if (screen7 != null) {
                        HashMap<String, String> map = new HashMap<>();
                        SplashScreen.AnimationPojo animationPojo5 = screen7.animation;
                        if (animationPojo5 != null && (list = animationPojo5.animationBizIds) != null) {
                            map.put("animationBizIds", TextUtils.join("_", list));
                        }
                        SplashScreen.AnimationPojo animationPojo6 = screen7.animation;
                        if (animationPojo6 != null && (str2 = animationPojo6.animationTarget) != null) {
                            map.put("animationTarget", str2);
                        }
                        O.d(SplashScreen.track.MOTION_DISPLAY, screen7, map);
                    }
                    kotlin.jvm.internal.i.c(bVarT0);
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1069609853")) {
                        iSurgeon3.surgeon$dispatch("-1069609853", new Object[]{a0Var, bVarT0, str4});
                        return;
                    }
                    StringBuilder sbA = androidx.appcompat.view.a.a("doAnimationFullScreenAnimHomeFloor, animationTarget: ", str4, ", motionModel [rect: ");
                    sbA.append(bVarT0.d());
                    sbA.append(", backgroundColor: ");
                    sbA.append((Object) bVarT0.a());
                    sbA.append(']');
                    com.aliexpress.service.utils.l.e("AESplash.SplashUIController", sbA.toString(), new Object[0]);
                    try {
                        PopLayer.m().M();
                        Result.constructor-impl(kotlin.l.a);
                    } catch (Throwable th2) {
                        Result.constructor-impl(kotlin.g.a(th2));
                    }
                    com.alibaba.aliexpresshd.home.splash.b.a().l(System.currentTimeMillis());
                    zk.a.a(new kv1.p<ImageView, ImageView, kotlin.l>() { // from class: com.alibaba.aliexpresshd.home.splash.SplashUIController$doAnimationFullScreenAnimHomeFloor$2
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((ImageView) obj, (ImageView) obj2);
                            return kotlin.l.a;
                        }

                        public final void invoke(@NotNull ImageView imageView, @NotNull ImageView imageView2) {
                            Object obj;
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "-1480526730")) {
                                iSurgeon4.surgeon$dispatch("-1480526730", new Object[]{this, imageView, imageView2});
                                return;
                            }
                            kotlin.jvm.internal.i.f(imageView, "fgImgView");
                            kotlin.jvm.internal.i.f(imageView2, "animImgView");
                            b.b.b("home_splash_motion_event_prepared", 1000, EventCenter.b());
                            if ("homeFloorCircle".equals(str4)) {
                                a0.F(a0Var, bVarT0.d());
                            }
                            if ("homeFloorCenter".equals(str4)) {
                                a0.E(a0Var, bVarT0.d(), imageView);
                            }
                            if ("homeFloor".equals(str4)) {
                                try {
                                    imageView2.setBackgroundColor(Color.parseColor(bVarT0.a()));
                                    Result.constructor-impl(kotlin.l.a);
                                } catch (Throwable th3) {
                                    Result.constructor-impl(kotlin.g.a(th3));
                                }
                                a0.D(a0Var, bVarT0.d(), imageView, imageView2);
                            }
                            if ("homeGuessYouLike".equals(str4)) {
                                String strA2 = bVarT0.a();
                                if (strA2 != null) {
                                    try {
                                        imageView2.setBackgroundColor(Color.parseColor(strA2));
                                        obj = Result.constructor-impl(kotlin.l.a);
                                    } catch (Throwable th4) {
                                        obj = Result.constructor-impl(kotlin.g.a(th4));
                                    }
                                    Result.box-impl(obj);
                                }
                                a0.G(a0Var, bVarT0.d(), imageView, imageView2);
                            }
                        }
                    }, a0Var.f8335i, a0Var.f8336j);
                    return;
                }
            }
            a0Var.T("animation_data_invalid", null);
            com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableFullScreen, animation data invalid, use normal", new Object[0]);
            a0Var.I();
        }
    }

    public static void l(float f10, ImageView imageView, float f11, float f12, float f13, float f14, float f15, Rect rect, int i10, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-490675369")) {
            iSurgeon.surgeon$dispatch("-490675369", new Object[]{Float.valueOf(f10), imageView, Float.valueOf(f11), Float.valueOf(f12), Float.valueOf(f13), Float.valueOf(f14), Float.valueOf(f15), rect, Integer.valueOf(i10), valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f16 = ((f10 - 1.0f) * fFloatValue) + 1.0f;
        imageView.setScaleX(f16);
        imageView.setScaleY(f16);
        imageView.setTranslationX(f11 * fFloatValue);
        imageView.setTranslationY(f12 * fFloatValue);
        imageView.setAlpha(1.0f - fFloatValue);
        float f17 = ((f14 - f13) * fFloatValue) + f13;
        float f18 = (f15 - f17) / 2.0f;
        rect.set(0, (int) f18, i10, (int) (f18 + f17));
        imageView.setClipBounds(rect);
    }

    public static void m(a0 a0Var, SplashScreen.Screen screen, FragmentActivity fragmentActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2122645135")) {
            iSurgeon.surgeon$dispatch("-2122645135", new Object[]{a0Var, screen, fragmentActivity, view});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(screen, "$task");
        kotlin.jvm.internal.i.f(fragmentActivity, "$activity");
        a0Var.S(SplashScreen.track.CLICK, screen, null);
        Nav.d(fragmentActivity).z(screen.destinationUrl);
        Handler handler = a0Var.f8328b;
        androidx.credentials.playservices.controllers.CreatePublicKeyCredential.a aVar = a0Var.H;
        handler.removeCallbacks(aVar);
        handler.postDelayed(aVar, 1000L);
    }

    public static void n(a0 a0Var, int i10, SplashScreen.Screen screen, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "11759145")) {
            iSurgeon.surgeon$dispatch("11759145", new Object[]{a0Var, Integer.valueOf(i10), screen, view});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(screen, "$task");
        a0Var.c0();
        HashMap<String, String> map = new HashMap<>();
        map.put("splash_screen_type", "onboarding");
        map.put("image_num", String.valueOf(i10));
        ViewPager viewPager = a0Var.f8339m;
        map.put("image_order", String.valueOf((viewPager == null ? -2 : viewPager.getCurrentItem()) + 1));
        a0Var.S(SplashScreen.track.SKIP, screen, map);
    }

    public static void o(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-691650118")) {
            iSurgeon.surgeon$dispatch("-691650118", new Object[]{view});
        }
    }

    public static void p(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-949307680")) {
            iSurgeon.surgeon$dispatch("-949307680", new Object[]{view});
        }
    }

    public static void q(MainActivity mainActivity, a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "728900927")) {
            iSurgeon.surgeon$dispatch("728900927", new Object[]{mainActivity, a0Var});
        } else {
            kotlin.jvm.internal.i.f(a0Var, "this$0");
            oi.d.d(mainActivity, a0Var.f8329c);
        }
    }

    public static void r(a0 a0Var, SplashScreen.Screen screen, FragmentActivity fragmentActivity, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "240976971")) {
            iSurgeon.surgeon$dispatch("240976971", new Object[]{a0Var, screen, fragmentActivity, view});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(screen, "$task");
        kotlin.jvm.internal.i.f(fragmentActivity, "$activity");
        a0Var.S(SplashScreen.track.CLICK, screen, null);
        Nav.d(fragmentActivity).z(screen.destinationUrl);
        Handler handler = a0Var.f8328b;
        handler.removeCallbacks(a0Var.L);
        com.alibaba.aliexpress.android.search.core.ahe.holder.o oVar = a0Var.I;
        handler.removeCallbacks(oVar);
        handler.postDelayed(oVar, 1000L);
    }

    public static void s(ValueAnimator valueAnimator, a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716367227")) {
            iSurgeon.surgeon$dispatch("1716367227", new Object[]{a0Var, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(valueAnimator, "animation");
        MotionLayout motionLayout = a0Var.f8334h;
        if (motionLayout == null) {
            return;
        }
        float width = motionLayout.getWidth();
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
        float f10 = (-((Float) animatedValue).floatValue()) * width;
        motionLayout.setTranslationX(f10);
        FrameLayout frameLayout = a0Var.f8329c;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setTranslationX(f10 + width);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0212  */
    /* JADX WARN: Code duplicated, block: B:93:0x017e  */
    public static void t(final a0 a0Var) {
        SplashScreen.AnimationPojo animationPojo;
        String str;
        SplashScreen.AnimationPojo animationPojo2;
        HomeMotionViewModel.b bVarT0;
        boolean z10;
        int iG;
        Object obj;
        ImageView imageView;
        List<SplashScreen.AnimationResource> list;
        SplashScreen.AnimationResource animationResource;
        String str2;
        String str3;
        List<String> list2;
        FragmentActivity fragmentActivity;
        SplashScreen.AnimationPojo animationPojo3;
        boolean z11;
        SplashScreen.AnimationPojo animationPojo4;
        List<String> list3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1149900804")) {
            iSurgeon.surgeon$dispatch("1149900804", new Object[]{a0Var});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        SplashScreen.Screen screen = a0Var.f8348v;
        if (a0Var.N(screen == null ? null : screen.interactiveType)) {
            com.aliexpress.service.utils.l.e("AESplash.SplashUIController", "runnableAnimationList, isNormalInteractiveTypeCompat, use normal", new Object[0]);
            a0Var.H();
            return;
        }
        SplashScreen.Screen screen2 = a0Var.f8348v;
        String str4 = screen2 == null ? null : screen2.interactiveType;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1602026816") ? ((Boolean) iSurgeon2.surgeon$dispatch("1602026816", new Object[]{a0Var, str4})).booleanValue() : "animation".equals(str4)) {
            a0Var.U(SplashScreen.track.TECH_ANIMATION_SHOULD_DISPLAY, a0Var.f8348v, null);
            if (!gg.a.b().f()) {
                a0Var.T("animation_not_enable_home_floor_motion", null);
                com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableAnimationList, animation not enable home floor motion, use normal", new Object[0]);
                a0Var.H();
                return;
            }
            SplashScreen.GlobalControl globalControl = a0Var.f8349w;
            long jLongValue = (globalControl != null ? Long.valueOf(globalControl.animationSplashInterval) : 0L).longValue();
            long jC = com.alibaba.aliexpresshd.home.splash.b.a().c();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jLongValue > 0 && jC > 0 && jCurrentTimeMillis - jC < jLongValue) {
                a0Var.T("animationSplashInterval_limit", null);
                com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableAnimationList, limitResult, use normal", new Object[0]);
                a0Var.H();
                return;
            }
            SplashScreen.Screen screen3 = a0Var.f8348v;
            if (screen3 == null || (animationPojo4 = screen3.animation) == null || (list3 = animationPojo4.animationBizIds) == null || list3.size() != 0) {
                SplashScreen.Screen screen4 = a0Var.f8348v;
                String str5 = CodeInputView.EMPTY_TEXT;
                if (screen4 == null || (animationPojo = screen4.animation) == null || (str = animationPojo.animationTarget) == null) {
                    str = CodeInputView.EMPTY_TEXT;
                }
                if (!TextUtils.isEmpty(str)) {
                    SplashScreen.Screen screen5 = a0Var.f8348v;
                    String str6 = (screen5 == null || (animationPojo2 = screen5.animation) == null) ? null : animationPojo2.animationTarget;
                    if (!"homeFloor".equals(str6) && !"homeFloorCircle".equals(str6) && !"homeFloorCenter".equals(str6)) {
                        a0Var.T("animationTarget_not_homeFloor", null);
                        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableAnimationList, animationTarget not homeFloor, use normal", new Object[0]);
                        a0Var.H();
                        return;
                    }
                    if (!a0Var.f8351y) {
                        a0Var.T("isSelectedHomeTab_false", null);
                        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableAnimationList, isSelectedHomeTab false, use normal", new Object[0]);
                        a0Var.H();
                        return;
                    }
                    if (gg.a.b().e()) {
                        a0Var.T("isSelectedHomeTab_false", null);
                        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableAnimationList, isSelectedHomeTab false, use normal", new Object[0]);
                        a0Var.H();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    WeakReference<FragmentActivity> weakReference = a0Var.f8350x;
                    if (weakReference == null || (fragmentActivity = weakReference.get()) == null) {
                        bVarT0 = null;
                        z10 = false;
                    } else {
                        HomeMotionViewModel homeMotionViewModelA = androidx.fragment.app.p.a(fragmentActivity, HomeMotionViewModel.class);
                        SplashScreen.Screen screen6 = a0Var.f8348v;
                        List<String> list4 = (screen6 == null || (animationPojo3 = screen6.animation) == null) ? null : animationPojo3.animationBizIds;
                        if (list4 == null) {
                            bVarT0 = null;
                            z10 = false;
                        } else {
                            bVarT0 = null;
                            z10 = false;
                            for (String str7 : list4) {
                                kotlin.jvm.internal.i.e(str7, "id");
                                bVarT0 = homeMotionViewModelA.T0(str7);
                                if (bVarT0 != null) {
                                    com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "runnableAnimationList, check homeFloor model, [motionRectArray: " + bVarT0.c() + ", backgroundColor: " + ((Object) bVarT0.a()) + ", curStatusMsg: " + bVarT0.b() + ']', new Object[0]);
                                    if (bVarT0.c().length >= 2) {
                                        if ("homeFloor".equals(str6)) {
                                            String strA = bVarT0.a();
                                            if (strA == null) {
                                                strA = CodeInputView.EMPTY_TEXT;
                                            }
                                            if (TextUtils.isEmpty(strA)) {
                                                z11 = false;
                                            } else {
                                                z11 = true;
                                            }
                                        } else {
                                            z11 = true;
                                        }
                                        z10 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (!z11 && !TextUtils.isEmpty(bVarT0.b())) {
                                        arrayList.add(bVarT0.b());
                                    }
                                }
                            }
                        }
                    }
                    if (!z10) {
                        a0Var.T("homeFloor_not_ready", TextUtils.join("_", arrayList));
                        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableAnimationList, homeFloorReady false, use normal", new Object[0]);
                        a0Var.H();
                        return;
                    }
                    com.aliexpress.service.utils.l.e("AESplash.SplashUIController", "runnableAnimationList, homeFloorReady true, use animation to homeFloor", new Object[0]);
                    SplashScreen.Screen screen7 = a0Var.f8348v;
                    if (screen7 != null) {
                        HashMap<String, String> map = new HashMap<>();
                        SplashScreen.AnimationPojo animationPojo5 = screen7.animation;
                        if (animationPojo5 != null && (list2 = animationPojo5.animationBizIds) != null) {
                            map.put("animationBizIds", TextUtils.join("_", list2));
                        }
                        SplashScreen.AnimationPojo animationPojo6 = screen7.animation;
                        if (animationPojo6 != null && (str3 = animationPojo6.animationTarget) != null) {
                            map.put("animationTarget", str3);
                        }
                        O.d(SplashScreen.track.MOTION_DISPLAY, screen7, map);
                    }
                    kotlin.jvm.internal.i.c(bVarT0);
                    if (bVarT0.c()[1] != null) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "909226656")) {
                            iSurgeon3.surgeon$dispatch("909226656", new Object[]{a0Var, bVarT0, str6});
                            return;
                        }
                        StringBuilder sbA = androidx.appcompat.view.a.a("doAnimationListAnimHomeFloor, animationTarget: ", str6, ", motionModel [motionRectArray: ");
                        sbA.append(bVarT0.c());
                        sbA.append(", backgroundColor: ");
                        sbA.append((Object) bVarT0.a());
                        sbA.append(']');
                        com.aliexpress.service.utils.l.e("AESplash.SplashUIController", sbA.toString(), new Object[0]);
                        try {
                            PopLayer.m().M();
                            Result.constructor-impl(kotlin.l.a);
                        } catch (Throwable th2) {
                            Result.constructor-impl(kotlin.g.a(th2));
                        }
                        com.alibaba.aliexpresshd.home.splash.b.a().l(System.currentTimeMillis());
                        AnimationListSplashViewPager animationListSplashViewPager = a0Var.f8342p;
                        if ((animationListSplashViewPager == null ? null : animationListSplashViewPager.getAdapter()) != null) {
                            AnimationListSplashViewPager animationListSplashViewPager2 = a0Var.f8342p;
                            androidx.viewpager.widget.a adapter = animationListSplashViewPager2 == null ? null : animationListSplashViewPager2.getAdapter();
                            if (adapter == null) {
                                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.aliexpresshd.home.splash.view.AnimationListSplashViewPagerAdapter");
                            }
                            iG = ((hg.a) adapter).g();
                        } else {
                            iG = 0;
                        }
                        ImageView imageView2 = a0Var.f8347u;
                        if (imageView2 != null) {
                            Bitmap[] bitmapArr = a0Var.E;
                            imageView2.setImageBitmap(bitmapArr == null ? null : bitmapArr[iG]);
                        }
                        EventCenter eventCenterB = EventCenter.b();
                        EventType eventTypeBuild = EventType.build("home_splash_motion_event_prepared", 1000);
                        SplashScreen.Screen screen8 = a0Var.f8348v;
                        if (screen8 != null && (list = screen8.animationResources) != null && (animationResource = list.get(iG)) != null && (str2 = animationResource.code) != null) {
                            str5 = str2;
                        }
                        eventCenterB.d(EventBean.build(eventTypeBuild, str5));
                        if ("homeFloor".equals(str6)) {
                            ImageView imageView3 = a0Var.f8347u;
                            if (imageView3 != null) {
                                try {
                                    imageView3.setBackgroundColor(Color.parseColor(bVarT0.a()));
                                    obj = Result.constructor-impl(kotlin.l.a);
                                } catch (Throwable th3) {
                                    obj = Result.constructor-impl(kotlin.g.a(th3));
                                }
                                Result.box-impl(obj);
                            }
                            Rect rect = bVarT0.c()[1];
                            ISurgeon iSurgeon4 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon4, "-1063558532")) {
                                iSurgeon4.surgeon$dispatch("-1063558532", new Object[]{a0Var, rect});
                                return;
                            }
                            a0Var.e0();
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
                            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.aliexpresshd.home.splash.r
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    a0.a(valueAnimator, this.f8426a);
                                }
                            });
                            ViewPropertyAnimator duration2 = (rect == null || (imageView = a0Var.f8347u) == null) ? null : imageView.animate().scaleX(rect.width() / imageView.getWidth()).scaleY(rect.height() / imageView.getHeight()).translationX(rect.centerX() - ((imageView.getWidth() / 2) + imageView.getLeft())).translationY(rect.centerY() - ((imageView.getHeight() / 2) + imageView.getTop())).setDuration(200L);
                            ObjectAnimator duration3 = ObjectAnimator.ofFloat(a0Var.f8333g, "alpha", 1.0f, 0.0f).setDuration(200L);
                            kotlin.jvm.internal.i.e(duration3, "ofFloat(logo_container, …uration(animationDuraton)");
                            ObjectAnimator duration4 = ObjectAnimator.ofFloat(a0Var.f8347u, "alpha", 1.0f, 0.4f).setDuration(200L);
                            kotlin.jvm.internal.i.e(duration4, "ofFloat(animationListAni…uration(animationDuraton)");
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(duration, duration3, duration4);
                            if (duration2 != null) {
                                duration2.start();
                            }
                            animatorSet.addListener(new l0(a0Var));
                            a0Var.W();
                            animatorSet.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            a0Var.T("animation_data_invalid", null);
            com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "runnableAnimationList, animation data invalid, use normal", new Object[0]);
            a0Var.H();
        }
    }

    public static void u(a0 a0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1215533443")) {
            iSurgeon.surgeon$dispatch("1215533443", new Object[]{a0Var});
        } else {
            kotlin.jvm.internal.i.f(a0Var, "this$0");
            a0Var.I();
        }
    }

    public static void v(SplashScreenView splashScreenView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1061479681")) {
            iSurgeon.surgeon$dispatch("1061479681", new Object[]{splashScreenView});
            return;
        }
        kotlin.jvm.internal.i.f(splashScreenView, "view");
        com.aliexpress.service.utils.l.e("AESplash.SplashUIController", "onSplashScreenExit, remove SplashScreenView", new Object[0]);
        splashScreenView.remove();
    }

    public static void w(a0 a0Var, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-451508344")) {
            iSurgeon.surgeon$dispatch("-451508344", new Object[]{a0Var, view});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        AnimationListSplashViewPager animationListSplashViewPager = a0Var.f8342p;
        if ((animationListSplashViewPager == null ? null : animationListSplashViewPager.getAdapter()) != null) {
            AnimationListSplashViewPager animationListSplashViewPager2 = a0Var.f8342p;
            androidx.viewpager.widget.a adapter = animationListSplashViewPager2 != null ? animationListSplashViewPager2.getAdapter() : null;
            if (adapter == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.aliexpresshd.home.splash.view.AnimationListSplashViewPagerAdapter");
            }
            ((hg.a) adapter).h();
        }
    }

    public static void x(a0 a0Var, SplashScreen.Screen screen, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "215050771")) {
            iSurgeon.surgeon$dispatch("215050771", new Object[]{a0Var, screen, view});
            return;
        }
        kotlin.jvm.internal.i.f(a0Var, "this$0");
        kotlin.jvm.internal.i.f(screen, "$task");
        CountDownView countDownView = a0Var.f8337k;
        if (countDownView != null) {
            countDownView.cancel();
        }
        a0Var.S(SplashScreen.track.SKIP, screen, null);
        Handler handler = a0Var.f8328b;
        k kVar = a0Var.L;
        handler.removeCallbacks(kVar);
        handler.post(kVar);
    }

    public static final nf1.c y(a0 a0Var, FragmentActivity fragmentActivity, String str) {
        byte[] byteArray;
        a0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10382840")) {
            return (nf1.c) iSurgeon.surgeon$dispatch("10382840", new Object[]{a0Var, fragmentActivity, str});
        }
        nf1.c cVar = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(str));
            try {
                qe.d dVar = new qe.d(fileInputStream);
                try {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "477450197")) {
                        byteArray = (byte[]) iSurgeon2.surgeon$dispatch("477450197", new Object[]{a0Var, dVar});
                    } else {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i10 = dVar.read(bArr);
                            if (i10 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i10);
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                        kotlin.jvm.internal.i.e(byteArray, "byteBuffer.toByteArray()");
                    }
                    dVar.close();
                    fileInputStream.close();
                    while (cVar == null) {
                        try {
                            cVar = (nf1.c) Glide.with(fragmentActivity.getApplicationContext()).l().b0(byteArray).d0(Integer.MIN_VALUE, Integer.MIN_VALUE).get();
                        } catch (Throwable th2) {
                            com.aliexpress.service.utils.l.c("AESplash.SplashUIController", kotlin.jvm.internal.i.l(th2.getMessage(), "Error loading gif: "), new Object[0]);
                        }
                    }
                    com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "loadGifDrawable, tryTime: 0, gifDrawable not null: true", new Object[0]);
                    return cVar;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        kotlin.io.b.a(dVar, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    kotlin.io.b.a(fileInputStream, th5);
                    throw th6;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static final void z(a0 a0Var) {
        String string;
        SplashScreen.AnimationResource animationResource;
        String str;
        a0Var.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150843935")) {
            iSurgeon.surgeon$dispatch("-1150843935", new Object[]{a0Var});
            return;
        }
        a0Var.b0();
        AnimationListSplashViewPager animationListSplashViewPager = a0Var.f8342p;
        androidx.viewpager.widget.a adapter = animationListSplashViewPager == null ? null : animationListSplashViewPager.getAdapter();
        if (adapter == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.aliexpresshd.home.splash.view.AnimationListSplashViewPagerAdapter");
        }
        int iG = ((hg.a) adapter).g();
        HashMap<String, String> map = new HashMap<>();
        map.put("animationIndex", String.valueOf(1 + iG));
        SplashScreen.Screen screen = a0Var.f8348v;
        kotlin.jvm.internal.i.c(screen);
        String str2 = screen.splashBizCode;
        String str3 = CodeInputView.EMPTY_TEXT;
        if (str2 == null || (string = str2.toString()) == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        map.put("bizCode", string);
        SplashScreen.Screen screen2 = a0Var.f8348v;
        kotlin.jvm.internal.i.c(screen2);
        List<SplashScreen.AnimationResource> list = screen2.animationResources;
        if (list == null || (animationResource = list.get(iG)) == null || (str = animationResource.code) == null) {
            str = CodeInputView.EMPTY_TEXT;
        }
        map.put("code", str);
        map.put("downgradeGif", String.valueOf(gg.a.b().e()));
        SplashScreen.Screen screen3 = a0Var.f8348v;
        kotlin.jvm.internal.i.c(screen3);
        String str4 = screen3.abKey;
        if (str4 == null) {
            str4 = CodeInputView.EMPTY_TEXT;
        }
        map.put("abKey", str4);
        SplashScreen.Screen screen4 = a0Var.f8348v;
        kotlin.jvm.internal.i.c(screen4);
        String str5 = screen4.abValue;
        if (str5 != null) {
            str3 = str5;
        }
        map.put("abValue", str3);
        SplashScreen.Screen screen5 = a0Var.f8348v;
        kotlin.jvm.internal.i.c(screen5);
        a0Var.S(SplashScreen.track.BOTTOM, screen5, map);
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "iv_button click", new Object[0]);
    }

    public final void H() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1136597060")) {
            iSurgeon.surgeon$dispatch("1136597060", new Object[]{this});
            return;
        }
        e0();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.aliexpresshd.home.splash.n
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                a0.h(valueAnimator, this.f8413a);
            }
        });
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.f8333g, "alpha", 1.0f, 0.0f).setDuration(200L);
        kotlin.jvm.internal.i.e(duration2, "ofFloat(logo_container, …uration(animationDuraton)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(duration, duration2);
        animatorSet.addListener(new b());
        W();
        animatorSet.start();
    }

    public final void I() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1862057819")) {
            iSurgeon.surgeon$dispatch("1862057819", new Object[]{this});
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.aliexpresshd.home.splash.o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                a0.s(valueAnimator, this.f8415a);
            }
        });
        duration.addListener(new c());
        W();
        duration.start();
    }

    @Nullable
    public final SplashScreen.Screen J() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "180513740")) {
            return (SplashScreen.Screen) iSurgeon.surgeon$dispatch("180513740", new Object[]{this});
        }
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", kotlin.jvm.internal.i.l(this.f8348v, "getCurrentScreen, screenData: "), new Object[0]);
        return this.f8348v;
    }

    public final int K(SplashScreen.Screen screen) {
        int i10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-567745002")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-567745002", new Object[]{this, screen})).intValue();
        }
        if (!gg.a.b().h() || (i10 = screen.duration) <= 0) {
            return 3;
        }
        return i10;
    }

    public final HashMap<String, String> L(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-984779200") ? (HashMap) iSurgeon.surgeon$dispatch("-984779200", new Object[]{this, str, str2}) : android.taobao.windvane.jsbridge.c.a("stage", str, "reason", str2);
    }

    public final boolean M(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248696426")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-248696426", new Object[]{this, str})).booleanValue();
        }
        if (str != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!(InstrumentAPI.support(iSurgeon2, "-2133544008") ? ((Boolean) iSurgeon2.surgeon$dispatch("-2133544008", new Object[]{this, str})).booleanValue() : "halfScreen".equals(str))) {
                return false;
            }
        }
        return true;
    }

    public final boolean N(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1565048759")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1565048759", new Object[]{this, str})).booleanValue();
        }
        if (str != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!(InstrumentAPI.support(iSurgeon2, "1404677785") ? ((Boolean) iSurgeon2.surgeon$dispatch("1404677785", new Object[]{this, str})).booleanValue() : AHETabItemWidgetNode.TYPE_NORMAL.equals(str))) {
                return false;
            }
        }
        return true;
    }

    public final boolean O() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "748027417")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("748027417", new Object[]{this})).booleanValue();
        }
        if (gg.a.b().h()) {
            return this.f8348v != null;
        }
        RelativeLayout relativeLayout = this.f8330d;
        return relativeLayout != null && relativeLayout.getVisibility() == 0;
    }

    public final Bitmap P(FragmentActivity fragmentActivity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1043902256")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1043902256", new Object[]{this, fragmentActivity, str});
        }
        DisplayMetrics displayMetrics = fragmentActivity.getResources().getDisplayMetrics();
        Bitmap bitmapF = null;
        int i10 = 0;
        while (i10 < 3) {
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                if (gg.a.b().k()) {
                    config = Bitmap.Config.RGB_565;
                }
                bitmapF = com.alibaba.aliexpress.painter.util.i.f(fragmentActivity.getApplicationContext(), str, displayMetrics.widthPixels, displayMetrics.heightPixels, config);
            } catch (Exception e10) {
                com.aliexpress.service.utils.l.c("AESplash.SplashUIController", e10.toString(), new Object[0]);
            } catch (OutOfMemoryError unused) {
            }
            if (bitmapF != null) {
                break;
            }
            i10++;
        }
        StringBuilder sbA = androidx.core.app.q.a(i10, "loadBitmap, tryTime: ", ", bitmap not null: ");
        sbA.append(bitmapF != null);
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", sbA.toString(), new Object[0]);
        return bitmapF;
    }

    public final void Q(final MainActivity mainActivity, final SplashScreen.Screen screen) {
        final a0 a0Var = this;
        SplashScreen.Screen screen2 = screen;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-776449332")) {
            iSurgeon.surgeon$dispatch("-776449332", new Object[]{a0Var, mainActivity, screen2});
            return;
        }
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "loadScreen start", new Object[0]);
        boolean zIsOnBoardingSplashType = SplashScreen.isOnBoardingSplashType(screen2.splashType);
        d61.d.a aVar = d61.d.a.e;
        if (zIsOnBoardingSplashType) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "2131372116")) {
                iSurgeon2.surgeon$dispatch("2131372116", new Object[]{a0Var, mainActivity, screen2});
                return;
            }
            com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "loadScreenMultipleImages start", new Object[0]);
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = -1L;
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = -1L;
            int size = screen2.images.size();
            CountDownLatch countDownLatch = new CountDownLatch(size);
            Bitmap[] bitmapArr = new Bitmap[size];
            for (int i10 = 0; i10 < size; i10++) {
                bitmapArr[i10] = null;
            }
            a0Var.C = bitmapArr;
            List<String> list = screen2.images;
            kotlin.jvm.internal.i.e(list, "task.images");
            final int i11 = 0;
            for (Object obj : list) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    kotlin.collections.r.l();
                    throw null;
                }
                final String str = (String) obj;
                d61.d dVarB = d61.e.b();
                final Ref.LongRef longRef3 = longRef2;
                d61.f.a aVar2 = new d61.f.a() { // from class: com.alibaba.aliexpresshd.home.splash.q
                    public final Object run(d61.f.b bVar) {
                        Ref.LongRef longRef4 = longRef3;
                        return a0.g(longRef, jElapsedRealtime, a0Var, mainActivity, str, i11, longRef4, (d61.f.e) bVar);
                    }
                };
                CountDownLatch countDownLatch2 = countDownLatch;
                Ref.LongRef longRef4 = longRef;
                a0Var = this;
                longRef2 = longRef3;
                longRef = longRef4;
                dVarB.d(aVar2, new f0(longRef3, i11, longRef4, a0Var, countDownLatch2, mainActivity), aVar, false);
                countDownLatch = countDownLatch2;
                jElapsedRealtime = jElapsedRealtime;
                i11 = i12;
            }
            return;
        }
        if (!SplashScreen.isAnimationListSplashType(screen2.splashType)) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1529112601")) {
                iSurgeon3.surgeon$dispatch("1529112601", new Object[]{a0Var, mainActivity, screen});
                return;
            }
            com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "loadScreenSingleImage start", new Object[0]);
            final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            final Ref.LongRef longRef5 = new Ref.LongRef();
            longRef5.element = -1L;
            final Ref.LongRef longRef6 = new Ref.LongRef();
            longRef6.element = -1L;
            if (!gg.a.b().h()) {
                aVar = d61.d.a.d;
            }
            d61.e.b().d(new d61.f.a() { // from class: com.alibaba.aliexpresshd.home.splash.s
                public final Object run(d61.f.b bVar) {
                    Ref.LongRef longRef7 = longRef6;
                    return a0.i(longRef5, jElapsedRealtime2, a0Var, mainActivity, screen, longRef7, (d61.f.e) bVar);
                }
            }, new h0(longRef6, longRef5, this, mainActivity, screen), aVar, !gg.a.b().h());
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-867973365")) {
            iSurgeon4.surgeon$dispatch("-867973365", new Object[]{a0Var, mainActivity, screen2});
            return;
        }
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "loadScreenMultipleGifs start", new Object[0]);
        boolean zE = gg.a.b().e();
        int size2 = screen2.animationResources.size();
        CountDownLatch countDownLatch3 = new CountDownLatch(size2);
        if (zE) {
            Bitmap[] bitmapArr2 = new Bitmap[size2];
            for (int i13 = 0; i13 < size2; i13++) {
                bitmapArr2[i13] = null;
            }
            a0Var.C = bitmapArr2;
        } else {
            nf1.c[] cVarArr = new nf1.c[size2];
            for (int i14 = 0; i14 < size2; i14++) {
                cVarArr[i14] = null;
            }
            a0Var.D = cVarArr;
        }
        Bitmap[] bitmapArr3 = new Bitmap[size2];
        for (int i15 = 0; i15 < size2; i15++) {
            bitmapArr3[i15] = null;
        }
        a0Var.E = bitmapArr3;
        List<SplashScreen.AnimationResource> list2 = screen2.animationResources;
        kotlin.jvm.internal.i.e(list2, "task.animationResources");
        int i16 = 0;
        for (Object obj2 : list2) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                kotlin.collections.r.l();
                throw null;
            }
            a0Var = this;
            kotlinx.coroutines.f.a(kotlinx.coroutines.f0.a(q0.b), (kotlinx.coroutines.z) null, (CoroutineStart) null, new SplashUIController$loadScreenMultipleGifs$4$1(zE, this, mainActivity, (SplashScreen.AnimationResource) obj2, i16, screen2, countDownLatch3, null), 3);
            screen2 = screen;
            i16 = i17;
        }
        ax1.b bVar = q0.a;
        kotlinx.coroutines.f.a(kotlinx.coroutines.f0.a(kotlinx.coroutines.internal.u.a), (kotlinx.coroutines.z) null, (CoroutineStart) null, new SplashUIController$loadScreenMultipleGifs$5(a0Var, mainActivity, countDownLatch3, null), 3);
    }

    public final void R() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2052273787")) {
            iSurgeon.surgeon$dispatch("2052273787", new Object[]{this});
            return;
        }
        this.f8328b.removeCallbacks(this.H);
        this.f8328b.removeCallbacks(this.I);
        this.f8328b.removeCallbacks(this.L);
        this.f8348v = null;
        this.B = null;
    }

    public final void S(String str, SplashScreen.Screen screen, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1514755906")) {
            iSurgeon.surgeon$dispatch("-1514755906", new Object[]{this, str, screen, map});
            return;
        }
        try {
            a aVar = O;
            String strB = aVar.b();
            Map<String, String> trackParams = SplashScreen.getTrackParams(screen);
            String strA = aVar.a();
            if (com.aliexpress.service.utils.x.f(strA)) {
                kotlin.jvm.internal.i.e(trackParams, "map");
                trackParams.put("pageId", strA);
            }
            if (map != null && map.size() > 0) {
                trackParams.putAll(map);
            }
            ke.i.E(SplashScreen.track.SPLASH, str, strB, trackParams);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }

    public final void T(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1369408159")) {
            iSurgeon.surgeon$dispatch("-1369408159", new Object[]{this, str, str2});
            return;
        }
        HashMap<String, String> mapL = L("runnableFullScreen", str);
        if (!TextUtils.isEmpty(str2)) {
            kotlin.jvm.internal.i.c(str2);
            mapL.put("errorDetail", str2);
        }
        U(SplashScreen.track.TECH_ANIMATION_NOT_DISPLAY, this.f8348v, mapL);
    }

    public final void U(String str, SplashScreen.Screen screen, HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1756326818")) {
            iSurgeon.surgeon$dispatch("1756326818", new Object[]{this, str, screen, map});
            return;
        }
        if (gg.a.b().h()) {
            try {
                Map<String, String> trackParams = SplashScreen.getTrackParams(screen);
                if (map != null && map.size() > 0) {
                    trackParams.putAll(map);
                }
                ke.i.u(str, trackParams);
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    public final void V(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-108299691")) {
            iSurgeon.surgeon$dispatch("-108299691", new Object[]{this, str});
        } else {
            U(SplashScreen.track.TECH_NOT_DISPLAY, this.f8348v, L("showScreen", str));
        }
    }

    public final void W() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1691625908")) {
            iSurgeon.surgeon$dispatch("1691625908", new Object[]{this});
            return;
        }
        Intent intent = new Intent();
        intent.setAction(xa0.a.e);
        l2.a.b(com.aidc.immortal.a.f6247a).d(intent);
    }

    public final void X(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1152373937")) {
            iSurgeon.surgeon$dispatch("-1152373937", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f8351y = z10;
        }
    }

    public final void Y(final FragmentActivity fragmentActivity, final SplashScreen.Screen screen, Bitmap bitmap) {
        ImageView imageView;
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "883843865")) {
            iSurgeon.surgeon$dispatch("883843865", new Object[]{this, fragmentActivity, screen, bitmap});
            return;
        }
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "showImageHalfScreen start", new Object[0]);
        ImageView imageView2 = this.f8331e;
        if (imageView2 != null) {
            imageView2.setImageBitmap(bitmap);
        }
        int iK = K(screen);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setAnimationListener(new d(iK, screen));
        ImageView imageView3 = this.f8331e;
        if (imageView3 != null) {
            imageView3.startAnimation(alphaAnimation);
        }
        if (bitmap != null) {
            O.d(SplashScreen.track.DISPLAY, screen, null);
        }
        if (TextUtils.isEmpty(screen.destinationUrl) || (imageView = this.f8331e) == null) {
            ImageView imageView4 = this.f8331e;
            if (imageView4 != null) {
                imageView4.setOnClickListener(new m());
            }
        } else {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpresshd.home.splash.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            a0.m((a0) this, (SplashScreen.Screen) screen, (FragmentActivity) fragmentActivity, view);
                            break;
                        default:
                            com.aliexpress.android.aeaicart.ui.dialog.o.a.a.a.T((com.aliexpress.android.aeaicart.ui.dialog.o.a.a) this, (ReachLimitProduct) screen, (com.aliexpress.android.aeaicart.ui.dialog.o.a.a.a) fragmentActivity, view);
                            break;
                    }
                }
            });
        }
        this.f8328b.postDelayed(this.H, bitmap == null ? 0 : iK * 1000);
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "showImageHalfScreen end", new Object[0]);
    }

    public final void Z(final FragmentActivity fragmentActivity, final SplashScreen.Screen screen, Bitmap bitmap) {
        int iIntValue;
        int i10;
        ImageView imageView;
        final int i11 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1193458011")) {
            iSurgeon.surgeon$dispatch("1193458011", new Object[]{this, fragmentActivity, screen, bitmap});
            return;
        }
        this.f8350x = new WeakReference<>(fragmentActivity);
        if (M(screen.splashType)) {
            Y(fragmentActivity, screen, bitmap);
            return;
        }
        String str = screen.splashType;
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zBooleanValue = InstrumentAPI.support(iSurgeon2, "2111494876") ? ((Boolean) iSurgeon2.surgeon$dispatch("2111494876", new Object[]{this, str})).booleanValue() : "fullScreen".equals(str);
        a aVar = O;
        if (zBooleanValue) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1261721539")) {
                iSurgeon3.surgeon$dispatch("-1261721539", new Object[]{this, fragmentActivity, screen, bitmap});
                return;
            }
            com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "showImageFullScreen start", new Object[0]);
            ImageView imageView2 = this.f8335i;
            if (imageView2 != null) {
                imageView2.setImageBitmap(bitmap);
            }
            AppLauncherMonitor.g(4);
            int iK = K(screen);
            CountDownView countDownView = this.f8337k;
            if (countDownView != null) {
                countDownView.startCountDown(iK);
            }
            CountDownView countDownView2 = this.f8337k;
            if (countDownView2 != null) {
                countDownView2.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpresshd.home.splash.u
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i11) {
                            case 0:
                                a0.x((a0) this, (SplashScreen.Screen) screen, view);
                                break;
                            default:
                                ANCHeaderVH.VH.U((ANCHeaderVH) this, (Context) screen, view);
                                break;
                        }
                    }
                });
            }
            aVar.d(SplashScreen.track.DISPLAY, screen, null);
            if (TextUtils.isEmpty(screen.destinationUrl) || (imageView = this.f8335i) == null) {
                ImageView imageView3 = this.f8335i;
                if (imageView3 != null) {
                    imageView3.setOnClickListener(new w());
                }
            } else {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpresshd.home.splash.v
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        a0.r(this.f8445a, screen, fragmentActivity, view);
                    }
                });
            }
            MotionLayout motionLayout = this.f8334h;
            if (motionLayout != null) {
                motionLayout.setBackground(null);
            }
            this.f8328b.postDelayed(this.L, ((long) iK) * 1000);
            com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "showImageFullScreen end", new Object[0]);
            return;
        }
        if (!SplashScreen.isOnBoardingSplashType(screen.splashType)) {
            if (SplashScreen.isAnimationListSplashType(screen.splashType)) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1054803175")) {
                    iSurgeon4.surgeon$dispatch("1054803175", new Object[]{this, screen});
                    return;
                }
                com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "showImageAnimationList start", new Object[0]);
                SplashScreen.Screen screen2 = this.f8348v;
                kotlin.jvm.internal.i.c(screen2);
                int size = screen2.animationResources.size();
                boolean zE = gg.a.b().e();
                aVar.d(SplashScreen.track.DISPLAY, screen, null);
                i0 i0Var = new i0(this, screen);
                if (zE) {
                    AnimationListSplashViewPager animationListSplashViewPager = this.f8342p;
                    if (animationListSplashViewPager != null) {
                        Bitmap[] bitmapArr = this.C;
                        animationListSplashViewPager.setAdapter(new hg.a(animationListSplashViewPager, size, null, bitmapArr != null ? kotlin.collections.l.a(bitmapArr) : null, true, i0Var, screen.animationInterval));
                    }
                } else {
                    AnimationListSplashViewPager animationListSplashViewPager2 = this.f8342p;
                    if (animationListSplashViewPager2 != null) {
                        nf1.c[] cVarArr = this.D;
                        animationListSplashViewPager2.setAdapter(new hg.a(animationListSplashViewPager2, size, cVarArr != null ? kotlin.collections.l.a(cVarArr) : null, null, false, i0Var, screen.animationInterval));
                    }
                }
                com.alibaba.aliexpresshd.home.splash.b.a().l(System.currentTimeMillis());
                return;
            }
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "2069101818")) {
            iSurgeon5.surgeon$dispatch("2069101818", new Object[]{this, screen});
            return;
        }
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "showImageOnBoarding start", new Object[0]);
        SplashScreen.Screen screen3 = this.f8348v;
        kotlin.jvm.internal.i.c(screen3);
        final int size2 = screen3.images.size();
        FrameLayout frameLayout = this.f8338l;
        TextView textView = frameLayout == null ? null : (TextView) frameLayout.findViewById(2131364511);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpresshd.home.splash.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a0.n(this.f8381a, size2, screen, view);
                }
            });
        }
        if (textView != null) {
            textView.setText(com.aidc.immortal.a.f6247a.getString(2131890897));
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        ViewPager viewPager = this.f8339m;
        if (viewPager != null) {
            viewPager.setOffscreenPageLimit(size2 - 1);
        }
        i iVar = new i(this, size2, screen);
        ViewPager viewPager2 = this.f8339m;
        if (viewPager2 != null) {
            Bitmap[] bitmapArr2 = this.C;
            viewPager2.setAdapter(new hg.c(size2, bitmapArr2 != null ? kotlin.collections.l.a(bitmapArr2) : null, iVar));
        }
        j jVar = new j(this, screen);
        ProgressPagerIndicator progressPagerIndicator = this.f8340n;
        if (progressPagerIndicator != null) {
            ViewPager viewPager3 = this.f8339m;
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "1361857206")) {
                iIntValue = ((Integer) iSurgeon6.surgeon$dispatch("1361857206", new Object[]{this, screen})).intValue();
            } else {
                iIntValue = screen.singleImageDuration;
                if (iIntValue <= 0) {
                    i10 = 5;
                }
                progressPagerIndicator.init(screen, viewPager3, size2, i10, jVar);
            }
            i10 = iIntValue;
            progressPagerIndicator.init(screen, viewPager3, size2, i10, jVar);
        }
        com.alibaba.aliexpresshd.home.splash.b.a().k(System.currentTimeMillis());
    }

    /* JADX WARN: Code duplicated, block: B:219:0x0314  */
    /* JADX WARN: Code duplicated, block: B:223:0x031c  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    public final void a0(@NotNull FragmentActivity fragmentActivity) {
        View viewInflate;
        View viewInflate2;
        boolean z10;
        boolean zBooleanValue;
        View viewInflate3;
        boolean z11;
        boolean zBooleanValue2;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        View viewInflate4;
        ViewTreeObserver viewTreeObserver;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        ImageView imageView;
        AppCompatImageView appCompatImageView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1092832148")) {
            iSurgeon.surgeon$dispatch("1092832148", new Object[]{this, fragmentActivity});
            return;
        }
        kotlin.jvm.internal.i.f(fragmentActivity, "activity");
        SplashScreen.Screen screen = this.f8348v;
        if (screen == null) {
            V("screenData_null");
            return;
        }
        if (!SplashScreen.isAnimationListSplashType(screen.splashType)) {
            SplashScreen.Screen screen2 = this.f8348v;
            if (SplashScreen.isOnBoardingSplashType(screen2 == null ? null : screen2.splashType)) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1802882638")) {
                    iSurgeon2.surgeon$dispatch("-1802882638", new Object[]{this, fragmentActivity});
                    return;
                }
                com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "showScreenOnBoardingSplash start", new Object[0]);
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-64381868")) {
                    zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("-64381868", new Object[]{this})).booleanValue();
                } else {
                    if (this.F.get()) {
                        Bitmap[] bitmapArr = this.C;
                        if (bitmapArr == null) {
                            z10 = true;
                        } else {
                            z10 = true;
                            for (Bitmap bitmap : bitmapArr) {
                                if (bitmap == null) {
                                    z10 = false;
                                }
                            }
                        }
                        if (z10) {
                            this.f8352z = true;
                            Bitmap[] bitmapArr2 = this.C;
                            com.aliexpress.service.utils.l.e("AESplash.SplashUIController", kotlin.jvm.internal.i.l(bitmapArr2 == null ? null : Integer.valueOf(bitmapArr2.length), "showScreenOnBoardingSplash, init layout & show, multipleBitmap size: "), new Object[0]);
                            zBooleanValue = true;
                        } else {
                            com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "showScreenOnBoardingSplash multipleBitmap not valid, do nothing", new Object[0]);
                        }
                    } else {
                        com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "showScreenOnBoardingSplash showScreenMultipleImages false, do nothing", new Object[0]);
                        this.f8352z = false;
                    }
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-2087256420")) {
                        iSurgeon4.surgeon$dispatch("-2087256420", new Object[]{this, fragmentActivity});
                    } else {
                        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "initOnBoardingScreenLayout start", new Object[0]);
                        if (this.f8329c == null) {
                            this.f8329c = (FrameLayout) fragmentActivity.findViewById(2131364635);
                        }
                        if (this.f8338l == null) {
                            View viewFindViewById = fragmentActivity.findViewById(2131368512);
                            ViewStub viewStub = viewFindViewById instanceof ViewStub ? (ViewStub) viewFindViewById : null;
                            FrameLayout frameLayout = (viewStub == null || (viewInflate3 = viewStub.inflate()) == null) ? null : (FrameLayout) viewInflate3.findViewById(2131364510);
                            this.f8338l = frameLayout;
                            if (frameLayout != null) {
                                frameLayout.setTag(ViewToken.APM_VIEW_TOKEN, "ignore_view");
                            }
                            FrameLayout frameLayout2 = this.f8338l;
                            this.f8339m = frameLayout2 == null ? null : (ViewPager) frameLayout2.findViewById(2131364512);
                            FrameLayout frameLayout3 = this.f8338l;
                            this.f8340n = frameLayout3 == null ? null : (ProgressPagerIndicator) frameLayout3.findViewById(2131364509);
                        }
                        if (this.f8338l != null && this.f8339m != null && this.f8340n != null) {
                            androidx.fragment.app.p.a(fragmentActivity, GlobalHouyiMainPageViewModel.class).getScreenAnimated().m(Boolean.TRUE);
                            FrameLayout frameLayout4 = this.f8338l;
                            if (frameLayout4 != null) {
                                frameLayout4.setVisibility(0);
                            }
                            FrameLayout frameLayout5 = this.f8338l;
                            if (frameLayout5 != null) {
                                frameLayout5.bringToFront();
                            }
                            com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "initOnBoardingScreenLayout end", new Object[0]);
                        }
                    }
                    SplashScreen.Screen screen3 = this.f8348v;
                    kotlin.jvm.internal.i.c(screen3);
                    Z(fragmentActivity, screen3, null);
                    com.alibaba.aliexpresshd.home.splash.b bVarA = com.alibaba.aliexpresshd.home.splash.b.a();
                    SplashScreen.Screen screen4 = this.f8348v;
                    kotlin.jvm.internal.i.c(screen4);
                    bVarA.h(screen4);
                    return;
                }
                return;
            }
            if (this.B == null) {
                this.f8352z = false;
                V("bitmap_null");
                com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "showScreen bitmap == null, do nothing", new Object[0]);
                return;
            }
            this.f8352z = true;
            SplashScreen.Screen screen5 = this.f8348v;
            if (M(screen5 == null ? null : screen5.splashType)) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "1567776996")) {
                    iSurgeon5.surgeon$dispatch("1567776996", new Object[]{this, fragmentActivity});
                } else {
                    com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "initHalfScreenLayout start", new Object[0]);
                    if (this.f8329c == null) {
                        this.f8329c = (FrameLayout) fragmentActivity.findViewById(2131364635);
                    }
                    if (this.f8330d == null) {
                        View viewFindViewById2 = fragmentActivity.findViewById(2131368510);
                        ViewStub viewStub2 = viewFindViewById2 instanceof ViewStub ? (ViewStub) viewFindViewById2 : null;
                        if (viewStub2 != null) {
                            viewStub2.setLayoutResource(2131559677);
                        }
                        RelativeLayout relativeLayout = (viewStub2 == null || (viewInflate2 = viewStub2.inflate()) == null) ? null : (RelativeLayout) viewInflate2.findViewById(2131364816);
                        this.f8330d = relativeLayout;
                        if (relativeLayout != null) {
                            relativeLayout.setTag(ViewToken.APM_VIEW_TOKEN, "ignore_view");
                        }
                        RelativeLayout relativeLayout2 = this.f8330d;
                        this.f8331e = relativeLayout2 == null ? null : (ImageView) relativeLayout2.findViewById(2131364377);
                        RelativeLayout relativeLayout3 = this.f8330d;
                        this.f8332f = relativeLayout3 == null ? null : (AppCompatImageView) relativeLayout3.findViewById(2131364292);
                        RelativeLayout relativeLayout4 = this.f8330d;
                        this.f8333g = relativeLayout4 == null ? null : (ConstraintLayout) relativeLayout4.findViewById(2131364929);
                    }
                    if (this.f8330d != null && this.f8332f != null && this.f8331e != null) {
                        androidx.fragment.app.p.a(fragmentActivity, GlobalHouyiMainPageViewModel.class).getScreenAnimated().m(Boolean.TRUE);
                        RelativeLayout relativeLayout5 = this.f8330d;
                        if (relativeLayout5 != null) {
                            relativeLayout5.setVisibility(0);
                        }
                        RelativeLayout relativeLayout6 = this.f8330d;
                        if (relativeLayout6 != null) {
                            relativeLayout6.bringToFront();
                        }
                        DisplayMetrics displayMetrics = fragmentActivity.getResources().getDisplayMetrics();
                        ConstraintLayout constraintLayout3 = this.f8333g;
                        ViewGroup.LayoutParams layoutParams = constraintLayout3 != null ? constraintLayout3.getLayoutParams() : null;
                        if (layoutParams != null) {
                            layoutParams.height = (displayMetrics.heightPixels / 4) - com.aliexpress.service.utils.a.a(fragmentActivity, 31.5f);
                        }
                        ImageView imageView2 = this.f8331e;
                        if (imageView2 != null) {
                            imageView2.requestLayout();
                        }
                        AppCompatImageView appCompatImageView2 = this.f8332f;
                        if (appCompatImageView2 != null) {
                            appCompatImageView2.requestLayout();
                        }
                        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "initHalfScreenLayout end", new Object[0]);
                    }
                }
            } else {
                SplashScreen.Screen screen6 = this.f8348v;
                String str = screen6 == null ? null : screen6.splashType;
                ISurgeon iSurgeon6 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon6, "2111494876") ? ((Boolean) iSurgeon6.surgeon$dispatch("2111494876", new Object[]{this, str})).booleanValue() : "fullScreen".equals(str)) {
                    ISurgeon iSurgeon7 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon7, "1171425032")) {
                        iSurgeon7.surgeon$dispatch("1171425032", new Object[]{this, fragmentActivity});
                    } else {
                        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "initFullScreenLayout start", new Object[0]);
                        if (this.f8329c == null) {
                            this.f8329c = (FrameLayout) fragmentActivity.findViewById(2131364635);
                        }
                        if (this.f8334h == null) {
                            View viewFindViewById3 = fragmentActivity.findViewById(2131368513);
                            ViewStub viewStub3 = viewFindViewById3 instanceof ViewStub ? (ViewStub) viewFindViewById3 : null;
                            if (viewStub3 != null) {
                                viewStub3.setLayoutResource(2131559680);
                            }
                            MotionLayout motionLayout = (viewStub3 == null || (viewInflate = viewStub3.inflate()) == null) ? null : (MotionLayout) viewInflate.findViewById(2131366051);
                            this.f8334h = motionLayout;
                            if (motionLayout != null) {
                                motionLayout.setTag(ViewToken.APM_VIEW_TOKEN, "ignore_view");
                            }
                            MotionLayout motionLayout2 = this.f8334h;
                            this.f8335i = motionLayout2 == null ? null : (ImageView) motionLayout2.findViewById(2131364379);
                            MotionLayout motionLayout3 = this.f8334h;
                            this.f8336j = motionLayout3 == null ? null : (ImageView) motionLayout3.findViewById(2131364378);
                            MotionLayout motionLayout4 = this.f8334h;
                            this.f8337k = motionLayout4 != null ? (CountDownView) motionLayout4.findViewById(2131366434) : null;
                        }
                        if (this.f8334h != null && this.f8335i != null && this.f8336j != null) {
                            androidx.fragment.app.p.a(fragmentActivity, GlobalHouyiMainPageViewModel.class).getScreenAnimated().m(Boolean.TRUE);
                            MotionLayout motionLayout5 = this.f8334h;
                            if (motionLayout5 != null) {
                                motionLayout5.setVisibility(0);
                            }
                            MotionLayout motionLayout6 = this.f8334h;
                            if (motionLayout6 != null) {
                                motionLayout6.bringToFront();
                            }
                            ImageView imageView3 = this.f8335i;
                            if (imageView3 != null) {
                                imageView3.requestLayout();
                            }
                            ImageView imageView4 = this.f8336j;
                            if (imageView4 != null) {
                                imageView4.requestLayout();
                            }
                            com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "initFullScreenLayout end", new Object[0]);
                        }
                    }
                }
            }
            SplashScreen.Screen screen7 = this.f8348v;
            kotlin.jvm.internal.i.c(screen7);
            Z(fragmentActivity, screen7, this.B);
            com.alibaba.aliexpresshd.home.splash.b bVarA2 = com.alibaba.aliexpresshd.home.splash.b.a();
            SplashScreen.Screen screen8 = this.f8348v;
            kotlin.jvm.internal.i.c(screen8);
            bVarA2.h(screen8);
            return;
        }
        ISurgeon iSurgeon8 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon8, "-862435937")) {
            iSurgeon8.surgeon$dispatch("-862435937", new Object[]{this, fragmentActivity});
            return;
        }
        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "showScreenAnimationListSplash start", new Object[0]);
        ISurgeon iSurgeon9 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon9, "-1001048364")) {
            zBooleanValue2 = ((Boolean) iSurgeon9.surgeon$dispatch("-1001048364", new Object[]{this})).booleanValue();
        } else {
            if (this.G.get()) {
                if (gg.a.b().e()) {
                    Bitmap[] bitmapArr3 = this.C;
                    if (bitmapArr3 == null) {
                        z11 = true;
                    } else {
                        z11 = true;
                        for (Bitmap bitmap2 : bitmapArr3) {
                            if (bitmap2 == null) {
                                z11 = false;
                            }
                        }
                    }
                } else {
                    nf1.c[] cVarArr = this.D;
                    if (cVarArr == null) {
                        z11 = true;
                    } else {
                        z11 = true;
                        for (nf1.c cVar : cVarArr) {
                            if (cVar == null) {
                                z11 = false;
                            }
                        }
                    }
                }
                Bitmap[] bitmapArr4 = this.E;
                if (bitmapArr4 != null) {
                    for (Bitmap bitmap3 : bitmapArr4) {
                        if (bitmap3 == null) {
                            z11 = false;
                        }
                    }
                }
                if (z11) {
                    this.A = true;
                    nf1.c[] cVarArr2 = this.D;
                    com.aliexpress.service.utils.l.e("AESplash.SplashUIController", kotlin.jvm.internal.i.l(cVarArr2 == null ? null : Integer.valueOf(cVarArr2.length), "showScreenAnimationListSplash, init layout & show, multipleGifDrawables size: "), new Object[0]);
                    zBooleanValue2 = true;
                } else {
                    com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "showScreenAnimationListSplash multipleGifDrawables not valid, do nothing", new Object[0]);
                }
            } else {
                com.aliexpress.service.utils.l.j("AESplash.SplashUIController", "showScreenAnimationListSplash showScreenMultipleGifs false, do nothing", new Object[0]);
                this.A = false;
            }
            zBooleanValue2 = false;
        }
        if (zBooleanValue2) {
            ISurgeon iSurgeon10 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon10, "1023871095")) {
                iSurgeon10.surgeon$dispatch("1023871095", new Object[]{this, fragmentActivity});
            } else {
                com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "initAnimationListScreenLayout start", new Object[0]);
                if (this.f8329c == null) {
                    this.f8329c = (FrameLayout) fragmentActivity.findViewById(2131364635);
                }
                if (this.f8341o == null) {
                    View viewFindViewById4 = fragmentActivity.findViewById(2131368511);
                    ViewStub viewStub4 = viewFindViewById4 instanceof ViewStub ? (ViewStub) viewFindViewById4 : null;
                    if (viewStub4 != null) {
                        viewStub4.setLayoutResource(2131559678);
                    }
                    ConstraintLayout constraintLayout4 = (viewStub4 == null || (viewInflate4 = viewStub4.inflate()) == null) ? null : (ConstraintLayout) viewInflate4.findViewById(2131366050);
                    this.f8341o = constraintLayout4;
                    if (constraintLayout4 != null) {
                        constraintLayout4.setTag(ViewToken.APM_VIEW_TOKEN, "ignore_view");
                    }
                    ConstraintLayout constraintLayout5 = this.f8341o;
                    this.f8342p = constraintLayout5 == null ? null : (AnimationListSplashViewPager) constraintLayout5.findViewById(2131364508);
                    ConstraintLayout constraintLayout6 = this.f8341o;
                    this.f8345s = constraintLayout6 == null ? null : (ConstraintLayout) constraintLayout6.findViewById(2131364092);
                    ConstraintLayout constraintLayout7 = this.f8341o;
                    this.f8347u = constraintLayout7 == null ? null : (ImageView) constraintLayout7.findViewById(2131364091);
                    ConstraintLayout constraintLayout8 = this.f8341o;
                    this.f8333g = constraintLayout8 == null ? null : (ConstraintLayout) constraintLayout8.findViewById(2131364929);
                    ConstraintLayout constraintLayout9 = this.f8341o;
                    this.f8343q = constraintLayout9 == null ? null : (AppCompatTextView) constraintLayout9.findViewById(2131364135);
                    ConstraintLayout constraintLayout10 = this.f8341o;
                    this.f8332f = constraintLayout10 == null ? null : (AppCompatImageView) constraintLayout10.findViewById(2131364292);
                    ConstraintLayout constraintLayout11 = this.f8341o;
                    ConstraintLayout constraintLayout12 = constraintLayout11 == null ? null : (ConstraintLayout) constraintLayout11.findViewById(2131363679);
                    this.f8344r = constraintLayout12;
                    if (this.f8341o != null && this.f8342p != null && this.f8347u != null && this.f8333g != null && this.f8332f != null && this.f8343q != null && constraintLayout12 != null && this.f8345s != null) {
                        try {
                            SplashScreen.Screen screen9 = this.f8348v;
                            kotlin.jvm.internal.i.c(screen9);
                            if (screen9.screenBackgroundColor != null) {
                                ConstraintLayout constraintLayout13 = this.f8344r;
                                kotlin.jvm.internal.i.c(constraintLayout13);
                                SplashScreen.Screen screen10 = this.f8348v;
                                kotlin.jvm.internal.i.c(screen10);
                                constraintLayout13.setBackgroundColor(Color.parseColor(screen10.screenBackgroundColor));
                                ConstraintLayout constraintLayout14 = this.f8341o;
                                kotlin.jvm.internal.i.c(constraintLayout14);
                                SplashScreen.Screen screen11 = this.f8348v;
                                kotlin.jvm.internal.i.c(screen11);
                                constraintLayout14.setBackgroundColor(Color.parseColor(screen11.screenBackgroundColor));
                            }
                            if (this.f8346t != null && (appCompatImageView = this.f8332f) != null) {
                                appCompatImageView.setImageBitmap(this.f8346t);
                            }
                            Bitmap[] bitmapArr5 = this.E;
                            if (bitmapArr5 != null && bitmapArr5.length > 0 && (imageView = this.f8347u) != null) {
                                imageView.setImageBitmap(bitmapArr5[0]);
                            }
                            AppCompatTextView appCompatTextView3 = this.f8343q;
                            if (appCompatTextView3 != null) {
                                appCompatTextView3.setOnClickListener(new x(this, 0));
                            }
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setShape(0);
                            SplashScreen.Screen screen12 = this.f8348v;
                            if ((screen12 == null ? null : screen12.bottomBackgroundColor) != null) {
                                gradientDrawable.setColor(Color.parseColor(screen12 == null ? null : screen12.bottomBackgroundColor));
                            }
                            gradientDrawable.setCornerRadii(new float[]{48.0f, 48.0f, 48.0f, 48.0f, 0.0f, 0.0f, 0.0f, 0.0f});
                            ConstraintLayout constraintLayout15 = this.f8333g;
                            if (constraintLayout15 != null) {
                                constraintLayout15.setBackground(gradientDrawable);
                            }
                            SplashScreen.Screen screen13 = this.f8348v;
                            if ((screen13 == null ? null : screen13.buttonText) != null && (appCompatTextView2 = this.f8343q) != null) {
                                appCompatTextView2.setText(screen13 == null ? null : screen13.buttonText);
                            }
                            GradientDrawable gradientDrawable2 = new GradientDrawable();
                            gradientDrawable2.setShape(0);
                            gradientDrawable2.setCornerRadius(80.0f);
                            SplashScreen.Screen screen14 = this.f8348v;
                            if ((screen14 == null ? null : screen14.buttonBackgroundColor) != null) {
                                gradientDrawable2.setColor(Color.parseColor(screen14 == null ? null : screen14.buttonBackgroundColor));
                            }
                            AppCompatTextView appCompatTextView4 = this.f8343q;
                            if (appCompatTextView4 != null) {
                                appCompatTextView4.setBackground(gradientDrawable2);
                            }
                            SplashScreen.Screen screen15 = this.f8348v;
                            if ((screen15 == null ? null : screen15.buttonTextColor) != null && (appCompatTextView = this.f8343q) != null) {
                                appCompatTextView.setTextColor(Color.parseColor(screen15 == null ? null : screen15.buttonTextColor));
                            }
                            ConstraintLayout constraintLayout16 = this.f8341o;
                            Guideline guideline = constraintLayout16 == null ? null : (Guideline) constraintLayout16.findViewById(2131363730);
                            ConstraintLayout constraintLayout17 = this.f8333g;
                            if (constraintLayout17 != null && (viewTreeObserver = constraintLayout17.getViewTreeObserver()) != null) {
                                viewTreeObserver.addOnGlobalLayoutListener(new d0(this, guideline));
                            }
                        } catch (Exception e10) {
                            com.aliexpress.service.utils.l.d("AESplash.SplashUIController", e10, new Object[0]);
                        }
                        androidx.fragment.app.p.a(fragmentActivity, GlobalHouyiMainPageViewModel.class).getScreenAnimated().m(Boolean.TRUE);
                        constraintLayout = this.f8341o;
                        if (constraintLayout != null) {
                            constraintLayout.setVisibility(0);
                        }
                        constraintLayout2 = this.f8341o;
                        if (constraintLayout2 != null) {
                            constraintLayout2.bringToFront();
                        }
                        com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "initAnimationListScreenLayout end", new Object[0]);
                    }
                } else {
                    androidx.fragment.app.p.a(fragmentActivity, GlobalHouyiMainPageViewModel.class).getScreenAnimated().m(Boolean.TRUE);
                    constraintLayout = this.f8341o;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(0);
                    }
                    constraintLayout2 = this.f8341o;
                    if (constraintLayout2 != null) {
                        constraintLayout2.bringToFront();
                    }
                    com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "initAnimationListScreenLayout end", new Object[0]);
                }
            }
            SplashScreen.Screen screen16 = this.f8348v;
            kotlin.jvm.internal.i.c(screen16);
            Z(fragmentActivity, screen16, null);
            com.alibaba.aliexpresshd.home.splash.b bVarA3 = com.alibaba.aliexpresshd.home.splash.b.a();
            SplashScreen.Screen screen17 = this.f8348v;
            kotlin.jvm.internal.i.c(screen17);
            bVarA3.h(screen17);
            com.alibaba.aliexpresshd.home.splash.b bVarA4 = com.alibaba.aliexpresshd.home.splash.b.a();
            SplashScreen.Screen screen18 = this.f8348v;
            kotlin.jvm.internal.i.c(screen18);
            bVarA4.i(screen18);
        }
    }

    public final void b0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "904686919")) {
            iSurgeon.surgeon$dispatch("904686919", new Object[]{this});
            return;
        }
        if (this.N) {
            return;
        }
        this.N = true;
        Handler handler = this.f8328b;
        androidx.p002lifecycle.e eVar = this.K;
        handler.removeCallbacks(eVar);
        handler.post(eVar);
    }

    public final void c0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1100477298")) {
            iSurgeon.surgeon$dispatch("1100477298", new Object[]{this});
            return;
        }
        if (this.M) {
            return;
        }
        this.M = true;
        Handler handler = this.f8328b;
        androidx.p002lifecycle.d dVar = this.J;
        handler.removeCallbacks(dVar);
        handler.post(dVar);
    }

    public final boolean d0(@NotNull MainActivity mainActivity) {
        boolean z10 = true;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1979158017")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1979158017", new Object[]{this, mainActivity})).booleanValue();
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Pair<SplashScreen.Screen, SplashScreen.GlobalControl> pairJ = com.alibaba.aliexpresshd.home.splash.d.j();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            SplashScreen.Screen screen = pairJ.f1868a;
            com.aliexpress.service.utils.l.a("AESplash.SplashUIController", "tryShowScreen, getNeedToShowScreen cost: " + jElapsedRealtime2 + "ms, task: " + screen, new Object[0]);
            if (screen == null) {
                return false;
            }
            this.f8348v = screen;
            this.f8349w = pairJ.f1869b;
            this.f8328b.post(new y(mainActivity, this, i10));
            U(SplashScreen.track.TECH_SHOULD_DISPLAY, screen, null);
            Q(mainActivity, screen);
            try {
                if (Build.VERSION.SDK_INT < 31) {
                    return true;
                }
                mainActivity.getSplashScreen().setOnExitAnimationListener(new z());
                return true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            z10 = false;
        }
        com.aliexpress.service.utils.l.d(CodeInputView.EMPTY_TEXT, th, new Object[0]);
        return z10;
    }

    public final void e0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-993153005")) {
            iSurgeon.surgeon$dispatch("-993153005", new Object[]{this});
            return;
        }
        try {
            ConstraintLayout constraintLayout = this.f8341o;
            if (constraintLayout != null) {
                constraintLayout.setBackgroundColor(Color.parseColor("#00000000"));
            }
            ConstraintLayout constraintLayout2 = this.f8344r;
            if (constraintLayout2 != null) {
                constraintLayout2.setBackgroundColor(Color.parseColor("#00000000"));
            }
            SplashScreen.Screen screen = this.f8348v;
            kotlin.jvm.internal.i.c(screen);
            if (screen.screenBackgroundColor != null) {
                ConstraintLayout constraintLayout3 = this.f8345s;
                if (constraintLayout3 != null) {
                    constraintLayout3.setVisibility(0);
                }
                ConstraintLayout constraintLayout4 = this.f8345s;
                if (constraintLayout4 != null) {
                    SplashScreen.Screen screen2 = this.f8348v;
                    kotlin.jvm.internal.i.c(screen2);
                    constraintLayout4.setBackgroundColor(Color.parseColor(screen2.screenBackgroundColor));
                }
            }
            ImageView imageView = this.f8347u;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.f8347u;
            if (imageView2 != null) {
                imageView2.setElevation(1.0f);
            }
            ConstraintLayout constraintLayout5 = this.f8345s;
            if (constraintLayout5 != null) {
                constraintLayout5.setElevation(0.0f);
            }
            AnimationListSplashViewPager animationListSplashViewPager = this.f8342p;
            if (animationListSplashViewPager == null) {
                return;
            }
            animationListSplashViewPager.setVisibility(4);
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.b("AESplash.SplashUIController", "updateAnimationListLayout error", e10, new Object[0]);
        }
    }
}
