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
    public int f10326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArgbEvaluator f10328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f10329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f10330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f10331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Canvas f10332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10335j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10336k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10337l;

    public static class a extends Property<CircleView, Float> {
        @Override // android.util.Property
        public final Float get(CircleView circleView) {
            return Float.valueOf(circleView.getInnerCircleRadiusProgress());
        }

        @Override // android.util.Property
        public final void set(CircleView circleView, Float f10) {
            circleView.setInnerCircleRadiusProgress(f10.floatValue());
        }
    }

    public static class b extends Property<CircleView, Float> {
        @Override // android.util.Property
        public final Float get(CircleView circleView) {
            return Float.valueOf(circleView.getOuterCircleRadiusProgress());
        }

        @Override // android.util.Property
        public final void set(CircleView circleView, Float f10) {
            circleView.setOuterCircleRadiusProgress(f10.floatValue());
        }
    }

    public CircleView(Context context) {
        super(context);
        this.f10326a = -43230;
        this.f10327b = -16121;
        this.f10328c = new ArgbEvaluator();
        this.f10329d = new Paint();
        this.f10330e = new Paint();
        this.f10333h = 0.0f;
        this.f10334i = 0.0f;
        this.f10335j = 0;
        this.f10336k = 0;
        a();
    }

    public final void a() {
        this.f10329d.setStyle(Paint.Style.FILL);
        this.f10330e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public float getInnerCircleRadiusProgress() {
        return this.f10334i;
    }

    public float getOuterCircleRadiusProgress() {
        return this.f10333h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f10332g.drawColor(AHEWidgetNode.MEASURED_SIZE_MASK, PorterDuff.Mode.CLEAR);
        this.f10332g.drawCircle(getWidth() / 2, getHeight() / 2, this.f10333h * this.f10337l, this.f10329d);
        this.f10332g.drawCircle(getWidth() / 2, getHeight() / 2, this.f10334i * this.f10337l, this.f10330e);
        canvas.drawBitmap(this.f10331f, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        super.onMeasure(i10, i11);
        int i13 = this.f10335j;
        if (i13 == 0 || (i12 = this.f10336k) == 0) {
            return;
        }
        setMeasuredDimension(i13, i12);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f10337l = i10 / 2;
        this.f10331f = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.f10332g = new Canvas(this.f10331f);
    }

    public void setEndColor(@ColorInt int i10) {
        this.f10327b = i10;
        invalidate();
    }

    public void setInnerCircleRadiusProgress(float f10) {
        this.f10334i = f10;
        postInvalidate();
    }

    public void setOuterCircleRadiusProgress(float f10) {
        this.f10333h = f10;
        this.f10329d.setColor(((Integer) this.f10328c.evaluate((float) bl1.a.b((float) Math.min(Math.max(f10, 0.5d), 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.f10326a), Integer.valueOf(this.f10327b))).intValue());
        postInvalidate();
    }

    public void setSize(int i10, int i11) {
        this.f10335j = i10;
        this.f10336k = i11;
        invalidate();
    }

    public void setStartColor(@ColorInt int i10) {
        this.f10326a = i10;
        invalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10326a = -43230;
        this.f10327b = -16121;
        this.f10328c = new ArgbEvaluator();
        this.f10329d = new Paint();
        this.f10330e = new Paint();
        this.f10333h = 0.0f;
        this.f10334i = 0.0f;
        this.f10335j = 0;
        this.f10336k = 0;
        a();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10326a = -43230;
        this.f10327b = -16121;
        this.f10328c = new ArgbEvaluator();
        this.f10329d = new Paint();
        this.f10330e = new Paint();
        this.f10333h = 0.0f;
        this.f10334i = 0.0f;
        this.f10335j = 0;
        this.f10336k = 0;
        a();
    }
}
