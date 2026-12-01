package com.etao.feimagesearch.ui.tab;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AdvLoadingView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ValueAnimator f42187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f42188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f42189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f42190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f42191e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearGradient f42192f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Matrix f42193g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f42194h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f42195i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f42196j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f42197k;
    RectF mf;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AdvLoadingView advLoadingView = AdvLoadingView.this;
            advLoadingView.f42188b = fFloatValue;
            advLoadingView.invalidate();
        }
    }

    public AdvLoadingView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            ValueAnimator valueAnimator = this.f42187a;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            ValueAnimator valueAnimator = this.f42187a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f42187a.cancel();
            }
            this.f42187a = null;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        try {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), CommonSearchBar.STROKE_ALPHA_OPAQUE, 31);
            this.mf.right = getWidth();
            this.mf.bottom = getHeight();
            RectF rectF = this.mf;
            int i12 = this.f42197k;
            canvas.drawRoundRect(rectF, i12, i12, this.f42191e);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f42190d);
            LinearGradient linearGradient = this.f42192f;
            Paint paint = this.f42189c;
            int i13 = this.f42194h;
            if (linearGradient == null) {
                this.f42192f = new LinearGradient(0.0f, 0.0f, i13 / 2, 0.0f, new int[]{this.f42196j, this.f42195i}, (float[]) null, Shader.TileMode.MIRROR);
                this.f42193g = new Matrix();
                paint.setShader(this.f42192f);
            }
            int width = (int) (this.f42188b * getWidth());
            Matrix matrix = this.f42193g;
            if (matrix != null) {
                matrix.setTranslate(width, 0.0f);
                this.f42192f.setLocalMatrix(this.f42193g);
            }
            canvas.drawRect(width, 0.0f, width + i13, getHeight(), paint);
            canvas.restore();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void updateColors(int i12, int i13) {
        this.f42196j = i12;
        this.f42195i = i13;
        Paint paint = this.f42190d;
        if (paint != null) {
            paint.setColor(i12);
        }
        this.f42192f = null;
        invalidate();
    }

    public AdvLoadingView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public AdvLoadingView(Context context, @Nullable AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.mf = new RectF();
        this.f42188b = 0.0f;
        this.f42194h = 200;
        this.f42195i = -16777216;
        this.f42196j = -16777216;
        this.f42197k = 0;
        setBackgroundColor(0);
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.K0);
            if (typedArrayObtainStyledAttributes != null) {
                this.f42196j = typedArrayObtainStyledAttributes.getColor(0, -16777216);
                this.f42197k = (int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
                this.f42194h = (int) typedArrayObtainStyledAttributes.getDimension(3, 100.0f);
                this.f42195i = typedArrayObtainStyledAttributes.getColor(2, -16777216);
                typedArrayObtainStyledAttributes.recycle();
            }
            Paint paint = new Paint(1);
            this.f42189c = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
            Paint paint2 = new Paint(1);
            this.f42190d = paint2;
            paint2.setColor(this.f42196j);
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            this.f42191e = new Paint(1);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-0.5f, 1.5f);
            this.f42187a = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
            this.f42187a.setRepeatCount(-1);
            this.f42187a.addUpdateListener(new a());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
