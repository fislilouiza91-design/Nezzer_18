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
import com.aliexpress.app.d;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AdvLoadingView extends View {
    public ValueAnimator a;
    public float b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public LinearGradient f;
    public Matrix g;
    public final int h;
    public int i;
    public int j;
    public final int k;
    RectF mf;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AdvLoadingView advLoadingView = AdvLoadingView.this;
            advLoadingView.b = fFloatValue;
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
            ValueAnimator valueAnimator = this.a;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            ValueAnimator valueAnimator = this.a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.a.cancel();
            }
            this.a = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        try {
            canvas.saveLayerAlpha(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, getWidth(), getHeight(), 255, 31);
            this.mf.right = getWidth();
            this.mf.bottom = getHeight();
            RectF rectF = this.mf;
            int i = this.k;
            canvas.drawRoundRect(rectF, i, i, this.e);
            canvas.drawRect(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, getWidth(), getHeight(), this.d);
            LinearGradient linearGradient = this.f;
            Paint paint = this.c;
            int i2 = this.h;
            if (linearGradient == null) {
                this.f = new LinearGradient(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, i2 / 2, BitmapDescriptorFactory.HUE_RED, new int[]{this.j, this.i}, (float[]) null, Shader.TileMode.MIRROR);
                this.g = new Matrix();
                paint.setShader(this.f);
            }
            int width = (int) (this.b * getWidth());
            Matrix matrix = this.g;
            if (matrix != null) {
                matrix.setTranslate(width, BitmapDescriptorFactory.HUE_RED);
                this.f.setLocalMatrix(this.g);
            }
            canvas.drawRect(width, BitmapDescriptorFactory.HUE_RED, width + i2, getHeight(), paint);
            canvas.restore();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void updateColors(int i, int i2) {
        this.j = i;
        this.i = i2;
        Paint paint = this.d;
        if (paint != null) {
            paint.setColor(i);
        }
        this.f = null;
        invalidate();
    }

    public AdvLoadingView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public AdvLoadingView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mf = new RectF();
        this.b = BitmapDescriptorFactory.HUE_RED;
        this.h = 200;
        this.i = -16777216;
        this.j = -16777216;
        this.k = 0;
        setBackgroundColor(0);
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.K0);
            if (typedArrayObtainStyledAttributes != null) {
                this.j = typedArrayObtainStyledAttributes.getColor(0, -16777216);
                this.k = (int) typedArrayObtainStyledAttributes.getDimension(1, BitmapDescriptorFactory.HUE_RED);
                this.h = (int) typedArrayObtainStyledAttributes.getDimension(3, 100.0f);
                this.i = typedArrayObtainStyledAttributes.getColor(2, -16777216);
                typedArrayObtainStyledAttributes.recycle();
            }
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
            Paint paint2 = new Paint(1);
            this.d = paint2;
            paint2.setColor(this.j);
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            this.e = new Paint(1);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-0.5f, 1.5f);
            this.a = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(3000L);
            this.a.setRepeatCount(-1);
            this.a.addUpdateListener(new a());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
