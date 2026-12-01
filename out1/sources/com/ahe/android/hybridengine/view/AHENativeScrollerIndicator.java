package com.ahe.android.hybridengine.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHENativeScrollerIndicator extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f5456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f5459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f5460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f5461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5462g;

    public AHENativeScrollerIndicator(Context context) {
        super(context);
        this.f5457b = -2828066;
        this.f5458c = -37590;
        this.f5459d = new RectF();
        this.f5460e = new RectF();
        this.f5462g = true;
        Paint paint = new Paint();
        this.f5456a = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    public float getRadii() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1799293472") ? ((Float) iSurgeon.surgeon$dispatch("-1799293472", new Object[]{this})).floatValue() : this.f5461f;
    }

    public boolean isHorizontal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1793796123") ? ((Boolean) iSurgeon.surgeon$dispatch("-1793796123", new Object[]{this})).booleanValue() : this.f5462g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "217604729")) {
            iSurgeon.surgeon$dispatch("217604729", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        Paint paint = this.f5456a;
        paint.setColor(this.f5457b);
        RectF rectF = this.f5459d;
        float f10 = this.f5461f;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        paint.setColor(this.f5458c);
        RectF rectF2 = this.f5460e;
        float f11 = this.f5461f;
        canvas.drawRoundRect(rectF2, f11, f11, paint);
    }

    public void refreshScrollIndicator(double d10, double d11, int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-128738200")) {
            iSurgeon.surgeon$dispatch("-128738200", new Object[]{this, Double.valueOf(d10), Double.valueOf(d11), Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        double dMax = Math.max(Math.min(d10, 1.0d), 0.0d);
        int iMax = (int) (((double) i10) * Math.max(Math.min(d11, 1.0d), 0.0d));
        int i12 = (int) (((double) (i10 - iMax)) * dMax);
        float f10 = i12;
        float f11 = i12 + iMax;
        float f12 = i11;
        this.f5460e.set(f10, 0.0f, f11, f12);
        this.f5459d.set(0.0f, 0.0f, i10, f12);
        invalidate();
    }

    public void setHorizontal(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785886017")) {
            iSurgeon.surgeon$dispatch("-1785886017", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f5462g = z10;
        }
    }

    public void setRadii(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605496900")) {
            iSurgeon.surgeon$dispatch("1605496900", new Object[]{this, Float.valueOf(f10)});
        } else {
            this.f5461f = f10;
        }
    }

    public void setScrollBarThumbColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2091219099")) {
            iSurgeon.surgeon$dispatch("-2091219099", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5458c = i10;
        }
    }

    public void setScrollBarTrackColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4053904")) {
            iSurgeon.surgeon$dispatch("4053904", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5457b = i10;
        }
    }
}
