package com.aliexpress.component.ahe.view.widgets;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import com.airbnb.lottie.s;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.sky.auth.user.pojo.SendEmailVerificationCodeResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.performance.DeviceEvaluateManager;
import com.aliexpress.sky.user.manager.r;
import com.taobao.android.animationkit.GuardedLottieAnimationView;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ,2\u00020\u00012\u00020\u0002:\u0001-B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJu\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001cH\u0014¢\u0006\u0004\b!\u0010 J+\u0010'\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u0013H\u0014¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u001c2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001cH\u0007¢\u0006\u0004\b+\u0010 ¨\u0006."}, d2 = {"Lcom/aliexpress/component/ahe/view/widgets/LottieView;", "Landroid/widget/FrameLayout;", "Landroidx/lifecycle/w;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "width", "height", InitSecurityBridge.BLANK_STRING, "lottieUrl", InitSecurityBridge.BLANK_STRING, "autoPlay", InitSecurityBridge.BLANK_STRING, "initPlayProgress", InitSecurityBridge.BLANK_STRING, "delay", "loop", "speed", "downgradeImageUrl", "Lcom/alibaba/fastjson/JSONObject;", "textDelegateMap", "displayMaxCount", "displayLastFrame", "Lkotlin/l;", "init", "(IILjava/lang/String;ZDJZDLjava/lang/String;Lcom/alibaba/fastjson/JSONObject;IZ)V", "renderLottie", "()V", "onAttachedToWindow", "Landroid/graphics/Canvas;", "canvas", "Landroid/view/View;", "child", "drawingTime", "drawChild", "(Landroid/graphics/Canvas;Landroid/view/View;J)Z", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "onDestroy", "Companion", "a", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LottieView extends FrameLayout implements w {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;
    public int b;

    @Nullable
    public String c;
    public double d;
    public long e;
    public boolean f;
    public boolean g;
    public boolean h;
    public double i;

    @Nullable
    public String j;

    @Nullable
    public JSONObject k;

    @Nullable
    public GuardedLottieAnimationView l;

    @Nullable
    public ImageView m;

    @NotNull
    public final Handler n;

    @NotNull
    public final String o;

    @NotNull
    public final String p;
    public int q;

    /* JADX INFO: renamed from: com.aliexpress.component.ahe.view.widgets.LottieView$renderLottie$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/e0;", "Lkotlin/l;", "<anonymous>", "(Lkotlinx/coroutines/e0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.aliexpress.component.ahe.view.widgets.LottieView$renderLottie$1", f = "LottieView.kt", i = {0}, l = {148}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements p<e0, kotlin.coroutines.e<? super kotlin.l>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-2$lambda-1, reason: not valid java name */
        public static final void m964invokeSuspend$lambda2$lambda1(LottieView lottieView, com.airbnb.lottie.d dVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1088622671")) {
                iSurgeon.surgeon$dispatch("-1088622671", new Object[]{lottieView, dVar});
            } else {
                LottieView.access$playLottie(lottieView, dVar);
            }
        }

        @NotNull
        public final kotlin.coroutines.e<kotlin.l> create(@Nullable Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "942331932")) {
                return (kotlin.coroutines.e) iSurgeon.surgeon$dispatch("942331932", new Object[]{this, obj, eVar});
            }
            AnonymousClass1 anonymousClass1 = LottieView.this.new AnonymousClass1(eVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "168313674")) {
                return iSurgeon.surgeon$dispatch("168313674", new Object[]{this, obj});
            }
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.label;
            kotlin.l lVar = null;
            if (i2 == 0) {
                kotlin.g.b(obj);
                e0 e0Var = (e0) this.L$0;
                if (LottieView.this.l == null) {
                    LottieView.this.l = new GuardedLottieAnimationView(LottieView.this.getContext());
                    GuardedLottieAnimationView guardedLottieAnimationView = LottieView.this.l;
                    kotlin.jvm.internal.i.c(guardedLottieAnimationView);
                    Context context = LottieView.this.getContext();
                    kotlin.jvm.internal.i.e(context, "context");
                    guardedLottieAnimationView.setFontAssetDelegate(new a(context));
                    LottieView.this.removeAllViews();
                    LottieView lottieView = LottieView.this;
                    lottieView.addView(lottieView.l);
                }
                if (LottieView.this.k == null) {
                    GuardedLottieAnimationView guardedLottieAnimationView2 = LottieView.this.l;
                    kotlin.jvm.internal.i.c(guardedLottieAnimationView2);
                    guardedLottieAnimationView2.setImageAssetDelegate((com.airbnb.lottie.b) null);
                } else {
                    s sVar = new s(LottieView.this.l);
                    JSONObject jSONObject = LottieView.this.k;
                    kotlin.jvm.internal.i.c(jSONObject);
                    for (Map.Entry entry : jSONObject.entrySet()) {
                        if (entry.getKey() != null && entry.getValue() != null) {
                            sVar.a.put((String) entry.getKey(), entry.getValue().toString());
                            GuardedLottieAnimationView guardedLottieAnimationView3 = sVar.b;
                            if (guardedLottieAnimationView3 != null) {
                                guardedLottieAnimationView3.invalidate();
                            }
                        }
                    }
                    GuardedLottieAnimationView guardedLottieAnimationView4 = LottieView.this.l;
                    kotlin.jvm.internal.i.c(guardedLottieAnimationView4);
                    guardedLottieAnimationView4.setTextDelegate(sVar);
                }
                LottieView lottieView2 = LottieView.this;
                String str = lottieView2.c;
                this.L$0 = e0Var;
                this.label = 1;
                obj = LottieView.access$fetchLottieComposition(lottieView2, str, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.g.b(obj);
            }
            final com.airbnb.lottie.d dVar = (com.airbnb.lottie.d) obj;
            if (dVar != null) {
                final LottieView lottieView3 = LottieView.this;
                if (lottieView3.f) {
                    lottieView3.n.postDelayed(new Runnable() { // from class: com.aliexpress.component.ahe.view.widgets.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    LottieView.AnonymousClass1.m964invokeSuspend$lambda2$lambda1((LottieView) lottieView3, (com.airbnb.lottie.d) dVar);
                                    break;
                                default:
                                    r.m((m61.i) lottieView3, (SendEmailVerificationCodeResult) dVar);
                                    break;
                            }
                        }
                    }, lottieView3.e);
                }
                lVar = kotlin.l.a;
            }
            if (lVar != null) {
                return kotlin.l.a;
            }
            LottieView.this.b();
            return kotlin.l.a;
        }

        @Nullable
        public final Object invoke(@NotNull e0 e0Var, @Nullable kotlin.coroutines.e<? super kotlin.l> eVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1846606425") ? iSurgeon.surgeon$dispatch("1846606425", new Object[]{this, e0Var, eVar}) : create(e0Var, eVar).invokeSuspend(kotlin.l.a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LottieView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static final Object access$fetchLottieComposition(LottieView lottieView, String str, kotlin.coroutines.e eVar) {
        lottieView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-364890977")) {
            return iSurgeon.surgeon$dispatch("-364890977", new Object[]{lottieView, str, eVar});
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        return kotlinx.coroutines.f.c(q0.b, new LottieView$fetchLottieComposition$2(lottieView, str, null), eVar);
    }

    public static final void access$playLottie(LottieView lottieView, com.airbnb.lottie.d dVar) {
        lottieView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1539384708")) {
            iSurgeon.surgeon$dispatch("-1539384708", new Object[]{lottieView, dVar});
            return;
        }
        try {
            GuardedLottieAnimationView guardedLottieAnimationView = lottieView.l;
            if (guardedLottieAnimationView == null) {
                return;
            }
            boolean zA = lottieView.a(lottieView.c);
            if (dVar != null) {
                if (lottieView.h && !zA) {
                    guardedLottieAnimationView.setFrame((int) dVar.l);
                }
                guardedLottieAnimationView.setComposition(dVar);
            }
            guardedLottieAnimationView.loop(lottieView.g);
            guardedLottieAnimationView.setSpeed((float) lottieView.i);
            guardedLottieAnimationView.setMaxProgress((float) lottieView.d);
            if (zA) {
                guardedLottieAnimationView.removeAllAnimatorListeners();
                guardedLottieAnimationView.addAnimatorListener(new d(lottieView, guardedLottieAnimationView));
                guardedLottieAnimationView.playAnimation();
            }
        } catch (Exception e) {
            com.aliexpress.service.utils.l.a("LottieView", e.toString(), new Object[0]);
        }
    }

    public static final void access$writePlayCount(LottieView lottieView) throws UnsupportedEncodingException {
        lottieView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2098426228")) {
            iSurgeon.surgeon$dispatch("-2098426228", new Object[]{lottieView});
            return;
        }
        String str = lottieView.c;
        if (str == null || str.length() == 0) {
            return;
        }
        String strEncode = URLEncoder.encode(lottieView.c, StandardCharsets.UTF_8.toString());
        AEApp aEApp = com.aidc.immortal.a.a;
        if (aEApp == null) {
            return;
        }
        SharedPreferences sharedPreferences = aEApp.getSharedPreferences(kotlin.jvm.internal.i.l(strEncode, "LottiePlay_"), 0);
        String str2 = lottieView.o;
        long j = sharedPreferences.getLong(str2, 0L);
        String str3 = lottieView.p;
        int i = sharedPreferences.getInt(str3, 0);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        com.aliexpress.service.utils.l.a("LottieView", String.valueOf(System.currentTimeMillis() - j), new Object[0]);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) strEncode);
        sb.append(':');
        sb.append(i);
        com.aliexpress.service.utils.l.a("LottieView", sb.toString(), new Object[0]);
        if (jCurrentTimeMillis < 86400000) {
            editorEdit.putInt(str3, i + 1).apply();
        } else {
            editorEdit.putLong(str2, System.currentTimeMillis()).apply();
            editorEdit.putInt(str3, 1).apply();
        }
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765684221")) {
            iSurgeon.surgeon$dispatch("-1765684221", new Object[]{this});
        }
    }

    public final boolean a(String str) throws UnsupportedEncodingException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "479048843")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("479048843", new Object[]{this, str})).booleanValue();
        }
        if (str != null && str.length() != 0) {
            if (this.q > 0) {
                String strEncode = URLEncoder.encode(str, StandardCharsets.UTF_8.toString());
                AEApp aEApp = com.aidc.immortal.a.a;
                if (aEApp != null) {
                    SharedPreferences sharedPreferences = aEApp.getSharedPreferences(kotlin.jvm.internal.i.l(strEncode, "LottiePlay_"), 0);
                    long j = sharedPreferences.getLong(this.o, 0L);
                    int i = sharedPreferences.getInt(this.p, 0);
                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                    com.aliexpress.service.utils.l.a("LottieView", String.valueOf(System.currentTimeMillis() - j), new Object[0]);
                    StringBuilder sb = new StringBuilder();
                    sb.append((Object) strEncode);
                    sb.append(':');
                    sb.append(i);
                    com.aliexpress.service.utils.l.a("LottieView", sb.toString(), new Object[0]);
                    if (jCurrentTimeMillis < 86400000 && i >= this.q) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-32099555")) {
            iSurgeon.surgeon$dispatch("-32099555", new Object[]{this});
        } else {
            if (TextUtils.isEmpty(this.j)) {
                return;
            }
            this.m = new ImageView(getContext());
            removeAllViews();
            addView(this.m, new FrameLayout.LayoutParams(this.a, this.b));
            te.g.n().q(this.m, RequestParams.p().d0(true).O0(this.j).e(true).h0().S0(this.a).P(this.b).w0(PainterScaleType.CENTER_CROP));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@Nullable Canvas canvas) {
        GuardedLottieAnimationView guardedLottieAnimationView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "195215451")) {
            iSurgeon.surgeon$dispatch("195215451", new Object[]{this, canvas});
            return;
        }
        if ((canvas instanceof z4.b) && (guardedLottieAnimationView = this.l) != null) {
            kotlin.jvm.internal.i.c(guardedLottieAnimationView);
            if (guardedLottieAnimationView.getParent() != null) {
                return;
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(@Nullable Canvas canvas, @Nullable View child, long drawingTime) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1180503887") ? ((Boolean) iSurgeon.surgeon$dispatch("-1180503887", new Object[]{this, canvas, child, Long.valueOf(drawingTime)})).booleanValue() : super.drawChild(canvas, child, drawingTime);
    }

    public final void init(int width, int height, @NotNull String lottieUrl, boolean autoPlay, double initPlayProgress, long delay, boolean loop, double speed, @Nullable String downgradeImageUrl, @Nullable JSONObject textDelegateMap, int displayMaxCount, boolean displayLastFrame) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "650291093")) {
            iSurgeon.surgeon$dispatch("650291093", new Object[]{this, Integer.valueOf(width), Integer.valueOf(height), lottieUrl, Boolean.valueOf(autoPlay), Double.valueOf(initPlayProgress), Long.valueOf(delay), Boolean.valueOf(loop), Double.valueOf(speed), downgradeImageUrl, textDelegateMap, Integer.valueOf(displayMaxCount), Boolean.valueOf(displayLastFrame)});
            return;
        }
        kotlin.jvm.internal.i.f(lottieUrl, "lottieUrl");
        this.a = width;
        this.b = height;
        this.c = lottieUrl;
        this.f = autoPlay;
        this.d = initPlayProgress;
        this.e = delay;
        this.g = loop;
        this.i = speed;
        this.j = downgradeImageUrl;
        this.k = textDelegateMap;
        this.q = displayMaxCount;
        this.h = displayLastFrame;
        DeviceEvaluateManager deviceEvaluateManager = DeviceEvaluateManager.a;
        if (deviceEvaluateManager.d() != 1003 && deviceEvaluateManager.d() != 2) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (!(InstrumentAPI.support(iSurgeon2, "2101296617") ? ((Boolean) iSurgeon2.surgeon$dispatch("2101296617", new Object[]{this, downgradeImageUrl})).booleanValue() : false)) {
                renderLottie();
                return;
            }
        }
        b();
        bc0.d.a.c().add(new WeakReference<>(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1695405862")) {
            iSurgeon.surgeon$dispatch("-1695405862", new Object[]{this});
            return;
        }
        super.onAttachedToWindow();
        i4.e context = getContext();
        i4.e eVar = context instanceof i4.e ? context : null;
        Context contextA = eVar == null ? null : eVar.a();
        AppCompatActivity appCompatActivity = contextA instanceof AppCompatActivity ? (AppCompatActivity) contextA : null;
        if (appCompatActivity == null) {
            return;
        }
        appCompatActivity.getLifecycle().a(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-36807961")) {
            iSurgeon.surgeon$dispatch("-36807961", new Object[]{this});
            return;
        }
        com.aliexpress.service.utils.l.a("LottieView", "onDestroy", new Object[0]);
        GuardedLottieAnimationView guardedLottieAnimationView = this.l;
        if (guardedLottieAnimationView != null) {
            guardedLottieAnimationView.cleanup();
        }
        i4.e context = getContext();
        i4.e eVar = context instanceof i4.e ? context : null;
        Context contextA = eVar == null ? null : eVar.a();
        AppCompatActivity appCompatActivity = contextA instanceof AppCompatActivity ? (AppCompatActivity) contextA : null;
        if (appCompatActivity == null) {
            return;
        }
        appCompatActivity.getLifecycle().c(this);
    }

    public final void renderLottie() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1423527155")) {
            iSurgeon.surgeon$dispatch("1423527155", new Object[]{this});
        } else {
            ax1.b bVar = q0.a;
            kotlinx.coroutines.f.a(f0.a(u.a), (z) null, (CoroutineStart) null, new AnonymousClass1(null), 3);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LottieView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ LottieView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LottieView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.d = 1.0d;
        this.f = true;
        this.i = 1.0d;
        this.n = new Handler(Looper.getMainLooper());
        this.o = "showTime";
        this.p = "showCount";
    }
}
