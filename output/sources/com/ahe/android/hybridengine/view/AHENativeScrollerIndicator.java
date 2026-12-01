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
    public final Paint f7559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f7562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f7563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7565g;

    public AHENativeScrollerIndicator(Context context) {
        super(context);
        this.f7560b = -2828066;
        this.f7561c = -37590;
        this.f7562d = new RectF();
        this.f7563e = new RectF();
        this.f7565g = true;
        Paint paint = new Paint();
        this.f7559a = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    public float getRadii() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1799293472") ? ((Float) iSurgeon.surgeon$dispatch("-1799293472", new Object[]{this})).floatValue() : this.f7564f;
    }

    public boolean isHorizontal() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1793796123") ? ((Boolean) iSurgeon.surgeon$dispatch("-1793796123", new Object[]{this})).booleanValue() : this.f7565g;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "217604729")) {
            iSurgeon.surgeon$dispatch("217604729", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        Paint paint = this.f7559a;
        paint.setColor(this.f7560b);
        RectF rectF = this.f7562d;
        float f12 = this.f7564f;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        paint.setColor(this.f7561c);
        RectF rectF2 = this.f7563e;
        float f13 = this.f7564f;
        canvas.drawRoundRect(rectF2, f13, f13, paint);
    }

    public void refreshScrollIndicator(double d12, double d13, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-128738200")) {
            iSurgeon.surgeon$dispatch("-128738200", new Object[]{this, Double.valueOf(d12), Double.valueOf(d13), Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        double dMax = Math.max(Math.min(d12, 1.0d), 0.0d);
        int iMax = (int) (((double) i12) * Math.max(Math.min(d13, 1.0d), 0.0d));
        int i14 = (int) (((double) (i12 - iMax)) * dMax);
        float f12 = i14;
        float f13 = i14 + iMax;
        float f14 = i13;
        this.f7563e.set(f12, 0.0f, f13, f14);
        this.f7562d.set(0.0f, 0.0f, i12, f14);
        invalidate();
    }

    public void setHorizontal(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1785886017")) {
            iSurgeon.surgeon$dispatch("-1785886017", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f7565g = z12;
        }
    }

    public void setRadii(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1605496900")) {
            iSurgeon.surgeon$dispatch("1605496900", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f7564f = f12;
        }
    }

    public void setScrollBarThumbColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2091219099")) {
            iSurgeon.surgeon$dispatch("-2091219099", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7561c = i12;
        }
    }

    public void setScrollBarTrackColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "4053904")) {
            iSurgeon.surgeon$dispatch("4053904", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f7560b = i12;
        }
    }
}
