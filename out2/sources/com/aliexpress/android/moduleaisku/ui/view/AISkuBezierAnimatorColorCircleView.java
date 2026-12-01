package com.aliexpress.android.moduleaisku.ui.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.sky.user.widgets.SkyEditText;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0002\u001d\u001eB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ!\u0010\u0014\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/AISkuBezierAnimatorColorCircleView;", "Landroid/widget/FrameLayout;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Point;", "position", "Lkotlin/l;", "setStartPosition", "(Landroid/graphics/Point;)V", "setEndPosition", InitSecurityBridge.BLANK_STRING, "start", "end", "setGradientColors", "(Ljava/lang/String;Ljava/lang/Integer;)V", "startBeizerAnimation", "()V", "Landroid/animation/ValueAnimator;", "animation", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "Companion", "a", "b", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuBezierAnimatorColorCircleView extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public Point a;

    @Nullable
    public Point b;

    @NotNull
    public String c;
    public int d;

    @NotNull
    public final View e;

    public static final class a implements TypeEvaluator<Point> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Point a;

        public a(@NotNull Point point) {
            this.a = point;
        }

        @Override // android.animation.TypeEvaluator
        public final Point evaluate(float f, Point point, Point point2) {
            Point point3 = point;
            Point point4 = point2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1425947219")) {
                return (Point) iSurgeon.surgeon$dispatch("1425947219", new Object[]{this, Float.valueOf(f), point3, point4});
            }
            kotlin.jvm.internal.i.f(point3, "startValue");
            kotlin.jvm.internal.i.f(point4, "endValue");
            float f2 = 1 - f;
            float f3 = f2 * f2;
            float f4 = point3.x * f3;
            float f5 = 2 * f * f2;
            Point point5 = this.a;
            float f6 = f * f;
            return new Point((int) ((point4.x * f6) + (point5.x * f5) + f4), (int) ((f6 * point4.y) + (f5 * point5.y) + (f3 * point3.y)));
        }
    }

    public static final class c extends AnimatorListenerAdapter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-904445800")) {
                iSurgeon.surgeon$dispatch("-904445800", new Object[]{this, animator});
                return;
            }
            kotlin.jvm.internal.i.f(animator, "animation");
            AISkuBezierAnimatorColorCircleView aISkuBezierAnimatorColorCircleView = AISkuBezierAnimatorColorCircleView.this;
            ViewParent parent = aISkuBezierAnimatorColorCircleView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(aISkuBezierAnimatorColorCircleView);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuBezierAnimatorColorCircleView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(AISkuBezierAnimatorColorCircleView aISkuBezierAnimatorColorCircleView, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-275426118")) {
            iSurgeon.surgeon$dispatch("-275426118", new Object[]{aISkuBezierAnimatorColorCircleView, valueAnimator});
            return;
        }
        try {
            Object animatedValue = valueAnimator.getAnimatedValue();
            kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            Drawable background = aISkuBezierAnimatorColorCircleView.e.getBackground();
            Drawable drawableMutate = background != null ? background.mutate() : null;
            if (drawableMutate instanceof GradientDrawable) {
                ((GradientDrawable) drawableMutate).setColor(iIntValue);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@NotNull ValueAnimator animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1063270941")) {
            iSurgeon.surgeon$dispatch("1063270941", new Object[]{this, animation});
            return;
        }
        kotlin.jvm.internal.i.f(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
        Point point = (Point) animatedValue;
        setX(point.x);
        setY(point.y);
        invalidate();
    }

    public final void setEndPosition(@NotNull Point position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1715960922")) {
            iSurgeon.surgeon$dispatch("-1715960922", new Object[]{this, position});
        } else {
            kotlin.jvm.internal.i.f(position, "position");
            this.b = position;
        }
    }

    public final void setGradientColors(@Nullable String start, @Nullable Integer end) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "212545034")) {
            iSurgeon.surgeon$dispatch("212545034", new Object[]{this, start, end});
            return;
        }
        if (start == null || start.length() == 0) {
            start = "#FF0000";
        }
        this.c = start;
        this.d = end != null ? end.intValue() : -65536;
    }

    public final void setStartPosition(@NotNull Point position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2136990145")) {
            iSurgeon.surgeon$dispatch("-2136990145", new Object[]{this, position});
            return;
        }
        kotlin.jvm.internal.i.f(position, "position");
        position.y -= 10;
        this.a = position;
    }

    public final void startBeizerAnimation() {
        Point point;
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "729562276")) {
            iSurgeon.surgeon$dispatch("729562276", new Object[]{this});
            return;
        }
        Point point2 = this.a;
        if (point2 == null || (point = this.b) == null) {
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new a(new Point((point2.x + point.x) / 2, point2.y - com.aliexpress.service.utils.a.a(getContext(), 100.0f))), point2, point);
        valueAnimatorOfObject.addUpdateListener(this);
        valueAnimatorOfObject.addListener(new c());
        valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        try {
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(Color.parseColor(this.c), this.d);
            valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.moduleaisku.ui.view.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    switch (i) {
                        case 0:
                            AISkuBezierAnimatorColorCircleView.a((AISkuBezierAnimatorColorCircleView) this, valueAnimator);
                            break;
                        default:
                            SkyEditText.c(this, valueAnimator);
                            break;
                    }
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfObject, valueAnimatorOfArgb);
            animatorSet.setDuration(500L);
            animatorSet.start();
            Result.constructor-impl(animatorSet);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuBezierAnimatorColorCircleView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ AISkuBezierAnimatorColorCircleView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AISkuBezierAnimatorColorCircleView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.i.f(context, "context");
        this.c = "#FF0000";
        this.d = -65536;
        View viewInflate = View.inflate(context, 2131558718, null);
        kotlin.jvm.internal.i.e(viewInflate, "inflate(context, R.layou…rcle_add_cart_view, null)");
        this.e = viewInflate;
        addView(viewInflate, new FrameLayout.LayoutParams(-2, -2));
    }
}
