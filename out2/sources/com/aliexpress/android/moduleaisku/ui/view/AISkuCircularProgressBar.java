package com.aliexpress.android.moduleaisku.ui.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.sky.user.widgets.SkyEditText;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0015¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u0016J\u0015\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/AISkuCircularProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/l;", "onDraw", "(Landroid/graphics/Canvas;)V", InitSecurityBridge.BLANK_STRING, "progress", "Lkotlin/Function0;", "animEnd", "setProgress", "(ILkv1/a;)V", "getProgress", "()I", "resetProgress", "(I)V", InitSecurityBridge.BLANK_STRING, "colors", "setProgressGradientColors", "([I)V", "getProgressGradientColors", "()[I", "color", "setBackgroundPaintColor", InitSecurityBridge.BLANK_STRING, "width", "setStrokeWidth", "(F)V", "Companion", "b", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuCircularProgressBar extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long ANIMATION_TIME_DEFAULT = 600;
    public int a;
    public final int b;

    @NotNull
    public int[] c;
    public int d;
    public float e;

    @NotNull
    public final Paint f;

    @NotNull
    public final Paint g;

    @NotNull
    public final RectF h;

    @Nullable
    public final ValueAnimator i;

    @Nullable
    public kv1.a<l> j;

    public static final class a implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1594010822")) {
                iSurgeon.surgeon$dispatch("1594010822", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1773849559")) {
                iSurgeon.surgeon$dispatch("-1773849559", new Object[]{this, animator});
                return;
            }
            kotlin.jvm.internal.i.f(animator, "animation");
            kv1.a aVar = AISkuCircularProgressBar.this.j;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-387380859")) {
                iSurgeon.surgeon$dispatch("-387380859", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1011811518")) {
                iSurgeon.surgeon$dispatch("-1011811518", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuCircularProgressBar(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(attributeSet, "attrs");
        this.b = 100;
        this.c = new int[]{-65536, -65536};
        this.d = -3355444;
        this.e = 20.0f;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.BUTT);
        this.g = paint2;
        this.h = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.aliexpress.app.d.V);
        this.a = typedArrayObtainStyledAttributes.getInt(11, 0);
        this.d = typedArrayObtainStyledAttributes.getColor(0, -3355444);
        this.e = typedArrayObtainStyledAttributes.getDimension(12, com.aliexpress.service.utils.a.a(context, 5.0f));
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(this.d);
        int i = this.a;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i);
        this.i = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        }
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setDuration(600L);
        }
        if (valueAnimatorOfInt != null) {
            final int i2 = 0;
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.aliexpress.android.moduleaisku.ui.view.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    switch (i2) {
                        case 0:
                            AISkuCircularProgressBar.a((AISkuCircularProgressBar) this, valueAnimator);
                            break;
                        default:
                            SkyEditText.d(this, valueAnimator);
                            break;
                    }
                }
            });
        }
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addListener(new a());
        }
    }

    public static void a(AISkuCircularProgressBar aISkuCircularProgressBar, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "22150307")) {
            iSurgeon.surgeon$dispatch("22150307", new Object[]{aISkuCircularProgressBar, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        kotlin.jvm.internal.i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        aISkuCircularProgressBar.a = ((Integer) animatedValue).intValue();
        aISkuCircularProgressBar.postInvalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setProgress$default(AISkuCircularProgressBar aISkuCircularProgressBar, int i, kv1.a aVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            aVar = null;
        }
        aISkuCircularProgressBar.setProgress(i, aVar);
    }

    public final int getProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-71364630") ? ((Integer) iSurgeon.surgeon$dispatch("-71364630", new Object[]{this})).intValue() : this.a;
    }

    @NotNull
    public final int[] getProgressGradientColors() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1064920109") ? (int[]) iSurgeon.surgeon$dispatch("1064920109", new Object[]{this}) : this.c;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1560823976")) {
            iSurgeon.surgeon$dispatch("-1560823976", new Object[]{this, canvas});
            return;
        }
        kotlin.jvm.internal.i.f(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        float f = (this.a * 360.0f) / this.b;
        RectF rectF = this.h;
        float f2 = this.e / 2.0f;
        float f3 = 2;
        rectF.set(f2, f2, getWidth() - (this.e / f3), getHeight() - (this.e / f3));
        Paint paint = this.f;
        paint.setStrokeWidth(this.e);
        Paint paint2 = this.g;
        paint2.setStrokeWidth(this.e);
        canvas.drawArc(rectF, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, 360.0f, false, paint);
        SweepGradient sweepGradient = new SweepGradient(getWidth() / 2.0f, getHeight() / 2.0f, this.c, (float[]) null);
        Matrix matrix = new Matrix();
        matrix.setRotate(-90.0f, getWidth() / 2.0f, getHeight() / 2.0f);
        sweepGradient.setLocalMatrix(matrix);
        paint2.setShader(sweepGradient);
        if (f > 360.0f) {
            canvas.rotate(f - 360.0f, getWidth() / 2.0f, getHeight() / 2.0f);
        }
        canvas.drawArc(rectF, -90.0f, f > 360.0f ? 360.0f : f, false, paint2);
        canvas.restore();
    }

    public final void resetProgress(int progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2068498341")) {
            iSurgeon.surgeon$dispatch("2068498341", new Object[]{this, Integer.valueOf(progress)});
        } else {
            this.a = progress;
        }
    }

    public final void setBackgroundPaintColor(int color) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1652073918")) {
            iSurgeon.surgeon$dispatch("1652073918", new Object[]{this, Integer.valueOf(color)});
            return;
        }
        this.d = color;
        this.f.setColor(color);
        invalidate();
    }

    public final void setProgress(int progress, @Nullable kv1.a<l> animEnd) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1149249953")) {
            iSurgeon.surgeon$dispatch("-1149249953", new Object[]{this, Integer.valueOf(progress), animEnd});
            return;
        }
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            try {
                if (valueAnimator.isRunning()) {
                    return;
                }
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
                return;
            }
        }
        if (progress == this.a) {
            return;
        }
        this.j = animEnd;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (valueAnimator != null) {
            valueAnimator.setIntValues(this.a, progress);
        }
        long jAbs = ((long) (Math.abs((progress / 101) - (this.a / 101)) + 1)) * 600;
        if (valueAnimator != null) {
            valueAnimator.setDuration(jAbs);
        }
        if (valueAnimator != null) {
            valueAnimator.start();
            lVar = l.a;
        } else {
            lVar = null;
        }
        Result.constructor-impl(lVar);
    }

    public final void setProgressGradientColors(@NotNull int[] colors) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1209950119")) {
            iSurgeon.surgeon$dispatch("-1209950119", new Object[]{this, colors});
            return;
        }
        kotlin.jvm.internal.i.f(colors, "colors");
        this.c = colors;
        invalidate();
    }

    public final void setStrokeWidth(float width) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064885220")) {
            iSurgeon.surgeon$dispatch("-2064885220", new Object[]{this, Float.valueOf(width)});
        } else {
            this.e = width;
            invalidate();
        }
    }
}
