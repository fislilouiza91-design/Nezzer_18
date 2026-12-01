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
    public int f10338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint[] f10344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10346i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10347j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10348k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10349l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f10350m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f10351n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10352o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f10353p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f10354q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArgbEvaluator f10355r;

    public static class a extends Property<DotsView, Float> {
        @Override // android.util.Property
        public final Float get(DotsView dotsView) {
            return Float.valueOf(dotsView.getCurrentProgress());
        }

        @Override // android.util.Property
        public final void set(DotsView dotsView, Float f10) {
            dotsView.setCurrentProgress(f10.floatValue());
        }
    }

    public DotsView(Context context) {
        super(context);
        this.f10338a = -16121;
        this.f10339b = -26624;
        this.f10340c = -43230;
        this.f10341d = -769226;
        this.f10342e = 0;
        this.f10343f = 0;
        this.f10344g = new Paint[4];
        this.f10350m = 0.0f;
        this.f10351n = 0.0f;
        this.f10352o = 0.0f;
        this.f10353p = 0.0f;
        this.f10354q = 0.0f;
        this.f10355r = new ArgbEvaluator();
        a();
    }

    public final void a() {
        int i10 = 0;
        while (true) {
            Paint[] paintArr = this.f10344g;
            if (i10 >= paintArr.length) {
                return;
            }
            paintArr[i10] = new Paint();
            paintArr[i10].setStyle(Paint.Style.FILL);
            i10++;
        }
    }

    public float getCurrentProgress() {
        return this.f10350m;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint[] paintArr;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            paintArr = this.f10344g;
            if (i11 >= 12) {
                break;
            }
            double d10 = (((double) (i11 * 51)) * 3.141592653589793d) / 180.0d;
            canvas.drawCircle((int) ((Math.cos(d10) * ((double) this.f10351n)) + ((double) this.f10345h)), (int) ((Math.sin(d10) * ((double) this.f10351n)) + ((double) this.f10346i)), this.f10352o, paintArr[i11 % paintArr.length]);
            i11++;
        }
        while (i10 < 12) {
            double d11 = (((double) ((i10 * 51) - 10)) * 3.141592653589793d) / 180.0d;
            i10++;
            canvas.drawCircle((int) ((Math.cos(d11) * ((double) this.f10354q)) + ((double) this.f10345h)), (int) ((Math.sin(d11) * ((double) this.f10354q)) + ((double) this.f10346i)), this.f10353p, paintArr[i10 % paintArr.length]);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        super.onMeasure(i10, i11);
        int i13 = this.f10342e;
        if (i13 == 0 || (i12 = this.f10343f) == 0) {
            return;
        }
        setMeasuredDimension(i13, i12);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        int i14 = i10 / 2;
        this.f10345h = i14;
        this.f10346i = i11 / 2;
        this.f10349l = 5.0f;
        float f10 = i14 - (5.0f * 2.0f);
        this.f10347j = f10;
        this.f10348k = f10 * 0.8f;
    }

    public void setColors(@ColorInt int i10, @ColorInt int i11) {
        this.f10338a = i10;
        this.f10339b = i11;
        this.f10340c = i10;
        this.f10341d = i11;
        invalidate();
    }

    public void setCurrentProgress(float f10) {
        this.f10350m = f10;
        if (f10 < 0.3f) {
            this.f10354q = (float) bl1.a.b(f10, 0.0d, 0.30000001192092896d, 0.0d, this.f10348k);
        } else {
            this.f10354q = this.f10348k;
        }
        double d10 = this.f10350m;
        if (d10 < 0.2d) {
            this.f10353p = this.f10349l;
        } else if (d10 < 0.5d) {
            double d11 = this.f10349l;
            this.f10353p = (float) bl1.a.b(d10, 0.20000000298023224d, 0.5d, d11, d11 * 0.3d);
        } else {
            this.f10353p = (float) bl1.a.b(d10, 0.5d, 1.0d, this.f10349l * 0.3f, 0.0d);
        }
        float f11 = this.f10350m;
        if (f11 < 0.3f) {
            this.f10351n = (float) bl1.a.b(f11, 0.0d, 0.30000001192092896d, 0.0d, this.f10347j * 0.8f);
        } else {
            float f12 = this.f10347j;
            this.f10351n = (float) bl1.a.b(f11, 0.30000001192092896d, 1.0d, 0.8f * f12, f12);
        }
        double d12 = this.f10350m;
        if (d12 < 0.7d) {
            this.f10352o = this.f10349l;
        } else {
            this.f10352o = (float) bl1.a.b(d12, 0.699999988079071d, 1.0d, this.f10349l, 0.0d);
        }
        float f13 = this.f10350m;
        ArgbEvaluator argbEvaluator = this.f10355r;
        Paint[] paintArr = this.f10344g;
        if (f13 < 0.5f) {
            float fB = (float) bl1.a.b(f13, 0.0d, 0.5d, 0.0d, 1.0d);
            paintArr[0].setColor(((Integer) argbEvaluator.evaluate(fB, Integer.valueOf(this.f10338a), Integer.valueOf(this.f10339b))).intValue());
            paintArr[1].setColor(((Integer) argbEvaluator.evaluate(fB, Integer.valueOf(this.f10339b), Integer.valueOf(this.f10340c))).intValue());
            paintArr[2].setColor(((Integer) argbEvaluator.evaluate(fB, Integer.valueOf(this.f10340c), Integer.valueOf(this.f10341d))).intValue());
            paintArr[3].setColor(((Integer) argbEvaluator.evaluate(fB, Integer.valueOf(this.f10341d), Integer.valueOf(this.f10338a))).intValue());
        } else {
            float fB2 = (float) bl1.a.b(f13, 0.5d, 1.0d, 0.0d, 1.0d);
            paintArr[0].setColor(((Integer) argbEvaluator.evaluate(fB2, Integer.valueOf(this.f10339b), Integer.valueOf(this.f10340c))).intValue());
            paintArr[1].setColor(((Integer) argbEvaluator.evaluate(fB2, Integer.valueOf(this.f10340c), Integer.valueOf(this.f10341d))).intValue());
            paintArr[2].setColor(((Integer) argbEvaluator.evaluate(fB2, Integer.valueOf(this.f10341d), Integer.valueOf(this.f10338a))).intValue());
            paintArr[3].setColor(((Integer) argbEvaluator.evaluate(fB2, Integer.valueOf(this.f10338a), Integer.valueOf(this.f10339b))).intValue());
        }
        int iB = (int) bl1.a.b((float) Math.min(Math.max(this.f10350m, 0.6000000238418579d), 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        paintArr[0].setAlpha(iB);
        paintArr[1].setAlpha(iB);
        paintArr[2].setAlpha(iB);
        paintArr[3].setAlpha(iB);
        postInvalidate();
    }

    public void setSize(int i10, int i11) {
        this.f10342e = i10;
        this.f10343f = i11;
        invalidate();
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10338a = -16121;
        this.f10339b = -26624;
        this.f10340c = -43230;
        this.f10341d = -769226;
        this.f10342e = 0;
        this.f10343f = 0;
        this.f10344g = new Paint[4];
        this.f10350m = 0.0f;
        this.f10351n = 0.0f;
        this.f10352o = 0.0f;
        this.f10353p = 0.0f;
        this.f10354q = 0.0f;
        this.f10355r = new ArgbEvaluator();
        a();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f10338a = -16121;
        this.f10339b = -26624;
        this.f10340c = -43230;
        this.f10341d = -769226;
        this.f10342e = 0;
        this.f10343f = 0;
        this.f10344g = new Paint[4];
        this.f10350m = 0.0f;
        this.f10351n = 0.0f;
        this.f10352o = 0.0f;
        this.f10353p = 0.0f;
        this.f10354q = 0.0f;
        this.f10355r = new ArgbEvaluator();
        a();
    }
}
