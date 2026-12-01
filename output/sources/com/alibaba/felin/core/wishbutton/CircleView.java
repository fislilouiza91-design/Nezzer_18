package com.alibaba.felin.core.wishbutton;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import androidx.annotation.ColorInt;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CircleView extends View {
    public static final Property<CircleView, Float> INNER_CIRCLE_RADIUS_PROGRESS = new a(Float.class, "innerCircleRadiusProgress");
    public static final Property<CircleView, Float> OUTER_CIRCLE_RADIUS_PROGRESS = new b(Float.class, "outerCircleRadiusProgress");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArgbEvaluator f12437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f12438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f12439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f12440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Canvas f12441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12443i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12444j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12445k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12446l;

    public static class a extends Property<CircleView, Float> {
        @Override // android.util.Property
        public final Float get(CircleView circleView) {
            return Float.valueOf(circleView.getInnerCircleRadiusProgress());
        }

        @Override // android.util.Property
        public final void set(CircleView circleView, Float f12) {
            circleView.setInnerCircleRadiusProgress(f12.floatValue());
        }
    }

    public static class b extends Property<CircleView, Float> {
        @Override // android.util.Property
        public final Float get(CircleView circleView) {
            return Float.valueOf(circleView.getOuterCircleRadiusProgress());
        }

        @Override // android.util.Property
        public final void set(CircleView circleView, Float f12) {
            circleView.setOuterCircleRadiusProgress(f12.floatValue());
        }
    }

    public CircleView(Context context) {
        super(context);
        this.f12435a = -43230;
        this.f12436b = -16121;
        this.f12437c = new ArgbEvaluator();
        this.f12438d = new Paint();
        this.f12439e = new Paint();
        this.f12442h = 0.0f;
        this.f12443i = 0.0f;
        this.f12444j = 0;
        this.f12445k = 0;
        a();
    }

    public final void a() {
        this.f12438d.setStyle(Paint.Style.FILL);
        this.f12439e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public float getInnerCircleRadiusProgress() {
        return this.f12443i;
    }

    public float getOuterCircleRadiusProgress() {
        return this.f12442h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f12441g.drawColor(AHEWidgetNode.MEASURED_SIZE_MASK, PorterDuff.Mode.CLEAR);
        this.f12441g.drawCircle(getWidth() / 2, getHeight() / 2, this.f12442h * this.f12446l, this.f12438d);
        this.f12441g.drawCircle(getWidth() / 2, getHeight() / 2, this.f12443i * this.f12446l, this.f12439e);
        canvas.drawBitmap(this.f12440f, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        int i14;
        super.onMeasure(i12, i13);
        int i15 = this.f12444j;
        if (i15 == 0 || (i14 = this.f12445k) == 0) {
            return;
        }
        setMeasuredDimension(i15, i14);
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        this.f12446l = i12 / 2;
        this.f12440f = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.f12441g = new Canvas(this.f12440f);
    }

    public void setEndColor(@ColorInt int i12) {
        this.f12436b = i12;
        invalidate();
    }

    public void setInnerCircleRadiusProgress(float f12) {
        this.f12443i = f12;
        postInvalidate();
    }

    public void setOuterCircleRadiusProgress(float f12) {
        this.f12442h = f12;
        this.f12438d.setColor(((Integer) this.f12437c.evaluate((float) bl1.a.b((float) Math.min(Math.max(f12, 0.5d), 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.f12435a), Integer.valueOf(this.f12436b))).intValue());
        postInvalidate();
    }

    public void setSize(int i12, int i13) {
        this.f12444j = i12;
        this.f12445k = i13;
        invalidate();
    }

    public void setStartColor(@ColorInt int i12) {
        this.f12435a = i12;
        invalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12435a = -43230;
        this.f12436b = -16121;
        this.f12437c = new ArgbEvaluator();
        this.f12438d = new Paint();
        this.f12439e = new Paint();
        this.f12442h = 0.0f;
        this.f12443i = 0.0f;
        this.f12444j = 0;
        this.f12445k = 0;
        a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12435a = -43230;
        this.f12436b = -16121;
        this.f12437c = new ArgbEvaluator();
        this.f12438d = new Paint();
        this.f12439e = new Paint();
        this.f12442h = 0.0f;
        this.f12443i = 0.0f;
        this.f12444j = 0;
        this.f12445k = 0;
        a();
    }
}
