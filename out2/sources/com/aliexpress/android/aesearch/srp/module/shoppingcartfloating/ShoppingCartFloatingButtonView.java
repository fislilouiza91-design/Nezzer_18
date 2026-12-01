package com.aliexpress.android.aesearch.srp.module.shoppingcartfloating;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/shoppingcartfloating/ShoppingCartFloatingButtonView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ll10/a;", "state", "Lkotlin/l;", "render", "(Ll10/a;)V", "Lkotlin/Function0;", "callback", "setOnCartClickListener", "(Lkv1/a;)V", InitSecurityBridge.BLANK_STRING, "marginPx", "setExpandedEdgeMarginPx", "(I)V", "startCollapseAnimation", "()V", "scheduleRestoreAnimation", "cancelAnimations", "Companion", "a", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ShoppingCartFloatingButtonView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final TextView a;

    @Nullable
    public final View b;

    @NotNull
    public final Handler c;

    @Nullable
    public ValueAnimator d;

    @Nullable
    public ValueAnimator e;
    public boolean f;

    @Nullable
    public kv1.a<l> g;
    public final float h;
    public final long i;
    public final long j;

    @NotNull
    public final AccelerateDecelerateInterpolator k;

    public static final class b extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1131025909")) {
                iSurgeon.surgeon$dispatch("-1131025909", new Object[]{this, animator});
            } else {
                i.f(animator, "animation");
                ShoppingCartFloatingButtonView.this.f = true;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ShoppingCartFloatingButtonView(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(final ShoppingCartFloatingButtonView shoppingCartFloatingButtonView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1799905648")) {
            iSurgeon.surgeon$dispatch("1799905648", new Object[]{shoppingCartFloatingButtonView});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1333409750")) {
            iSurgeon2.surgeon$dispatch("-1333409750", new Object[]{shoppingCartFloatingButtonView, null});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "423921730")) {
            iSurgeon3.surgeon$dispatch("423921730", new Object[]{shoppingCartFloatingButtonView});
        } else {
            ValueAnimator valueAnimator = shoppingCartFloatingButtonView.d;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            shoppingCartFloatingButtonView.d = null;
        }
        ValueAnimator valueAnimator2 = shoppingCartFloatingButtonView.e;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(shoppingCartFloatingButtonView.getTranslationX(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        valueAnimatorOfFloat.setDuration(shoppingCartFloatingButtonView.i);
        valueAnimatorOfFloat.setInterpolator(shoppingCartFloatingButtonView.k);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                ShoppingCartFloatingButtonView.d(this.a, valueAnimator3);
            }
        });
        valueAnimatorOfFloat.addListener(new d(shoppingCartFloatingButtonView));
        valueAnimatorOfFloat.start();
        shoppingCartFloatingButtonView.e = valueAnimatorOfFloat;
    }

    public static void b(ShoppingCartFloatingButtonView shoppingCartFloatingButtonView, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1133795678")) {
            iSurgeon.surgeon$dispatch("1133795678", new Object[]{shoppingCartFloatingButtonView, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        i.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        shoppingCartFloatingButtonView.setTranslationX(((Float) animatedValue).floatValue());
    }

    public static void c(ShoppingCartFloatingButtonView shoppingCartFloatingButtonView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1837469956")) {
            iSurgeon.surgeon$dispatch("-1837469956", new Object[]{shoppingCartFloatingButtonView, view});
            return;
        }
        kv1.a<l> aVar = shoppingCartFloatingButtonView.g;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public static void d(ShoppingCartFloatingButtonView shoppingCartFloatingButtonView, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "97365526")) {
            iSurgeon.surgeon$dispatch("97365526", new Object[]{shoppingCartFloatingButtonView, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        i.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        shoppingCartFloatingButtonView.setTranslationX(((Float) animatedValue).floatValue());
    }

    public final void cancelAnimations() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900535961")) {
            iSurgeon.surgeon$dispatch("-1900535961", new Object[]{this});
            return;
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = null;
        ValueAnimator valueAnimator2 = this.e;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.e = null;
        this.c.removeCallbacksAndMessages(null);
        this.g = null;
        this.f = false;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1798295393")) {
            iSurgeon.surgeon$dispatch("-1798295393", new Object[]{this});
            return;
        }
        this.c.removeCallbacksAndMessages(null);
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.e = null;
    }

    public final float f() {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1750857812")) {
            return ((Float) iSurgeon.surgeon$dispatch("-1750857812", new Object[]{this})).floatValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1991547230")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1991547230", new Object[]{this})).booleanValue();
        } else if (getLayoutDirection() == 1) {
            zBooleanValue = true;
        }
        float f = this.h;
        return zBooleanValue ? -f : f;
    }

    public final void render(@NotNull l10.a state) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1676569750")) {
            iSurgeon.surgeon$dispatch("-1676569750", new Object[]{this, state});
            return;
        }
        i.f(state, "state");
        setVisibility(state.c() ? 0 : 8);
        if (state.c()) {
            boolean zB = state.b();
            TextView textView = this.a;
            if (!zB || state.a() == null) {
                if (textView == null) {
                    return;
                }
                textView.setVisibility(8);
            } else {
                if (textView != null) {
                    textView.setText(state.a());
                }
                if (textView == null) {
                    return;
                }
                textView.setVisibility(0);
            }
        }
    }

    public final void scheduleRestoreAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1015622691")) {
            iSurgeon.surgeon$dispatch("1015622691", new Object[]{this});
        } else {
            e();
            this.c.postDelayed(new com.alibaba.aliexpress.android.search.recommend.core.a(this, 2), this.j);
        }
    }

    public final void setExpandedEdgeMarginPx(int marginPx) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "973353047")) {
            iSurgeon.surgeon$dispatch("973353047", new Object[]{this, Integer.valueOf(marginPx)});
        } else if (this.f) {
            setTranslationX(f());
        }
    }

    public final void setOnCartClickListener(@NotNull kv1.a<l> callback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1386293148")) {
            iSurgeon.surgeon$dispatch("1386293148", new Object[]{this, callback});
        } else {
            i.f(callback, "callback");
            this.g = callback;
        }
    }

    public final void startCollapseAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1460151013")) {
            iSurgeon.surgeon$dispatch("-1460151013", new Object[]{this});
            return;
        }
        if (this.f) {
            return;
        }
        e();
        float f = f();
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getTranslationX(), f);
        valueAnimatorOfFloat.setDuration(this.i);
        valueAnimatorOfFloat.setInterpolator(this.k);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.aesearch.srp.module.shoppingcartfloating.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ShoppingCartFloatingButtonView.b(this.a, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.addListener(new b());
        valueAnimatorOfFloat.start();
        this.d = valueAnimatorOfFloat;
    }

    public /* synthetic */ ShoppingCartFloatingButtonView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShoppingCartFloatingButtonView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.c = new Handler(Looper.getMainLooper());
        this.i = 100L;
        this.j = 150L;
        this.k = new AccelerateDecelerateInterpolator();
        LayoutInflater.from(context).inflate(2131560973, (ViewGroup) this, true);
        iy.a aVar = new iy.a(this);
        this.a = (TextView) aVar.b(2131366501);
        View viewB = aVar.b(2131366502);
        this.b = viewB;
        this.h = 56.0f;
        if (viewB != null) {
            viewB.setOnClickListener(new a(this, 0));
        }
    }
}
