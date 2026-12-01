package com.aliexpress.android.aehome.modules.topBar.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.topBar.types.DisplayMode;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.cart.anc.engine.ANCCartMainViewModel;
import com.aliexpress.module.widget.widget.AEDeals2x2NormalWidget;
import com.taobao.android.animationkit.GuardedLottieAnimationView;
import java.text.MessageFormat;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 +2\u00020\u0001:\u0002,-B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eRA\u0010*\u001a!\u0012\u0015\u0012\u0013\u0018\u00010 ¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/aliexpress/android/aehome/modules/topBar/ui/CoinEntryView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/widget/ImageView;", "currentIconView$ae_home_harness_release", "()Landroid/widget/ImageView;", "currentIconView", "Landroid/widget/TextView;", "currentBadgeText$ae_home_harness_release", "()Landroid/widget/TextView;", "currentBadgeText", "Lcom/aliexpress/android/aehome/modules/topBar/ui/BadgeRedDotView;", "currentRedDot$ae_home_harness_release", "()Lcom/aliexpress/android/aehome/modules/topBar/ui/BadgeRedDotView;", "currentRedDot", "Llw/b;", "sub", "Lkotlin/l;", "render", "(Llw/b;)V", "Lvv/e;", "theme", "applyTheme", "(Lvv/e;)V", "Lkotlin/Function1;", InitSecurityBridge.BLANK_STRING, "Lkotlin/ParameterName;", "name", "actionUrl", "p", "Lkv1/l;", "getOnCoinClick", "()Lkv1/l;", "setOnCoinClick", "(Lkv1/l;)V", "onCoinClick", "Companion", "a", "LottieTarget", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CoinEntryView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int ARROW_SIZE_DP = 12;

    @NotNull
    public static final String BADGE_BG_HEX = "#F00633";
    public static final int BADGE_CORNER_RADIUS_DP = 7;
    public static final int BADGE_MIN_HEIGHT_DP = 14;
    public static final int BADGE_PADDING_DP = 4;
    public static final float BADGE_TEXT_SP = 10.0f;
    public static final int COIN_ICON_SIZE_DP = 24;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final long EXPAND_ANIM_DURATION_MS = 300;
    public static final int EXPAND_TRANSLATE_X_DP = 50;

    @NotNull
    public static final String PILL_BG_HEX = "#FF4747";
    public static final int PILL_CORNER_RADIUS_DP = 15;
    public static final int PILL_HEIGHT_DP = 30;
    public static final int PILL_ICON_CONTAINER_SIZE_DP = 24;
    public static final int PILL_ICON_SIZE_DP = 24;
    public static final int PILL_PADDING_END_DP = 6;
    public static final int PILL_PADDING_START_DP = 5;
    public static final int PILL_TEXT_MARGIN_START_DP = 4;
    public static final float PILL_TEXT_SP = 10.0f;
    public static final int RED_DOT_OFFSET_DP = 2;
    public static final int VIEW_SIZE_DP = 30;

    @NotNull
    public final RemoteImageView a;

    @NotNull
    public final TextView b;

    @NotNull
    public final BadgeRedDotView c;

    @NotNull
    public final LinearLayout d;

    @NotNull
    public final FrameLayout e;

    @NotNull
    public final RemoteImageView f;

    @NotNull
    public final TextView g;

    @NotNull
    public final RemoteImageView h;

    @Nullable
    public GuardedLottieAnimationView i;

    @Nullable
    public String j;

    @NotNull
    public LottieTarget k;

    @Nullable
    public String l;

    @Nullable
    public ValueAnimator m;

    @NotNull
    public DisplayMode n;

    @Nullable
    public lw.b.a o;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public l<? super String, kotlin.l> onCoinClick;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/aliexpress/android/aehome/modules/topBar/ui/CoinEntryView$LottieTarget;", InitSecurityBridge.BLANK_STRING, "(Ljava/lang/String;I)V", "NONE", "COLLAPSED", "EXPANDED", "ae-home-harness_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum LottieTarget {
        NONE,
        COLLAPSED,
        EXPANDED
    }

    /* JADX INFO: renamed from: com.aliexpress.android.aehome.modules.topBar.ui.CoinEntryView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CoinEntryView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static void a(int i, CoinEntryView coinEntryView, int i2, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-295120934")) {
            iSurgeon.surgeon$dispatch("-295120934", new Object[]{Integer.valueOf(i), coinEntryView, Integer.valueOf(i2), valueAnimator});
        } else {
            i.f(coinEntryView, "this$0");
            coinEntryView.d.setClipBounds(new Rect((int) ((1.0f - valueAnimator.getAnimatedFraction()) * i), 0, i, i2));
        }
    }

    public static /* synthetic */ void applyCollapsed$default(CoinEntryView coinEntryView, String str, String str2, String str3, boolean z, String str4, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        coinEntryView.d(str, str2, str3, str4, z);
    }

    public static void b(final CoinEntryView coinEntryView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "151970533")) {
            iSurgeon.surgeon$dispatch("151970533", new Object[]{coinEntryView});
            return;
        }
        i.f(coinEntryView, "this$0");
        LinearLayout linearLayout = coinEntryView.d;
        final int width = linearLayout.getWidth();
        final int height = linearLayout.getHeight();
        if (width <= 0 || height <= 0) {
            linearLayout.setClipBounds(null);
            coinEntryView.k();
            return;
        }
        linearLayout.setClipBounds(new Rect(width, 0, width, height));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.aehome.modules.topBar.ui.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CoinEntryView.a(width, coinEntryView, height, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new d(coinEntryView));
        coinEntryView.m = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public static void c(CoinEntryView coinEntryView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-96109665")) {
            iSurgeon.surgeon$dispatch("-96109665", new Object[]{coinEntryView, view});
            return;
        }
        l<? super String, kotlin.l> lVar = coinEntryView.onCoinClick;
        if (lVar != null) {
            lVar.invoke(coinEntryView.l);
        }
    }

    public final void applyTheme(@NotNull vv.e theme) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1196478298")) {
            iSurgeon.surgeon$dispatch("1196478298", new Object[]{this, theme});
        } else {
            i.f(theme, "theme");
        }
    }

    @NotNull
    public final TextView currentBadgeText$ae_home_harness_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1549321754") ? (TextView) iSurgeon.surgeon$dispatch("1549321754", new Object[]{this}) : this.b;
    }

    @NotNull
    public final ImageView currentIconView$ae_home_harness_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-737965608") ? (ImageView) iSurgeon.surgeon$dispatch("-737965608", new Object[]{this}) : this.a;
    }

    @NotNull
    public final BadgeRedDotView currentRedDot$ae_home_harness_release() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "790250334") ? (BadgeRedDotView) iSurgeon.surgeon$dispatch("790250334", new Object[]{this}) : this.c;
    }

    public final void d(String str, String str2, String str3, String str4, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1422477827")) {
            iSurgeon.surgeon$dispatch("-1422477827", new Object[]{this, str, str2, str3, Boolean.valueOf(z), str4});
            return;
        }
        l();
        h();
        e(str2);
        j(str);
        TextView textView = this.b;
        if (str3 == null || str3.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str3);
        }
        this.c.setShowRedDot(z);
        if (str4 == null || str4.length() == 0) {
            return;
        }
        m(str4, LottieTarget.COLLAPSED);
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
    public final void e(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "577584019")) {
            iSurgeon.surgeon$dispatch("577584019", new Object[]{this, str});
            return;
        }
        if (str == null || str.length() == 0) {
            setBackground(null);
            return;
        }
        try {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(Color.parseColor(str));
            setBackground(gradientDrawable);
        } catch (Throwable unused) {
        }
    }

    public final void f(lw.b.a aVar) {
        String str;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "692780329")) {
            iSurgeon.surgeon$dispatch("692780329", new Object[]{this, aVar});
            return;
        }
        this.o = null;
        setBackground(null);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = -2;
        setLayoutParams(layoutParams);
        this.a.setVisibility(8);
        this.b.setVisibility(8);
        h();
        this.c.setShowRedDot(aVar.n());
        String strL = aVar.l();
        String strH = aVar.h();
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "755476571");
        TextView textView = this.g;
        LinearLayout linearLayout = this.d;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("755476571", new Object[]{this, strL, strH});
        } else {
            if (strL != null && strL.length() != 0) {
                try {
                    Drawable background = linearLayout.getBackground();
                    GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setColor(Color.parseColor(strL));
                    }
                } catch (Throwable unused) {
                }
            }
            if (strH != null && strH.length() != 0) {
                try {
                    textView.setTextColor(Color.parseColor(strH));
                } catch (Throwable unused2) {
                }
            }
        }
        linearLayout.setVisibility(0);
        RemoteImageView remoteImageView = this.f;
        remoteImageView.setVisibility(0);
        String strI = aVar.i();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-121145154")) {
            iSurgeon3.surgeon$dispatch("-121145154", new Object[]{this, strI});
        } else if (strI != null && strI.length() != 0) {
            try {
                te.g.n().q(remoteImageView, RequestParams.p().O0(strI));
            } catch (Throwable th) {
                if (vw.e.a.f()) {
                    StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                    StringBuilder sb2 = new StringBuilder("[CoinEntryView] painter loadPillIcon threw url=");
                    sb2.append(strI);
                    sb2.append(' ');
                    System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, sb2, sb));
                }
            }
        }
        g(LottieTarget.EXPANDED);
        String strB = aVar.b();
        if (strB == null) {
            String strC = aVar.c();
            String strE = aVar.e();
            if (strE == null) {
                strE = String.valueOf(aVar.f());
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1073538699")) {
                str = (String) iSurgeon4.surgeon$dispatch("-1073538699", new Object[]{this, strC, strE});
            } else {
                if (strC != null && strC.length() != 0) {
                    try {
                        str = MessageFormat.format(strC, strE);
                        i.e(str, "{\n            MessageFor…ern, coinCount)\n        }");
                    } catch (Throwable unused3) {
                        strB = strE;
                    }
                }
                strB = strE;
            }
            strB = str;
        }
        textView.setText(strB);
        String strD = aVar.d();
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-977853310")) {
            iSurgeon5.surgeon$dispatch("-977853310", new Object[]{this, strD});
        } else {
            RemoteImageView remoteImageView2 = this.h;
            if (strD == null || strD.length() == 0) {
                remoteImageView2.setVisibility(8);
            } else {
                remoteImageView2.setVisibility(0);
                try {
                    te.g.n().q(remoteImageView2, RequestParams.p().O0(strD));
                } catch (Throwable th2) {
                    if (vw.e.a.f()) {
                        StringBuilder sb3 = new StringBuilder("HomeFlowLog_New: ");
                        StringBuilder sb4 = new StringBuilder("[CoinEntryView] arrow loadPhoto threw url=");
                        sb4.append(strD);
                        sb4.append(' ');
                        System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th2, sb4, sb3));
                    }
                }
            }
        }
        if (!aVar.m()) {
            k();
            return;
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "1503451080")) {
            iSurgeon6.surgeon$dispatch("1503451080", new Object[]{this});
            return;
        }
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        linearLayout.setClipBounds(new Rect(0, 0, 0, 0));
        linearLayout.setVisibility(0);
        linearLayout.post(new Runnable() { // from class: com.aliexpress.android.aehome.modules.topBar.ui.a
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        CoinEntryView.b((CoinEntryView) this);
                        break;
                    case 1:
                        ANCCartMainViewModel.V1((ANCCartMainViewModel) this);
                        break;
                    default:
                        AEDeals2x2NormalWidget.b((AEDeals2x2NormalWidget) this);
                        break;
                }
            }
        });
    }

    public final void g(LottieTarget lottieTarget) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2112675711")) {
            iSurgeon.surgeon$dispatch("2112675711", new Object[]{this, lottieTarget});
            return;
        }
        this.k = lottieTarget;
        View view = this.i;
        if (view == null) {
            return;
        }
        FrameLayout frameLayout = lottieTarget == LottieTarget.EXPANDED ? this.e : this;
        if (view.getParent() != frameLayout) {
            ViewParent parent = view.getParent();
            FrameLayout frameLayout2 = parent instanceof FrameLayout ? (FrameLayout) parent : null;
            if (frameLayout2 != null) {
                frameLayout2.removeView(view);
            }
            frameLayout.addView(view);
        }
        view.setLayoutParams(new FrameLayout.LayoutParams(i(24), i(24), 17));
        this.c.bringToFront();
    }

    @Nullable
    public final l<String, kotlin.l> getOnCoinClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "653240306") ? (l) iSurgeon.surgeon$dispatch("653240306", new Object[]{this}) : this.onCoinClick;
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
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1144316047")) {
            iSurgeon.surgeon$dispatch("1144316047", new Object[]{this});
            return;
        }
        BadgeRedDotView badgeRedDotView = this.c;
        if (badgeRedDotView.getParent() != this) {
            ViewParent parent = badgeRedDotView.getParent();
            FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
            if (frameLayout != null) {
                frameLayout.removeView(badgeRedDotView);
            }
            addView(badgeRedDotView);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i(9), i(9), 8388661);
        layoutParams.topMargin = -i(2);
        badgeRedDotView.setLayoutParams(layoutParams);
        badgeRedDotView.bringToFront();
    }

    public final int i(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-266692874") ? ((Integer) iSurgeon.surgeon$dispatch("-266692874", new Object[]{this, Integer.valueOf(i)})).intValue() : (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1233123209")) {
            iSurgeon.surgeon$dispatch("-1233123209", new Object[]{this, str});
            return;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            int i = i(24);
            te.g gVarN = te.g.n();
            RemoteImageView remoteImageView = this.a;
            RequestParams requestParamsO0 = RequestParams.p().O0(str);
            ISurgeon iSurgeon2 = $surgeonFlag;
            gVarN.q(remoteImageView, requestParamsO0.t0(InstrumentAPI.support(iSurgeon2, "517267593") ? (we.h) iSurgeon2.surgeon$dispatch("517267593", new Object[]{this, str, Integer.valueOf(i)}) : new c(str, i)));
        } catch (Throwable th) {
            if (vw.e.a.f()) {
                StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
                StringBuilder sb2 = new StringBuilder("[CoinEntryView] painter loadPhoto threw url=");
                sb2.append(str);
                sb2.append(' ');
                System.out.println((Object) com.alibaba.sky.auth.user.pojo.a.a(th, sb2, sb));
            }
        }
    }

    public final void k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "953716235")) {
            iSurgeon.surgeon$dispatch("953716235", new Object[]{this});
            return;
        }
        GuardedLottieAnimationView guardedLottieAnimationView = this.i;
        if (guardedLottieAnimationView == null || guardedLottieAnimationView.getComposition() == null) {
            return;
        }
        if (this.k == LottieTarget.EXPANDED) {
            this.f.setVisibility(8);
        } else {
            this.a.setVisibility(8);
        }
        guardedLottieAnimationView.setVisibility(0);
        guardedLottieAnimationView.playAnimation();
        this.c.bringToFront();
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757223075")) {
            iSurgeon.surgeon$dispatch("757223075", new Object[]{this});
            return;
        }
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.m = null;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = i(30);
        setLayoutParams(layoutParams);
        LinearLayout linearLayout = this.d;
        linearLayout.setVisibility(8);
        linearLayout.setClipBounds(null);
        this.a.setVisibility(0);
        GuardedLottieAnimationView guardedLottieAnimationView = this.i;
        if (guardedLottieAnimationView != null) {
            guardedLottieAnimationView.cancelAnimation();
            guardedLottieAnimationView.setVisibility(8);
        }
        this.f.setVisibility(0);
        this.n = DisplayMode.COLLAPSED;
    }

    public final void m(String str, LottieTarget lottieTarget) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2133968962")) {
            iSurgeon.surgeon$dispatch("-2133968962", new Object[]{this, str, lottieTarget});
            return;
        }
        if (str == null || str.length() == 0) {
            GuardedLottieAnimationView guardedLottieAnimationView = this.i;
            if (guardedLottieAnimationView != null) {
                guardedLottieAnimationView.setVisibility(8);
            }
            this.k = LottieTarget.NONE;
            return;
        }
        g(lottieTarget);
        if (str.equals(this.j)) {
            GuardedLottieAnimationView guardedLottieAnimationView2 = this.i;
            if ((guardedLottieAnimationView2 != null ? guardedLottieAnimationView2.getComposition() : null) != null) {
                k();
                return;
            }
        }
        this.j = str;
        if (this.i == null) {
            GuardedLottieAnimationView guardedLottieAnimationView3 = new GuardedLottieAnimationView(getContext());
            Context context = getContext();
            i.e(context, "context");
            guardedLottieAnimationView3.setFontAssetDelegate(new com.aliexpress.component.ahe.view.widgets.a(context));
            guardedLottieAnimationView3.setScaleType(ImageView.ScaleType.FIT_CENTER);
            guardedLottieAnimationView3.setPadding(0, 0, 0, 0);
            this.i = guardedLottieAnimationView3;
            guardedLottieAnimationView3.setVisibility(8);
            g(lottieTarget);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "658991519")) {
            iSurgeon2.surgeon$dispatch("658991519", new Object[]{this, str});
        } else {
            ax1.b bVar = q0.a;
            kotlinx.coroutines.f.a(f0.a(u.a), (z) null, (CoroutineStart) null, new CoinEntryView$fetchAndPrepareLottie$1(this, str, null), 3);
        }
    }

    public final void render(@NotNull lw.b sub) {
        CoinEntryView coinEntryView;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139869159")) {
            iSurgeon.surgeon$dispatch("139869159", new Object[]{this, sub});
            return;
        }
        i.f(sub, "sub");
        if (sub.equals(lw.b.c.a)) {
            setVisibility(8);
            this.l = null;
            this.o = null;
            l();
            setBackground(null);
            return;
        }
        boolean zEquals = sub.equals(lw.b.d.a);
        TextView textView = this.b;
        BadgeRedDotView badgeRedDotView = this.c;
        if (zEquals) {
            setVisibility(0);
            textView.setVisibility(8);
            badgeRedDotView.setShowRedDot(false);
            this.o = null;
            l();
            setBackground(null);
            return;
        }
        if (!(sub instanceof lw.b.a)) {
            if (sub instanceof lw.b.C0163b) {
                lw.b.C0163b c0163b = (lw.b.C0163b) sub;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1949984379")) {
                    iSurgeon2.surgeon$dispatch("1949984379", new Object[]{this, c0163b});
                    return;
                }
                setVisibility(0);
                this.l = c0163b.a();
                this.o = null;
                l();
                e(c0163b.c());
                j(c0163b.b());
                textView.setVisibility(8);
                badgeRedDotView.setShowRedDot(false);
                return;
            }
            return;
        }
        lw.b.a aVar = (lw.b.a) sub;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1205751163")) {
            iSurgeon3.surgeon$dispatch("-1205751163", new Object[]{this, aVar});
            return;
        }
        setVisibility(0);
        this.l = aVar.a();
        if (aVar.g() == DisplayMode.EXPANDED) {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1346629827")) {
                iSurgeon4.surgeon$dispatch("1346629827", new Object[]{this, aVar});
            } else {
                String strK = aVar.k();
                if (strK != null && strK.length() != 0 && strK.equals(this.j)) {
                    GuardedLottieAnimationView guardedLottieAnimationView = this.i;
                    if ((guardedLottieAnimationView != null ? guardedLottieAnimationView.getComposition() : null) != null) {
                        f(aVar);
                    }
                }
                this.o = aVar;
                applyCollapsed$default(this, aVar.i(), aVar.j(), null, aVar.n(), null, 16, null);
                coinEntryView = this;
                if (strK != null && strK.length() != 0) {
                    m(strK, LottieTarget.EXPANDED);
                }
            }
            coinEntryView = this;
        } else {
            coinEntryView = this;
            coinEntryView.o = null;
            coinEntryView.d(aVar.i(), aVar.j(), aVar.e(), aVar.k(), aVar.n());
        }
        coinEntryView.n = aVar.g();
    }

    public final void setOnCoinClick(@Nullable l<? super String, kotlin.l> lVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1726099196")) {
            iSurgeon.surgeon$dispatch("1726099196", new Object[]{this, lVar});
        } else {
            this.onCoinClick = lVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CoinEntryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ CoinEntryView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CoinEntryView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        i.f(context, "context");
        View remoteImageView = new RemoteImageView(context);
        remoteImageView.setLayoutParams(new FrameLayout.LayoutParams(i(24), i(24), 17));
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        remoteImageView.setScaleType(scaleType);
        Drawable drawableB = ContextCompat.c.b(context, 2131232148);
        remoteImageView.setImageDrawable(drawableB);
        remoteImageView.setDefaultDrawable(drawableB);
        remoteImageView.setErrorDrawable(drawableB);
        this.a = remoteImageView;
        TextView textView = new TextView(context);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 8388661));
        textView.setTextSize(2, 10.0f);
        textView.setTextColor(-1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#F00633"));
        gradientDrawable.setCornerRadius(i(7));
        textView.setBackground(gradientDrawable);
        textView.setPadding(i(4), 0, i(4), 0);
        textView.setMinWidth(i(14));
        textView.setMinHeight(i(14));
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        textView.setVisibility(8);
        this.b = textView;
        BadgeRedDotView badgeRedDotView = new BadgeRedDotView(context, null, 0, 6, null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i(9), i(9), 8388661);
        layoutParams.topMargin = -i(2);
        badgeRedDotView.setLayoutParams(layoutParams);
        this.c = badgeRedDotView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setColor(Color.parseColor(PILL_BG_HEX));
        gradientDrawable2.setCornerRadius(i(15));
        linearLayout.setBackground(gradientDrawable2);
        linearLayout.setPadding(i(5), 0, i(6), 0);
        linearLayout.setVisibility(8);
        this.d = linearLayout;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i(24), i(24));
        layoutParams2.gravity = 16;
        frameLayout.setLayoutParams(layoutParams2);
        this.e = frameLayout;
        View remoteImageView2 = new RemoteImageView(context);
        remoteImageView2.setLayoutParams(new FrameLayout.LayoutParams(i(24), i(24), 17));
        remoteImageView2.setScaleType(scaleType);
        this.f = remoteImageView2;
        TextView textView2 = new TextView(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMarginStart(i(4));
        layoutParams3.gravity = 16;
        textView2.setLayoutParams(layoutParams3);
        textView2.setTextSize(2, 10.0f);
        textView2.setTextColor(-1);
        textView2.setIncludeFontPadding(false);
        this.g = textView2;
        View remoteImageView3 = new RemoteImageView(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i(12), i(12));
        layoutParams4.setMarginStart(i(4));
        layoutParams4.gravity = 16;
        remoteImageView3.setLayoutParams(layoutParams4);
        remoteImageView3.setScaleType(scaleType);
        remoteImageView3.setVisibility(8);
        this.h = remoteImageView3;
        this.k = LottieTarget.NONE;
        this.n = DisplayMode.COLLAPSED;
        setLayoutParams(new FrameLayout.LayoutParams(i(30), i(30)));
        setClipChildren(false);
        setClipToPadding(false);
        addView(remoteImageView);
        addView(textView);
        h();
        frameLayout.addView(remoteImageView2);
        linearLayout.addView(frameLayout);
        linearLayout.addView(textView2);
        linearLayout.addView(remoteImageView3);
        addView(linearLayout, new FrameLayout.LayoutParams(-2, i(30), 17));
        setOnClickListener(new com.alibaba.aliexpress.android.search.core.loadmore.a(this, 1));
        setVisibility(0);
    }
}
