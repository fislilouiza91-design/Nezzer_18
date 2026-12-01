package com.aliexpress.android.aeaicart.ui.widget.island;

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
import com.aliexpress.app.d;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.module.qrcode.view.t;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0001#B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0015¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0014J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u0014J\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/widget/island/CircularProgressBar;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/l;", "onDraw", "(Landroid/graphics/Canvas;)V", InitSecurityBridge.BLANK_STRING, "progress", "Lkotlin/Function0;", "animEnd", "setProgress", "(ILkv1/a;)V", "setProgressWithoutAnim", "(I)V", "getProgress", "()I", "resetProgress", InitSecurityBridge.BLANK_STRING, "colors", "setProgressGradientColors", "([I)V", "color", "setBackgroundPaintColor", InitSecurityBridge.BLANK_STRING, "width", "setStrokeWidth", "(F)V", "Companion", "b", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CircularProgressBar extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long ANIMATION_TIME_DEFAULT = 600;
    public static final long ANIMATION_TIME_EVERY_ONE = 6;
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
            if (InstrumentAPI.support(iSurgeon, "1107824068")) {
                iSurgeon.surgeon$dispatch("1107824068", new Object[]{this, animator});
            } else {
                i.f(animator, "animation");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1861377045")) {
                iSurgeon.surgeon$dispatch("-1861377045", new Object[]{this, animator});
                return;
            }
            i.f(animator, "animation");
            kv1.a aVar = CircularProgressBar.this.j;
            if (aVar != null) {
                aVar.invoke();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-873567613")) {
                iSurgeon.surgeon$dispatch("-873567613", new Object[]{this, animator});
            } else {
                i.f(animator, "animation");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "773620356")) {
                iSurgeon.surgeon$dispatch("773620356", new Object[]{this, animator});
            } else {
                i.f(animator, "animation");
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public CircularProgressBar(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(CircularProgressBar circularProgressBar, ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900502082")) {
            iSurgeon.surgeon$dispatch("-1900502082", new Object[]{circularProgressBar, valueAnimator});
            return;
        }
        Object animatedValue = valueAnimator.getAnimatedValue();
        i.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        circularProgressBar.a = ((Integer) animatedValue).intValue();
        circularProgressBar.postInvalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setProgress$default(CircularProgressBar circularProgressBar, int i, kv1.a aVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            aVar = null;
        }
        circularProgressBar.setProgress(i, aVar);
    }

    public final int getProgress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1342695448") ? ((Integer) iSurgeon.surgeon$dispatch("-1342695448", new Object[]{this})).intValue() : this.a;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(@NotNull Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1356147626")) {
            iSurgeon.surgeon$dispatch("-1356147626", new Object[]{this, canvas});
            return;
        }
        i.f(canvas, "canvas");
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
        if (InstrumentAPI.support(iSurgeon, "873715431")) {
            iSurgeon.surgeon$dispatch("873715431", new Object[]{this, Integer.valueOf(progress)});
        } else {
            this.a = progress;
        }
    }

    public final void setBackgroundPaintColor(int color) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1030818432")) {
            iSurgeon.surgeon$dispatch("1030818432", new Object[]{this, Integer.valueOf(color)});
            return;
        }
        this.d = color;
        this.f.setColor(color);
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:8:0x0022, B:16:0x0031, B:13:0x002b, B:18:0x0035, B:20:0x0039, B:22:0x003e, B:23:0x0047, B:28:0x0060, B:30:0x0067, B:26:0x005b), top: B:37:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0035 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:8:0x0022, B:16:0x0031, B:13:0x002b, B:18:0x0035, B:20:0x0039, B:22:0x003e, B:23:0x0047, B:28:0x0060, B:30:0x0067, B:26:0x005b), top: B:37:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0039 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:8:0x0022, B:16:0x0031, B:13:0x002b, B:18:0x0035, B:20:0x0039, B:22:0x003e, B:23:0x0047, B:28:0x0060, B:30:0x0067, B:26:0x005b), top: B:37:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x003e A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:8:0x0022, B:16:0x0031, B:13:0x002b, B:18:0x0035, B:20:0x0039, B:22:0x003e, B:23:0x0047, B:28:0x0060, B:30:0x0067, B:26:0x005b), top: B:37:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:8:0x0022, B:16:0x0031, B:13:0x002b, B:18:0x0035, B:20:0x0039, B:22:0x003e, B:23:0x0047, B:28:0x0060, B:30:0x0067, B:26:0x005b), top: B:37:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0060 A[Catch: all -> 0x0029, TryCatch #0 {all -> 0x0029, blocks: (B:8:0x0022, B:16:0x0031, B:13:0x002b, B:18:0x0035, B:20:0x0039, B:22:0x003e, B:23:0x0047, B:28:0x0060, B:30:0x0067, B:26:0x005b), top: B:37:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x007a  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    public final void setProgress(int progress, @Nullable kv1.a<l> animEnd) {
        Object obj;
        Throwable th;
        long jAbs;
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1236777439")) {
            iSurgeon.surgeon$dispatch("-1236777439", new Object[]{this, Integer.valueOf(progress), animEnd});
            return;
        }
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            try {
                if (!valueAnimator.isRunning()) {
                    if (progress != this.a) {
                        this.j = animEnd;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        if (valueAnimator != null) {
                            valueAnimator.setIntValues(this.a, progress);
                        }
                        jAbs = ((long) (Math.abs((progress / 101) - (this.a / 101)) + 1)) * 600;
                        if (valueAnimator == null) {
                            valueAnimator.setDuration(jAbs);
                        }
                        if (valueAnimator != null) {
                            valueAnimator.start();
                            lVar = l.a;
                        } else {
                            lVar = null;
                        }
                        obj = Result.constructor-impl(lVar);
                        th = Result.exceptionOrNull-impl(obj);
                        if (th != null) {
                            com.aliexpress.service.utils.l.c("CircularProgressBar", th.getMessage(), new Object[0]);
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
        } else if (progress != this.a) {
            this.j = animEnd;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (valueAnimator != null) {
                valueAnimator.setIntValues(this.a, progress);
            }
            jAbs = ((long) (Math.abs((progress / 101) - (this.a / 101)) + 1)) * 600;
            if (valueAnimator == null) {
                valueAnimator.setDuration(jAbs);
            }
            if (valueAnimator != null) {
                valueAnimator.start();
                lVar = l.a;
            } else {
                lVar = null;
            }
            obj = Result.constructor-impl(lVar);
            th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                com.aliexpress.service.utils.l.c("CircularProgressBar", th.getMessage(), new Object[0]);
                return;
            }
            return;
        }
        if (animEnd != null) {
            animEnd.invoke();
        }
    }

    public final void setProgressGradientColors(@NotNull int[] colors) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2018055081")) {
            iSurgeon.surgeon$dispatch("-2018055081", new Object[]{this, colors});
            return;
        }
        i.f(colors, "colors");
        this.c = colors;
        invalidate();
    }

    public final void setProgressWithoutAnim(int progress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-579203461")) {
            iSurgeon.surgeon$dispatch("-579203461", new Object[]{this, Integer.valueOf(progress)});
            return;
        }
        ValueAnimator valueAnimator = this.i;
        if ((valueAnimator == null || !valueAnimator.isRunning()) && progress != this.a) {
            this.a = progress;
            postInvalidate();
        }
    }

    public final void setStrokeWidth(float width) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-448449766")) {
            iSurgeon.surgeon$dispatch("-448449766", new Object[]{this, Float.valueOf(width)});
        } else {
            this.e = width;
            invalidate();
        }
    }

    public /* synthetic */ CircularProgressBar(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircularProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.b = 100;
        this.c = new int[]{-16776961, -16711936};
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.Q);
        this.a = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.d = typedArrayObtainStyledAttributes.getColor(0, -3355444);
        this.e = typedArrayObtainStyledAttributes.getDimension(2, com.aliexpress.service.utils.a.a(context, 5.0f));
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
            valueAnimatorOfInt.addUpdateListener(new t(this, 1));
        }
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addListener(new a());
        }
    }
}
