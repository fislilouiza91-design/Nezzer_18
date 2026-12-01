package com.alibaba.aliexpress.android.search.core.pop.feedback;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.aliexpress.android.search.core.monitor.optimize.HeaderViewPreInflateManager;
import com.alibaba.aliexpress.android.search.core.pop.PopWindowBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.payment.ui.viewmodel.PaymentPaymentResultActionViewModel;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiFacadeService;
import com.aliexpress.android.globalhouyiadapter.service.res.AEPopLayerPureViewCallback;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;
import com.aliexpress.android.order.ui.OrderListFragment;
import com.aliexpress.android.order.ui.OrderSearchActivity;
import com.aliexpress.component.searchframework.rcmd.detail.combine.DetailStoreCombineRcmdActivity;
import com.aliexpress.module.global.payment.result.AEGlobalPaymentResultActivity;
import com.aliexpress.module.widget.widget.AEFarm2x2NormalWidget;
import com.aliexpress.module.widget.widget.AETracking2x2NormalWidget;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.w.library.page.open.fragment.OpenWalletBindPhoneFragment;
import com.aliexpress.w.library.page.open.fragment.OpenWalletCommonPageFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import o61.f0;
import o61.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005BE\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0004\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0012J!\u0010\u001a\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001c\u0010\u0012J\u0015\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0010¢\u0006\u0004\b \u0010\u0012¨\u0006#"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/pop/feedback/FeedbackContainer;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/alibaba/aliexpress/android/search/core/pop/PopWindowBean;", "popBean", "Lcom/alibaba/aliexpress/android/search/core/pop/feedback/FeedbackScene;", "feedbackScene", "popContainer", CodeInputView.EMPTY_TEXT, "searchPopUrl", "Ll8/a;", "searchViewAdapter", "(Landroid/content/Context;Lcom/alibaba/aliexpress/android/search/core/pop/PopWindowBean;Lcom/alibaba/aliexpress/android/search/core/pop/feedback/FeedbackScene;Landroid/widget/FrameLayout;Ljava/lang/String;Ll8/a;)V", "Lkotlin/l;", "hideImageSearch", "()V", CodeInputView.EMPTY_TEXT, "needShowSearchButton", "handleScrollStart", "(Z)V", "handleScrollEnd", "equityText", "equityType", "updateEquityContent", "(Ljava/lang/String;Ljava/lang/String;)V", "setFeedbackButtonVisible", "from", "tryPlayToastAnimation", "(Ljava/lang/String;)Z", "destroy", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeedbackContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeedbackContainer.kt\ncom/alibaba/aliexpress/android/search/core/pop/feedback/FeedbackContainer\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 ViewEx.kt\ncom/alibaba/aliexpress/android/search/util/utils/ViewExKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,858:1\n215#2,2:859\n13#3:861\n13#3:862\n13#3:863\n13#3:864\n13#3:865\n13#3:866\n13#3:867\n13#3:868\n13#3:869\n13#3:870\n13#3:871\n66#4,4:872\n38#4:876\n54#4:877\n72#4,2:878\n1#5:880\n*S KotlinDebug\n*F\n+ 1 FeedbackContainer.kt\ncom/alibaba/aliexpress/android/search/core/pop/feedback/FeedbackContainer\n*L\n165#1:859,2\n206#1:861\n207#1:862\n208#1:863\n209#1:864\n210#1:865\n211#1:866\n212#1:867\n213#1:868\n217#1:869\n218#1:870\n219#1:871\n509#1:872,4\n509#1:876\n509#1:877\n509#1:878,2\n*E\n"})
public final class FeedbackContainer extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int A;
    public ValueAnimator B;
    public ValueAnimator C;

    @Nullable
    public String D;
    public boolean E;
    public boolean F;

    @Nullable
    public Runnable G;
    public boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayout f7087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f7088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinearLayout f7089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f7090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f7091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CardView f7092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f7093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f7094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AnimatorSet f7095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ValueAnimator f7096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ValueAnimator f7097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ValueAnimator f7098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f7099m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final FeedbackScene f7100n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final FrameLayout f7101o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final String f7102p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final Context f7103q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final HashMap<String, String> f7104r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7105s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f7106t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f7107u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public Runnable f7108v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public final l8.a f7109w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final Handler f7110x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f7111y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7112z;

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7113a;

        static {
            int[] iArr = new int[FeedbackScene.values().length];
            try {
                iArr[FeedbackScene.ImageSearch.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FeedbackScene.ImageCardSearch.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FeedbackScene.Activate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FeedbackScene.Search.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FeedbackScene.Category.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f7113a = iArr;
        }
    }

    public static final class c implements AEPopLayerPureViewCallback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onPopLayerPureViewCreateFailed(@NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1245665814")) {
                iSurgeon.surgeon$dispatch("-1245665814", new Object[]{this, str});
                return;
            }
            kotlin.jvm.internal.i.f(str, AHESnapshotModel.KEY_ERROR_MSG);
            FrameLayout frameLayout = FeedbackContainer.this.f7101o;
            if (frameLayout == null) {
                return;
            }
            frameLayout.setVisibility(8);
        }

        public final void onPopLayerPureViewCreated(@NotNull View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "489623753")) {
                iSurgeon.surgeon$dispatch("489623753", new Object[]{this, view});
                return;
            }
            kotlin.jvm.internal.i.f(view, "view");
            FeedbackContainer feedbackContainer = FeedbackContainer.this;
            FrameLayout frameLayout = feedbackContainer.f7101o;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            FrameLayout frameLayout2 = feedbackContainer.f7101o;
            if (frameLayout2 != null) {
                frameLayout2.removeAllViews();
            }
            FrameLayout frameLayout3 = feedbackContainer.f7101o;
            if (frameLayout3 != null) {
                frameLayout3.addView(view);
            }
            if (feedbackContainer.f7100n != FeedbackScene.Search || feedbackContainer.f7111y) {
                return;
            }
            LinearLayout linearLayout = feedbackContainer.f7087a;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            } else {
                kotlin.jvm.internal.i.o("mFeedbackButton");
                throw null;
            }
        }
    }

    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnNextLayout$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 FeedbackContainer.kt\ncom/alibaba/aliexpress/android/search/core/pop/feedback/FeedbackContainer\n*L\n1#1,411:1\n70#2:412\n71#2:417\n510#3,4:413\n*E\n"})
    public static final class d implements View.OnLayoutChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(@NotNull View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1821182121")) {
                iSurgeon.surgeon$dispatch("1821182121", new Object[]{this, view, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17)});
                return;
            }
            kotlin.jvm.internal.i.f(view, "view");
            view.removeOnLayoutChangeListener(this);
            FeedbackContainer feedbackContainer = FeedbackContainer.this;
            if (feedbackContainer.f7105s == 0) {
                feedbackContainer.f7105s = view.getWidth();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackContainer(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        this.f7104r = new HashMap<>();
        this.f7106t = true;
        this.f7110x = new Handler(Looper.getMainLooper());
        this.f7103q = context;
        t();
        if (this.f7087a == null) {
            return;
        }
        x();
        w();
    }

    public static void a(FeedbackContainer feedbackContainer, View view) {
        Intent intent;
        Intent intent2;
        Intent intent3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31234878")) {
            iSurgeon.surgeon$dispatch("-31234878", new Object[]{feedbackContainer, view});
            return;
        }
        kotlin.jvm.internal.i.f(feedbackContainer, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-640739204")) {
            iSurgeon2.surgeon$dispatch("-640739204", new Object[]{feedbackContainer});
            return;
        }
        try {
            Context context = feedbackContainer.getContext();
            String stringExtra = null;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            String stringExtra2 = (activity == null || (intent3 = activity.getIntent()) == null) ? null : intent3.getStringExtra("osf");
            if (stringExtra2 == null) {
                stringExtra2 = "index";
            }
            Context context2 = feedbackContainer.getContext();
            Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
            String stringExtra3 = (activity2 == null || (intent2 = activity2.getIntent()) == null) ? null : intent2.getStringExtra("taskSceneId");
            String str = CodeInputView.EMPTY_TEXT;
            if (stringExtra3 == null) {
                stringExtra3 = CodeInputView.EMPTY_TEXT;
            }
            Context context3 = feedbackContainer.getContext();
            Activity activity3 = context3 instanceof Activity ? (Activity) context3 : null;
            if (activity3 != null && (intent = activity3.getIntent()) != null) {
                stringExtra = intent.getStringExtra("taskInstanceId");
            }
            if (stringExtra != null) {
                str = stringExtra;
            }
            Nav.d(feedbackContainer.getContext()).z("https://m.aliexpress.com/app/search/imageSearch.html?cf=search_keyboard&osf=" + stringExtra2 + "&taskSceneId=" + stringExtra3 + "&taskInstanceId=" + str);
            ke.i.F("Page_Search", "Image_Search_Keyboard_Click", i0.g(new Pair[]{new Pair("query_from", "search_keyboard")}));
        } catch (Exception unused) {
        }
    }

    public static final void access$playTextCollapseAnimation(final FeedbackContainer feedbackContainer) {
        final int i10 = 0;
        feedbackContainer.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-670011227")) {
            iSurgeon.surgeon$dispatch("-670011227", new Object[]{feedbackContainer});
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(feedbackContainer.A, 0);
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.aliexpress.android.search.core.pop.feedback.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i10) {
                    case 0:
                        FeedbackContainer.k((FeedbackContainer) feedbackContainer, valueAnimator);
                        break;
                    default:
                        AISkuPanelFragment.h3((AISkuPanelFragment) feedbackContainer, valueAnimator);
                        break;
                }
            }
        });
        valueAnimatorOfInt.addListener(new p(feedbackContainer));
        feedbackContainer.C = valueAnimatorOfInt;
        valueAnimatorOfInt.start();
    }

    public static void b(FeedbackContainer feedbackContainer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "472842833")) {
            iSurgeon.surgeon$dispatch("472842833", new Object[]{feedbackContainer});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1347152702")) {
            iSurgeon2.surgeon$dispatch("-1347152702", new Object[]{feedbackContainer});
            return;
        }
        if (feedbackContainer.f7106t) {
            return;
        }
        ValueAnimator valueAnimator = feedbackContainer.f7099m;
        if (valueAnimator == null) {
            kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
            throw null;
        }
        LinearLayout linearLayout = feedbackContainer.f7087a;
        if (linearLayout == null) {
            kotlin.jvm.internal.i.o("mFeedbackButton");
            throw null;
        }
        valueAnimator.setFloatValues(linearLayout.getTranslationX(), 0.0f);
        ValueAnimator valueAnimator2 = feedbackContainer.f7099m;
        if (valueAnimator2 == null) {
            kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
            throw null;
        }
        valueAnimator2.start();
        feedbackContainer.f7106t = true;
    }

    public static void c(FeedbackContainer feedbackContainer, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-502275747")) {
            iSurgeon.surgeon$dispatch("-502275747", new Object[]{feedbackContainer, view});
            return;
        }
        kotlin.jvm.internal.i.f(feedbackContainer, "this$0");
        HashMap mapG = i0.g(new Pair[]{new Pair("spm-cnt", "a1z65.productlist.feedback2.newsfirst"), new Pair("spm", "a1z65.productlist.feedback2.newsfirst")});
        mapG.putAll(feedbackContainer.f7104r);
        kotlin.l lVar = kotlin.l.a;
        ke.i.F("ProductList", "Feedback2_newsfirst_Click", mapG);
        feedbackContainer.s();
        feedbackContainer.f7107u = true;
        CardView cardView = feedbackContainer.f7092f;
        if (cardView != null) {
            cardView.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("mFeedbackCoinsButton");
            throw null;
        }
    }

    public static void d(FeedbackContainer feedbackContainer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-855311206")) {
            iSurgeon.surgeon$dispatch("-855311206", new Object[]{feedbackContainer});
        } else {
            feedbackContainer.y();
        }
    }

    public static void e(FeedbackContainer feedbackContainer, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1832061722")) {
            iSurgeon.surgeon$dispatch("1832061722", new Object[]{feedbackContainer, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(feedbackContainer, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LinearLayout linearLayout = feedbackContainer.f7087a;
        if (linearLayout != null) {
            linearLayout.setTranslationX(fFloatValue);
        } else {
            kotlin.jvm.internal.i.o("mFeedbackButton");
            throw null;
        }
    }

    public static void f(FeedbackContainer feedbackContainer, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-781102209")) {
            iSurgeon.surgeon$dispatch("-781102209", new Object[]{feedbackContainer, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(feedbackContainer, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        TextView textView = feedbackContainer.f7088b;
        if (textView == null) {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = iIntValue;
        TextView textView2 = feedbackContainer.f7088b;
        if (textView2 != null) {
            textView2.setLayoutParams(layoutParams);
        } else {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
    }

    public static void g(FeedbackContainer feedbackContainer, float f10, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "617860923")) {
            iSurgeon.surgeon$dispatch("617860923", new Object[]{feedbackContainer, Float.valueOf(f10), valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(feedbackContainer, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        TextView textView = feedbackContainer.f7093g;
        if (textView == null) {
            kotlin.jvm.internal.i.o("mCoinsFirstText");
            throw null;
        }
        textView.setTranslationY((-f10) * fFloatValue);
        TextView textView2 = feedbackContainer.f7094h;
        if (textView2 != null) {
            textView2.setTranslationY((1.0f - fFloatValue) * f10);
        } else {
            kotlin.jvm.internal.i.o("mCoinsSecondText");
            throw null;
        }
    }

    public static void h(FeedbackContainer feedbackContainer, View view) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1404127519")) {
            iSurgeon.surgeon$dispatch("1404127519", new Object[]{feedbackContainer, view});
            return;
        }
        kotlin.jvm.internal.i.f(feedbackContainer, "this$0");
        FeedbackScene feedbackScene = feedbackContainer.f7100n;
        int i10 = feedbackScene == null ? -1 : b.f7113a[feedbackScene.ordinal()];
        if (i10 == 1 || i10 == 2) {
            feedbackContainer.q();
            return;
        }
        if (i10 == 3) {
            feedbackContainer.q();
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                return;
            }
            feedbackContainer.q();
            return;
        }
        boolean z10 = feedbackContainer.f7111y;
        HashMap<String, String> map = feedbackContainer.f7104r;
        if (z10) {
            boolean z11 = feedbackContainer.f7112z;
            String str2 = z11 ? "Feedback3_toast_Click" : "Feedback3_Sticky_Click";
            String str3 = z11 ? "feedback3.toast" : "feedback3.sticky";
            HashMap mapG = i0.g(new Pair[]{new Pair("spm-cnt", "a1z65.productlist.".concat(str3)), new Pair("spm", "a1z65.productlist.".concat(str3))});
            if (feedbackContainer.f7112z && (str = feedbackContainer.D) != null) {
                mapG.put("toastFrom", str);
            }
            mapG.putAll(map);
            kotlin.l lVar = kotlin.l.a;
            ke.i.F("ProductList", str2, mapG);
        } else {
            HashMap mapG2 = i0.g(new Pair[]{new Pair("spm-cnt", "a1z65.productlist.feedback2.sticky"), new Pair("spm", "a1z65.productlist.feedback2.sticky")});
            mapG2.putAll(map);
            kotlin.l lVar2 = kotlin.l.a;
            ke.i.F("ProductList", "Feedback2_Sticky_Click", mapG2);
        }
        feedbackContainer.s();
    }

    public static void i(FeedbackContainer feedbackContainer, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-634148631")) {
            iSurgeon.surgeon$dispatch("-634148631", new Object[]{feedbackContainer, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(feedbackContainer, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        CardView cardView = feedbackContainer.f7092f;
        if (cardView != null) {
            cardView.setTranslationX(fFloatValue);
        } else {
            kotlin.jvm.internal.i.o("mFeedbackCoinsButton");
            throw null;
        }
    }

    public static void j(final FeedbackContainer feedbackContainer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85622286")) {
            iSurgeon.surgeon$dispatch("-85622286", new Object[]{feedbackContainer});
            return;
        }
        kotlin.jvm.internal.i.f(feedbackContainer, "this$0");
        TextView textView = feedbackContainer.f7088b;
        if (textView == null) {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
        textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        TextView textView2 = feedbackContainer.f7088b;
        if (textView2 == null) {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
        feedbackContainer.A = textView2.getMeasuredWidth();
        TextView textView3 = feedbackContainer.f7088b;
        if (textView3 == null) {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
        layoutParams.width = 0;
        TextView textView4 = feedbackContainer.f7088b;
        if (textView4 == null) {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
        textView4.setLayoutParams(layoutParams);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, feedbackContainer.A);
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.aliexpress.android.search.core.pop.feedback.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                FeedbackContainer.l(this.f7130a, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new q(feedbackContainer));
        feedbackContainer.B = valueAnimatorOfInt;
        valueAnimatorOfInt.start();
    }

    public static void k(FeedbackContainer feedbackContainer, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1538781506")) {
            iSurgeon.surgeon$dispatch("-1538781506", new Object[]{feedbackContainer, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        TextView textView = feedbackContainer.f7088b;
        if (textView == null) {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = iIntValue;
        TextView textView2 = feedbackContainer.f7088b;
        if (textView2 != null) {
            textView2.setLayoutParams(layoutParams);
        } else {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
    }

    public static void l(FeedbackContainer feedbackContainer, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "58473699")) {
            iSurgeon.surgeon$dispatch("58473699", new Object[]{feedbackContainer, valueAnimator});
            return;
        }
        kotlin.jvm.internal.i.f(feedbackContainer, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        TextView textView = feedbackContainer.f7088b;
        if (textView == null) {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = iIntValue;
        TextView textView2 = feedbackContainer.f7088b;
        if (textView2 != null) {
            textView2.setLayoutParams(layoutParams);
        } else {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
    }

    public static void m(FeedbackContainer feedbackContainer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "232603087")) {
            iSurgeon.surgeon$dispatch("232603087", new Object[]{feedbackContainer});
        } else {
            feedbackContainer.p();
        }
    }

    public final void destroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "89687425")) {
            iSurgeon.surgeon$dispatch("89687425", new Object[]{this});
            return;
        }
        n();
        ValueAnimator valueAnimator = this.f7098l;
        if (valueAnimator != null) {
            if (valueAnimator == null) {
                kotlin.jvm.internal.i.o("mTextWidthAnimator");
                throw null;
            }
            valueAnimator.cancel();
            ValueAnimator valueAnimator2 = this.f7098l;
            if (valueAnimator2 == null) {
                kotlin.jvm.internal.i.o("mTextWidthAnimator");
                throw null;
            }
            valueAnimator2.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator3 = this.B;
        if (valueAnimator3 != null) {
            if (valueAnimator3 == null) {
                kotlin.jvm.internal.i.o("mTextExpandAnimator");
                throw null;
            }
            valueAnimator3.cancel();
            ValueAnimator valueAnimator4 = this.B;
            if (valueAnimator4 == null) {
                kotlin.jvm.internal.i.o("mTextExpandAnimator");
                throw null;
            }
            valueAnimator4.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator5 = this.C;
        if (valueAnimator5 != null) {
            if (valueAnimator5 == null) {
                kotlin.jvm.internal.i.o("mTextCollapseAnimator");
                throw null;
            }
            valueAnimator5.cancel();
            ValueAnimator valueAnimator6 = this.C;
            if (valueAnimator6 == null) {
                kotlin.jvm.internal.i.o("mTextCollapseAnimator");
                throw null;
            }
            valueAnimator6.removeAllUpdateListeners();
        }
        AnimatorSet animatorSet = this.f7095i;
        if (animatorSet != null) {
            if (animatorSet == null) {
                kotlin.jvm.internal.i.o("mCoinsAnimatorSet");
                throw null;
            }
            animatorSet.cancel();
            AnimatorSet animatorSet2 = this.f7095i;
            if (animatorSet2 == null) {
                kotlin.jvm.internal.i.o("mCoinsAnimatorSet");
                throw null;
            }
            animatorSet2.removeAllListeners();
        }
        ValueAnimator valueAnimator7 = this.f7096j;
        if (valueAnimator7 != null) {
            if (valueAnimator7 == null) {
                kotlin.jvm.internal.i.o("mCoinsTextSlideAnimator");
                throw null;
            }
            valueAnimator7.cancel();
            ValueAnimator valueAnimator8 = this.f7096j;
            if (valueAnimator8 == null) {
                kotlin.jvm.internal.i.o("mCoinsTextSlideAnimator");
                throw null;
            }
            valueAnimator8.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator9 = this.f7097k;
        if (valueAnimator9 != null) {
            if (valueAnimator9 == null) {
                kotlin.jvm.internal.i.o("mCoinsButtonMoveAnimator");
                throw null;
            }
            valueAnimator9.cancel();
            ValueAnimator valueAnimator10 = this.f7097k;
            if (valueAnimator10 == null) {
                kotlin.jvm.internal.i.o("mCoinsButtonMoveAnimator");
                throw null;
            }
            valueAnimator10.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator11 = this.f7099m;
        if (valueAnimator11 != null) {
            if (valueAnimator11 == null) {
                kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
                throw null;
            }
            valueAnimator11.cancel();
            ValueAnimator valueAnimator12 = this.f7099m;
            if (valueAnimator12 == null) {
                kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
                throw null;
            }
            valueAnimator12.removeAllUpdateListeners();
        }
        LinearLayout linearLayout = this.f7087a;
        if (linearLayout != null) {
            if (linearLayout == null) {
                kotlin.jvm.internal.i.o("mFeedbackButton");
                throw null;
            }
            linearLayout.setOnClickListener(null);
        }
        LinearLayout linearLayout2 = this.f7089c;
        if (linearLayout2 != null) {
            if (linearLayout2 == null) {
                kotlin.jvm.internal.i.o("mImageSearchButton");
                throw null;
            }
            linearLayout2.setOnClickListener(null);
        }
        CardView cardView = this.f7092f;
        if (cardView != null) {
            if (cardView != null) {
                cardView.setOnClickListener(null);
            } else {
                kotlin.jvm.internal.i.o("mFeedbackCoinsButton");
                throw null;
            }
        }
    }

    public final void handleScrollEnd() {
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1890596235")) {
            iSurgeon.surgeon$dispatch("-1890596235", new Object[]{this});
            return;
        }
        if (this.f7087a == null) {
            return;
        }
        FeedbackScene feedbackScene = this.f7100n;
        int i11 = feedbackScene == null ? -1 : b.f7113a[feedbackScene.ordinal()];
        Handler handler = this.f7110x;
        if (i11 == 1 || i11 == 2) {
            g gVar = new g(this, 0);
            this.f7108v = gVar;
            handler.postDelayed(gVar, 150L);
            return;
        }
        if (i11 == 3) {
            LinearLayout linearLayout = this.f7089c;
            if (linearLayout == null) {
                kotlin.jvm.internal.i.o("mImageSearchButton");
                throw null;
            }
            linearLayout.setVisibility(8);
            p();
            return;
        }
        if (i11 != 4) {
            return;
        }
        this.E = false;
        if (this.F) {
            return;
        }
        h hVar = new h(this, i10);
        this.f7108v = hVar;
        handler.postDelayed(hVar, 150L);
    }

    public final void handleScrollStart(boolean needShowSearchButton) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-989888058")) {
            iSurgeon.surgeon$dispatch("-989888058", new Object[]{this, Boolean.valueOf(needShowSearchButton)});
            return;
        }
        if (this.f7087a == null) {
            return;
        }
        FeedbackScene feedbackScene = this.f7100n;
        int i10 = feedbackScene == null ? -1 : b.f7113a[feedbackScene.ordinal()];
        if (i10 == 1 || i10 == 2) {
            n();
            o();
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return;
            }
            this.E = true;
            n();
            if (this.F) {
                return;
            }
            u();
            return;
        }
        if (this.H) {
            LinearLayout linearLayout = this.f7089c;
            if (linearLayout == null) {
                kotlin.jvm.internal.i.o("mImageSearchButton");
                throw null;
            }
            linearLayout.setVisibility(8);
        } else {
            LinearLayout linearLayout2 = this.f7089c;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.i.o("mImageSearchButton");
                throw null;
            }
            linearLayout2.setVisibility(needShowSearchButton ? 0 : 8);
        }
        o();
    }

    public final void hideImageSearch() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2134626854")) {
            iSurgeon.surgeon$dispatch("-2134626854", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.f7089c;
        if (linearLayout == null) {
            return;
        }
        this.H = true;
        if (linearLayout == null) {
            kotlin.jvm.internal.i.o("mImageSearchButton");
            throw null;
        }
        linearLayout.setVisibility(8);
        View view = this.f7090d;
        if (view != null) {
            view.setVisibility(8);
        } else {
            kotlin.jvm.internal.i.o("mImageSearchDivider");
            throw null;
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-698792564")) {
            iSurgeon.surgeon$dispatch("-698792564", new Object[]{this});
            return;
        }
        Runnable runnable = this.f7108v;
        if (runnable != null) {
            this.f7110x.removeCallbacks(runnable);
            this.f7108v = null;
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1933281845")) {
            iSurgeon.surgeon$dispatch("1933281845", new Object[]{this});
            return;
        }
        if (this.f7106t) {
            ValueAnimator valueAnimator = this.f7098l;
            if (valueAnimator == null) {
                kotlin.jvm.internal.i.o("mTextWidthAnimator");
                throw null;
            }
            valueAnimator.setIntValues(this.f7105s, 0);
            ValueAnimator valueAnimator2 = this.f7098l;
            if (valueAnimator2 == null) {
                kotlin.jvm.internal.i.o("mTextWidthAnimator");
                throw null;
            }
            valueAnimator2.start();
            this.f7106t = false;
        }
    }

    public final void p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201491672")) {
            iSurgeon.surgeon$dispatch("-1201491672", new Object[]{this});
            return;
        }
        if (this.f7106t) {
            return;
        }
        ValueAnimator valueAnimator = this.f7098l;
        if (valueAnimator == null) {
            kotlin.jvm.internal.i.o("mTextWidthAnimator");
            throw null;
        }
        valueAnimator.setIntValues(0, this.f7105s);
        ValueAnimator valueAnimator2 = this.f7098l;
        if (valueAnimator2 == null) {
            kotlin.jvm.internal.i.o("mTextWidthAnimator");
            throw null;
        }
        valueAnimator2.start();
        this.f7106t = true;
    }

    public final void q() {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-776286700")) {
            iSurgeon.surgeon$dispatch("-776286700", new Object[]{this});
            return;
        }
        FeedbackScene feedbackScene = this.f7100n;
        int i10 = feedbackScene == null ? -1 : b.f7113a[feedbackScene.ordinal()];
        if (i10 == 1) {
            str = "https://survey.aliexpress.com/uone/sg/survey/cNUDDVJv4?langkey=" + sc.c.a();
        } else if (i10 == 2) {
            str = "https://survey.aliexpress.com/uone/sg/survey/VfK8t2Y_4?langkey=" + sc.c.a();
        } else if (i10 == 3) {
            LinearLayout linearLayout = this.f7089c;
            if (linearLayout == null) {
                kotlin.jvm.internal.i.o("mImageSearchButton");
                throw null;
            }
            if (linearLayout.getVisibility() == 0) {
                str = "https://survey.aliexpress.com/uone/sg/survey/6h3VHBTL8?langkey=" + sc.c.a();
            } else {
                str = "https://survey.aliexpress.com/uone/sg/survey/CVz_ALv9G?langkey=" + sc.c.a();
            }
        } else if (i10 != 5) {
            str = CodeInputView.EMPTY_TEXT;
        } else {
            str = "https://survey.aliexpress.com/uone/sg/survey/eff08muFd?langkey=" + sc.c.a();
        }
        if (str.length() > 0) {
            Nav.d(getContext()).z(str);
        }
    }

    public final String r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "291256375")) {
            return (String) iSurgeon.surgeon$dispatch("291256375", new Object[]{this});
        }
        Context context = this.f7103q;
        String str = this.f7102p;
        if (str == null || !kotlin.text.w.u(str, WVUtils.URL_DATA_CHAR, false)) {
            StringBuilder sbB = android.taobao.windvane.extra.uc.v.b(str, "?lang=");
            sbB.append(sc.c.a());
            sbB.append("&feedback");
            sbB.append(this.f7111y ? "V3" : "V2");
            sbB.append("=true&contextId=");
            sbB.append(context != null ? context.hashCode() : 0);
            sbB.append("&dark_mode=");
            sbB.append(dh0.f.d());
            return sbB.toString();
        }
        StringBuilder sbB2 = android.taobao.windvane.extra.uc.v.b(str, "&lang=");
        sbB2.append(sc.c.a());
        sbB2.append("&feedback");
        sbB2.append(this.f7111y ? "V3" : "V2");
        sbB2.append("=true&contextId=");
        sbB2.append(context != null ? context.hashCode() : 0);
        sbB2.append("&dark_mode=");
        sbB2.append(dh0.f.d());
        return sbB2.toString();
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515470550")) {
            iSurgeon.surgeon$dispatch("-515470550", new Object[]{this});
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("url", r());
            IGlobalHouyiFacadeService serviceInstance = com.alibaba.droid.ripper.c.getServiceInstance(IGlobalHouyiFacadeService.class);
            if (this.f7101o != null) {
                serviceInstance.getPopPureView((Activity) getContext(), "webview", 0.8d, map, new c());
                return;
            }
            if (this.f7100n == FeedbackScene.Search) {
                Context context = getContext();
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity == null) {
                    return;
                }
                serviceInstance.showWebPop(activity, map);
            }
        } catch (Exception unused) {
        }
    }

    public final void setFeedbackButtonVisible() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1055483082")) {
            iSurgeon.surgeon$dispatch("-1055483082", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.f7087a;
        if (linearLayout == null) {
            return;
        }
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        } else {
            kotlin.jvm.internal.i.o("mFeedbackButton");
            throw null;
        }
    }

    public final void t() {
        HeaderViewPreInflateManager headerViewPreInflateManagerB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2051618822")) {
            iSurgeon.surgeon$dispatch("-2051618822", new Object[]{this});
            return;
        }
        int i10 = this.f7111y ? 2131558568 : 2131558567;
        try {
            l8.a aVar = this.f7109w;
            ViewGroup viewGroupA = (aVar == null || (headerViewPreInflateManagerB = aVar.b()) == null) ? null : headerViewPreInflateManagerB.a(i10, getContext());
            if (viewGroupA == null) {
                LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this, true);
            } else {
                addView(viewGroupA, new FrameLayout.LayoutParams(-1, -1));
            }
            View viewFindViewById = findViewById(2131363369);
            if (viewFindViewById == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout");
            }
            this.f7087a = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = findViewById(2131363376);
            if (viewFindViewById2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.aliexpress.aeui.iconfont.AEIconFontView");
            }
            View viewFindViewById3 = findViewById(2131363380);
            if (viewFindViewById3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.f7088b = (TextView) viewFindViewById3;
            View viewFindViewById4 = findViewById(2131363909);
            if (viewFindViewById4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout");
            }
            this.f7089c = (LinearLayout) viewFindViewById4;
            View viewFindViewById5 = findViewById(2131363914);
            if (viewFindViewById5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
            }
            View viewFindViewById6 = findViewById(2131363915);
            if (viewFindViewById6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            View viewFindViewById7 = findViewById(2131363911);
            if (viewFindViewById7 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            this.f7090d = viewFindViewById7;
            View viewFindViewById8 = findViewById(2131363912);
            if (viewFindViewById8 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.f7091e = (TextView) viewFindViewById8;
            if (this.f7111y) {
                return;
            }
            View viewFindViewById9 = findViewById(2131363370);
            if (viewFindViewById9 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.cardview.widget.CardView");
            }
            this.f7092f = (CardView) viewFindViewById9;
            View viewFindViewById10 = findViewById(2131362827);
            if (viewFindViewById10 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.f7093g = (TextView) viewFindViewById10;
            View viewFindViewById11 = findViewById(2131362828);
            if (viewFindViewById11 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
            }
            this.f7094h = (TextView) viewFindViewById11;
        } catch (Exception e10) {
            com.aliexpress.service.utils.l.b("FeedbackContainer-Logger::", "initView inflate failed", e10, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.alibaba.aliexpress.android.search.core.pop.feedback.FeedbackContainer$tryPlayToastAnimation$3, kv1.a] */
    public final boolean tryPlayToastAnimation(@NotNull String from) {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1343667005")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1343667005", new Object[]{this, from})).booleanValue();
        }
        kotlin.jvm.internal.i.f(from, "from");
        if (this.f7087a == null || this.f7112z || this.f7100n != FeedbackScene.Search || !this.f7111y) {
            return false;
        }
        u uVar = u.f7153a;
        if (!uVar.a()) {
            LinearLayout linearLayout = this.f7087a;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                return false;
            }
            kotlin.jvm.internal.i.o("mFeedbackButton");
            throw null;
        }
        this.f7112z = true;
        this.D = from;
        uVar.d();
        if (this.f7106t) {
            y();
        } else {
            this.G = new Runnable() { // from class: com.alibaba.aliexpress.android.search.core.pop.feedback.k
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            FeedbackContainer.d((FeedbackContainer) this);
                            return;
                        case 1:
                            com.aliexpress.module.global.payment.result.e.G1((PaymentPaymentResultActionViewModel) this);
                            return;
                        case 2:
                            OpenWalletBindPhoneFragment.initData.2.a((OpenWalletBindPhoneFragment) this);
                            return;
                        case 3:
                            AETracking2x2NormalWidget.b((AETracking2x2NormalWidget) this);
                            return;
                        case 4:
                            String str = (String) this;
                            if (dh1.a.b(ng1.t.class)) {
                                return;
                            }
                            try {
                                if (!ng1.t.c.get()) {
                                    ng1.t.a.b();
                                }
                                SharedPreferences sharedPreferences = ng1.t.b;
                                if (sharedPreferences != null) {
                                    sharedPreferences.edit().putString("com.facebook.appevents.UserDataStore.internalUserData", str).apply();
                                    return;
                                } else {
                                    kotlin.jvm.internal.i.o("sharedPreferences");
                                    throw null;
                                }
                            } catch (Throwable th2) {
                                dh1.a.a(ng1.t.class, th2);
                                return;
                            }
                        case 5:
                            g0.G((f0) this);
                            return;
                        default:
                            pp.d.b((ArrayList) this);
                            return;
                    }
                }
            };
            ?? r6 = new kv1.a<kotlin.l>() { // from class: com.alibaba.aliexpress.android.search.core.pop.feedback.FeedbackContainer.tryPlayToastAnimation.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m129invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m129invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-552357344")) {
                        iSurgeon2.surgeon$dispatch("-552357344", new Object[]{this});
                        return;
                    }
                    Runnable runnable = FeedbackContainer.this.G;
                    if (runnable != null) {
                        runnable.run();
                    }
                    FeedbackContainer.this.G = null;
                }
            };
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1015716734")) {
                iSurgeon2.surgeon$dispatch("1015716734", new Object[]{this, r6});
            } else if (this.f7106t) {
                r6.invoke();
            } else {
                ValueAnimator valueAnimator = this.f7099m;
                if (valueAnimator == null) {
                    kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
                    throw null;
                }
                LinearLayout linearLayout2 = this.f7087a;
                if (linearLayout2 == null) {
                    kotlin.jvm.internal.i.o("mFeedbackButton");
                    throw null;
                }
                valueAnimator.setFloatValues(linearLayout2.getTranslationX(), 0.0f);
                ValueAnimator valueAnimator2 = this.f7099m;
                if (valueAnimator2 == null) {
                    kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
                    throw null;
                }
                valueAnimator2.removeAllListeners();
                ValueAnimator valueAnimator3 = this.f7099m;
                if (valueAnimator3 == null) {
                    kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
                    throw null;
                }
                valueAnimator3.addListener(new r(this, r6));
                ValueAnimator valueAnimator4 = this.f7099m;
                if (valueAnimator4 == null) {
                    kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
                    throw null;
                }
                valueAnimator4.start();
            }
        }
        HashMap mapG = i0.g(new Pair[]{new Pair("spm-cnt", "a1z65.productlist.feedback3.toast"), new Pair("spm", "a1z65.productlist.feedback3.toast"), new Pair("toastFrom", from)});
        mapG.putAll(this.f7104r);
        kotlin.l lVar = kotlin.l.a;
        ke.i.f("ProductList", "Page_ProductList_Feedback3_toast_Exposure", mapG);
        return true;
    }

    public final void u() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "53511476")) {
            iSurgeon.surgeon$dispatch("53511476", new Object[]{this});
            return;
        }
        if (this.f7106t) {
            if (com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f6247a)) {
                ValueAnimator valueAnimator = this.f7099m;
                if (valueAnimator == null) {
                    kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
                    throw null;
                }
                valueAnimator.setFloatValues(0.0f, -50.0f);
            } else {
                ValueAnimator valueAnimator2 = this.f7099m;
                if (valueAnimator2 == null) {
                    kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
                    throw null;
                }
                valueAnimator2.setFloatValues(0.0f, 50.0f);
            }
            ValueAnimator valueAnimator3 = this.f7099m;
            if (valueAnimator3 == null) {
                kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
                throw null;
            }
            valueAnimator3.start();
            this.f7106t = false;
        }
    }

    public final void updateEquityContent(@Nullable String equityText, @Nullable String equityType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "247833668")) {
            iSurgeon.surgeon$dispatch("247833668", new Object[]{this, equityText, equityType});
            return;
        }
        if (this.f7090d == null || equityText == null || equityText.length() == 0 || equityType == null || equityType.length() == 0) {
            return;
        }
        View view = this.f7090d;
        if (view == null) {
            kotlin.jvm.internal.i.o("mImageSearchDivider");
            throw null;
        }
        view.setVisibility(0);
        TextView textView = this.f7091e;
        if (textView == null) {
            kotlin.jvm.internal.i.o("mImageSearchEquityText");
            throw null;
        }
        textView.setVisibility(0);
        TextView textView2 = this.f7091e;
        if (textView2 == null) {
            kotlin.jvm.internal.i.o("mImageSearchEquityText");
            throw null;
        }
        textView2.setText(equityText);
        TextView textView3 = this.f7091e;
        if (textView3 != null) {
            textView3.setTextColor(Color.parseColor(kotlin.jvm.internal.i.a(equityType, "true") ? "#F00633" : "#FF9E2A"));
        } else {
            kotlin.jvm.internal.i.o("mImageSearchEquityText");
            throw null;
        }
    }

    public final void v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422148362")) {
            iSurgeon.surgeon$dispatch("-1422148362", new Object[]{this});
            return;
        }
        TextView textView = this.f7088b;
        if (textView == null) {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        if (!ViewCompat.g.c(textView) || textView.isLayoutRequested()) {
            textView.addOnLayoutChangeListener(new d());
        } else if (this.f7105s == 0) {
            this.f7105s = textView.getWidth();
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(100L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.aliexpress.android.search.core.pop.feedback.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                FeedbackContainer.f(this.f7127a, valueAnimator2);
            }
        });
        this.f7098l = valueAnimator;
    }

    public final void w() {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "544134036")) {
            iSurgeon.surgeon$dispatch("544134036", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.f7089c;
        if (linearLayout == null) {
            kotlin.jvm.internal.i.o("mImageSearchButton");
            throw null;
        }
        linearLayout.setOnClickListener(new m(this, 0));
        LinearLayout linearLayout2 = this.f7087a;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.i.o("mFeedbackButton");
            throw null;
        }
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.core.pop.feedback.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object obj = this;
                switch (i10) {
                    case 0:
                        FeedbackContainer.h((FeedbackContainer) obj, view);
                        break;
                    case 1:
                        OrderSearchActivity.q((OrderSearchActivity) obj, view);
                        break;
                    case 2:
                        AEGlobalPaymentResultActivity.o((AEGlobalPaymentResultActivity) obj, view);
                        break;
                    case 3:
                        com.aliexpress.module.home.kr.anc.tab.p.a(view, (FragmentActivity) obj);
                        break;
                    case 4:
                        OpenWalletCommonPageFragment.U2((OpenWalletCommonPageFragment) obj, view);
                        break;
                    case 5:
                        String str = DetailStoreCombineRcmdActivity.KEY_TPP_PARAMS;
                        ((DetailStoreCombineRcmdActivity) obj).n();
                        break;
                    default:
                        ft0.a.S((ft0.a) obj, view);
                        break;
                }
            }
        });
        CardView cardView = this.f7092f;
        if (cardView != null) {
            cardView.setOnClickListener(new o(this, i10));
        }
    }

    public final void x() {
        String title;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1198465788")) {
            iSurgeon.surgeon$dispatch("-1198465788", new Object[]{this});
            return;
        }
        FeedbackScene feedbackScene = this.f7100n;
        int i10 = feedbackScene == null ? -1 : b.f7113a[feedbackScene.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            LinearLayout linearLayout = this.f7087a;
            if (linearLayout == null) {
                kotlin.jvm.internal.i.o("mFeedbackButton");
                throw null;
            }
            linearLayout.setVisibility(8);
            v();
            if (feedbackScene != FeedbackScene.Activate || this.H) {
                return;
            }
            LinearLayout linearLayout2 = this.f7089c;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.i.o("mImageSearchButton");
                throw null;
            }
        }
        if (i10 != 4) {
            if (i10 != 5) {
                return;
            }
            v();
            return;
        }
        TextView textView = this.f7088b;
        if (textView == null) {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
        textView.setVisibility(8);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-84929270")) {
            iSurgeon2.surgeon$dispatch("-84929270", new Object[]{this});
        } else {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(100L);
            valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.aliexpress.android.search.core.pop.feedback.j
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    FeedbackContainer.e(this.f7137a, valueAnimator2);
                }
            });
            this.f7099m = valueAnimator;
        }
        u uVar = u.f7153a;
        boolean zC = uVar.c();
        HashMap<String, String> map = this.f7104r;
        if (zC) {
            UserFeedBackBean userFeedBackBeanB = uVar.b();
            if (userFeedBackBeanB != null && (title = userFeedBackBeanB.getTitle()) != null && title.length() > 0) {
                TextView textView2 = this.f7088b;
                if (textView2 == null) {
                    kotlin.jvm.internal.i.o("mFeedbackText");
                    throw null;
                }
                textView2.setText(title);
            }
            HashMap mapG = i0.g(new Pair[]{new Pair("spm-cnt", "a1z65.productlist.feedback3.sticky"), new Pair("spm", "a1z65.productlist.feedback3.sticky")});
            mapG.putAll(map);
            kotlin.l lVar = kotlin.l.a;
            ke.i.f("ProductList", "Page_ProductList_Feedback3_Sticky_Exposure", mapG);
            this.f7111y = true;
            return;
        }
        LinearLayout linearLayout3 = this.f7087a;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.i.o("mFeedbackButton");
            throw null;
        }
        linearLayout3.setVisibility(4);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-81994866")) {
            iSurgeon3.surgeon$dispatch("-81994866", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1606014018")) {
            zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("1606014018", new Object[]{this})).booleanValue();
        } else {
            SharedPreferences sharedPreferences = getContext().getSharedPreferences("FeedbackCoinsPlay", 0);
            long j10 = sharedPreferences.getLong("showTime", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis() - j10;
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            com.aliexpress.service.utils.l.a("FeedbackContainer-Logger::", String.valueOf(System.currentTimeMillis() - j10), new Object[0]);
            if (jCurrentTimeMillis >= 86400000) {
                editorEdit.putLong("showTime", System.currentTimeMillis()).apply();
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
        }
        if (!zBooleanValue) {
            HashMap mapG2 = i0.g(new Pair[]{new Pair("spm-cnt", "a1z65.productlist.feedback2.sticky"), new Pair("spm", "a1z65.productlist.feedback2.sticky")});
            mapG2.putAll(map);
            kotlin.l lVar2 = kotlin.l.a;
            ke.i.f("ProductList", "Page_ProductList_Feedback2_Sticky_Exposure", mapG2);
            LinearLayout linearLayout4 = this.f7087a;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.i.o("mFeedbackButton");
                throw null;
            }
        }
        HashMap mapG3 = i0.g(new Pair[]{new Pair("spm-cnt", "a1z65.productlist.feedback2.newsfirst"), new Pair("spm", "a1z65.productlist.feedback2.newsfirst")});
        mapG3.putAll(map);
        kotlin.l lVar3 = kotlin.l.a;
        ke.i.f("ProductList", "Page_ProductList_Feedback2_newsfirst_Exposure", mapG3);
        CardView cardView = this.f7092f;
        if (cardView == null) {
            kotlin.jvm.internal.i.o("mFeedbackCoinsButton");
            throw null;
        }
        cardView.setVisibility(0);
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "368313343")) {
            iSurgeon5.surgeon$dispatch("368313343", new Object[]{this});
            return;
        }
        AnimatorSet animatorSet = this.f7095i;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.f7095i;
            if (animatorSet2 == null) {
                kotlin.jvm.internal.i.o("mCoinsAnimatorSet");
                throw null;
            }
            animatorSet2.cancel();
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "648925946")) {
            iSurgeon6.surgeon$dispatch("648925946", new Object[]{this});
        } else {
            final float dimension = getResources().getDimension(2131166576);
            TextView textView3 = this.f7094h;
            if (textView3 == null) {
                kotlin.jvm.internal.i.o("mCoinsSecondText");
                throw null;
            }
            textView3.setVisibility(0);
            ValueAnimator valueAnimator2 = new ValueAnimator();
            valueAnimator2.setFloatValues(0.0f, 1.0f);
            valueAnimator2.setDuration(1000L);
            valueAnimator2.setStartDelay(2000L);
            valueAnimator2.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.alibaba.aliexpress.android.search.core.pop.feedback.l
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    FeedbackContainer.g(this.f7140a, dimension, valueAnimator3);
                }
            });
            this.f7096j = valueAnimator2;
        }
        ISurgeon iSurgeon7 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon7, "-1891979942")) {
            iSurgeon7.surgeon$dispatch("-1891979942", new Object[]{this});
        } else {
            float f10 = getResources().getDisplayMetrics().widthPixels;
            ValueAnimator valueAnimator3 = new ValueAnimator();
            valueAnimator3.setFloatValues(0.0f, f10);
            valueAnimator3.setDuration(200L);
            valueAnimator3.setStartDelay(2000L);
            valueAnimator3.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimator3.addUpdateListener(new com.alibaba.aliexpress.android.search.core.pop.feedback.c(this, 0));
            this.f7097k = valueAnimator3;
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator valueAnimator4 = this.f7096j;
        if (valueAnimator4 == null) {
            kotlin.jvm.internal.i.o("mCoinsTextSlideAnimator");
            throw null;
        }
        ValueAnimator valueAnimator5 = this.f7097k;
        if (valueAnimator5 == null) {
            kotlin.jvm.internal.i.o("mCoinsButtonMoveAnimator");
            throw null;
        }
        animatorSet3.playSequentially(valueAnimator4, valueAnimator5);
        animatorSet3.addListener(new s(this));
        this.f7095i = animatorSet3;
        animatorSet3.start();
    }

    public final void y() {
        final int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1331547961")) {
            iSurgeon.surgeon$dispatch("1331547961", new Object[]{this});
            return;
        }
        this.F = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2093840592")) {
            iSurgeon2.surgeon$dispatch("2093840592", new Object[]{this});
            return;
        }
        LinearLayout linearLayout = this.f7087a;
        if (linearLayout == null) {
            kotlin.jvm.internal.i.o("mFeedbackButton");
            throw null;
        }
        linearLayout.setVisibility(0);
        TextView textView = this.f7088b;
        if (textView == null) {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
        textView.setVisibility(0);
        TextView textView2 = this.f7088b;
        if (textView2 != null) {
            textView2.post(new Runnable() { // from class: com.alibaba.aliexpress.android.search.core.pop.feedback.e
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            FeedbackContainer.j((FeedbackContainer) this);
                            break;
                        case 1:
                            OrderListFragment.I2((OrderListFragment) this);
                            break;
                        default:
                            AEFarm2x2NormalWidget.b((AEFarm2x2NormalWidget) this);
                            break;
                    }
                }
            });
        } else {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackContainer(@NotNull Context context, @Nullable PopWindowBean popWindowBean, @Nullable FeedbackScene feedbackScene, @Nullable FrameLayout frameLayout, @Nullable String str, @Nullable l8.a aVar) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject trace;
        JSONObject jSONObject4;
        JSONObject trace2;
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        HashMap<String, String> map = new HashMap<>();
        this.f7104r = map;
        this.f7106t = true;
        this.f7110x = new Handler(Looper.getMainLooper());
        this.f7100n = feedbackScene;
        this.f7101o = frameLayout;
        this.f7103q = context;
        u uVar = u.f7153a;
        boolean z10 = uVar.c() && feedbackScene == FeedbackScene.Search;
        this.f7111y = z10;
        if (z10) {
            UserFeedBackBean userFeedBackBeanB = uVar.b();
            String jSONString = null;
            if (((userFeedBackBeanB == null || (trace2 = userFeedBackBeanB.getTrace()) == null) ? null : trace2.getJSONObject("utLogMap")) != null) {
                UserFeedBackBean userFeedBackBeanB2 = uVar.b();
                if (userFeedBackBeanB2 != null && (trace = userFeedBackBeanB2.getTrace()) != null && (jSONObject4 = trace.getJSONObject("utLogMap")) != null) {
                    jSONString = jSONObject4.toJSONString();
                }
                map.put("utLogMap", jSONString == null ? CodeInputView.EMPTY_TEXT : jSONString);
            }
        } else if (popWindowBean != null && (jSONObject = popWindowBean.originData) != null && (jSONObject2 = jSONObject.getJSONObject("content")) != null && (jSONObject3 = jSONObject2.getJSONObject("extInfo")) != null) {
            for (Map.Entry<String, Object> entry : jSONObject3.entrySet()) {
                HashMap<String, String> map2 = this.f7104r;
                String key = entry.getKey();
                kotlin.jvm.internal.i.e(key, "it.key");
                map2.put(key, entry.getValue().toString());
            }
        }
        this.f7109w = aVar;
        this.f7102p = str;
        t();
        if (this.f7087a == null) {
            return;
        }
        x();
        w();
    }

    public /* synthetic */ FeedbackContainer(Context context, PopWindowBean popWindowBean, FeedbackScene feedbackScene, FrameLayout frameLayout, String str, l8.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, popWindowBean, feedbackScene, frameLayout, str, (i10 & 32) != 0 ? null : aVar);
    }
}
