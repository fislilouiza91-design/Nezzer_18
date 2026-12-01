package com.alibaba.felin.core.wishbutton;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class DotsView extends View {
    public static final Property<DotsView, Float> DOTS_PROGRESS = new a(Float.class, "dotsProgress");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint[] f12453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12456j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f12457k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f12458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f12459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f12460n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f12461o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f12462p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f12463q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArgbEvaluator f12464r;

    public static class a extends Property<DotsView, Float> {
        @Override // android.util.Property
        public final Float get(DotsView dotsView) {
            return Float.valueOf(dotsView.getCurrentProgress());
        }

        @Override // android.util.Property
        public final void set(DotsView dotsView, Float f12) {
            dotsView.setCurrentProgress(f12.floatValue());
        }
    }

    public DotsView(Context context) {
        super(context);
        this.f12447a = -16121;
        this.f12448b = -26624;
        this.f12449c = -43230;
        this.f12450d = -769226;
        this.f12451e = 0;
        this.f12452f = 0;
        this.f12453g = new Paint[4];
        this.f12459m = 0.0f;
        this.f12460n = 0.0f;
        this.f12461o = 0.0f;
        this.f12462p = 0.0f;
        this.f12463q = 0.0f;
        this.f12464r = new ArgbEvaluator();
        a();
    }

    public final void a() {
        int i12 = 0;
        while (true) {
            Paint[] paintArr = this.f12453g;
            if (i12 >= paintArr.length) {
                return;
            }
            paintArr[i12] = new Paint();
            paintArr[i12].setStyle(Paint.Style.FILL);
            i12++;
        }
    }

    public float getCurrentProgress() {
        return this.f12459m;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint[] paintArr;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            paintArr = this.f12453g;
            if (i13 >= 12) {
                break;
            }
            double d12 = (((double) (i13 * 51)) * 3.141592653589793d) / 180.0d;
            canvas.drawCircle((int) ((Math.cos(d12) * ((double) this.f12460n)) + ((double) this.f12454h)), (int) ((Math.sin(d12) * ((double) this.f12460n)) + ((double) this.f12455i)), this.f12461o, paintArr[i13 % paintArr.length]);
            i13++;
        }
        while (i12 < 12) {
            double d13 = (((double) ((i12 * 51) - 10)) * 3.141592653589793d) / 180.0d;
            i12++;
            canvas.drawCircle((int) ((Math.cos(d13) * ((double) this.f12463q)) + ((double) this.f12454h)), (int) ((Math.sin(d13) * ((double) this.f12463q)) + ((double) this.f12455i)), this.f12462p, paintArr[i12 % paintArr.length]);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        int i14;
        super.onMeasure(i12, i13);
        int i15 = this.f12451e;
        if (i15 == 0 || (i14 = this.f12452f) == 0) {
            return;
        }
        setMeasuredDimension(i15, i14);
    }

    @Override // android.view.View
    public void onSizeChanged(int i12, int i13, int i14, int i15) {
        super.onSizeChanged(i12, i13, i14, i15);
        int i16 = i12 / 2;
        this.f12454h = i16;
        this.f12455i = i13 / 2;
        this.f12458l = 5.0f;
        float f12 = i16 - (5.0f * 2.0f);
        this.f12456j = f12;
        this.f12457k = f12 * 0.8f;
    }

    public void setColors(@ColorInt int i12, @ColorInt int i13) {
        this.f12447a = i12;
        this.f12448b = i13;
        this.f12449c = i12;
        this.f12450d = i13;
        invalidate();
    }

    public void setCurrentProgress(float f12) {
        this.f12459m = f12;
        if (f12 < 0.3f) {
            this.f12463q = (float) bl1.a.b(f12, 0.0d, 0.30000001192092896d, 0.0d, this.f12457k);
        } else {
            this.f12463q = this.f12457k;
        }
        double d12 = this.f12459m;
        if (d12 < 0.2d) {
            this.f12462p = this.f12458l;
        } else if (d12 < 0.5d) {
            double d13 = this.f12458l;
            this.f12462p = (float) bl1.a.b(d12, 0.20000000298023224d, 0.5d, d13, d13 * 0.3d);
        } else {
            this.f12462p = (float) bl1.a.b(d12, 0.5d, 1.0d, this.f12458l * 0.3f, 0.0d);
        }
        float f13 = this.f12459m;
        if (f13 < 0.3f) {
            this.f12460n = (float) bl1.a.b(f13, 0.0d, 0.30000001192092896d, 0.0d, this.f12456j * 0.8f);
        } else {
            float f14 = this.f12456j;
            this.f12460n = (float) bl1.a.b(f13, 0.30000001192092896d, 1.0d, 0.8f * f14, f14);
        }
        double d14 = this.f12459m;
        if (d14 < 0.7d) {
            this.f12461o = this.f12458l;
        } else {
            this.f12461o = (float) bl1.a.b(d14, 0.699999988079071d, 1.0d, this.f12458l, 0.0d);
        }
        float f15 = this.f12459m;
        ArgbEvaluator argbEvaluator = this.f12464r;
        Paint[] paintArr = this.f12453g;
        if (f15 < 0.5f) {
            float fB = (float) bl1.a.b(f15, 0.0d, 0.5d, 0.0d, 1.0d);
            paintArr[0].setColor(((Integer) argbEvaluator.evaluate(fB, Integer.valueOf(this.f12447a), Integer.valueOf(this.f12448b))).intValue());
            paintArr[1].setColor(((Integer) argbEvaluator.evaluate(fB, Integer.valueOf(this.f12448b), Integer.valueOf(this.f12449c))).intValue());
            paintArr[2].setColor(((Integer) argbEvaluator.evaluate(fB, Integer.valueOf(this.f12449c), Integer.valueOf(this.f12450d))).intValue());
            paintArr[3].setColor(((Integer) argbEvaluator.evaluate(fB, Integer.valueOf(this.f12450d), Integer.valueOf(this.f12447a))).intValue());
        } else {
            float fB2 = (float) bl1.a.b(f15, 0.5d, 1.0d, 0.0d, 1.0d);
            paintArr[0].setColor(((Integer) argbEvaluator.evaluate(fB2, Integer.valueOf(this.f12448b), Integer.valueOf(this.f12449c))).intValue());
            paintArr[1].setColor(((Integer) argbEvaluator.evaluate(fB2, Integer.valueOf(this.f12449c), Integer.valueOf(this.f12450d))).intValue());
            paintArr[2].setColor(((Integer) argbEvaluator.evaluate(fB2, Integer.valueOf(this.f12450d), Integer.valueOf(this.f12447a))).intValue());
            paintArr[3].setColor(((Integer) argbEvaluator.evaluate(fB2, Integer.valueOf(this.f12447a), Integer.valueOf(this.f12448b))).intValue());
        }
        int iB = (int) bl1.a.b((float) Math.min(Math.max(this.f12459m, 0.6000000238418579d), 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        paintArr[0].setAlpha(iB);
        paintArr[1].setAlpha(iB);
        paintArr[2].setAlpha(iB);
        paintArr[3].setAlpha(iB);
        postInvalidate();
    }

    public void setSize(int i12, int i13) {
        this.f12451e = i12;
        this.f12452f = i13;
        invalidate();
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12447a = -16121;
        this.f12448b = -26624;
        this.f12449c = -43230;
        this.f12450d = -769226;
        this.f12451e = 0;
        this.f12452f = 0;
        this.f12453g = new Paint[4];
        this.f12459m = 0.0f;
        this.f12460n = 0.0f;
        this.f12461o = 0.0f;
        this.f12462p = 0.0f;
        this.f12463q = 0.0f;
        this.f12464r = new ArgbEvaluator();
        a();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f12447a = -16121;
        this.f12448b = -26624;
        this.f12449c = -43230;
        this.f12450d = -769226;
        this.f12451e = 0;
        this.f12452f = 0;
        this.f12453g = new Paint[4];
        this.f12459m = 0.0f;
        this.f12460n = 0.0f;
        this.f12461o = 0.0f;
        this.f12462p = 0.0f;
        this.f12463q = 0.0f;
        this.f12464r = new ArgbEvaluator();
        a();
    }
}
