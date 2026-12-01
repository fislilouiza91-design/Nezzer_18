package com.aliexpress.module.home.homev3.dx;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class IndicatorView extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f31339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f31341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f31342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f31343e;

    public IndicatorView(Context context) {
        super(context);
        this.f31340b = -37590;
        this.f31341c = new RectF();
        this.f31342d = new RectF();
        Paint paint = new Paint();
        this.f31339a = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    private float getRadius() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-581186338") ? ((Float) iSurgeon.surgeon$dispatch("-581186338", new Object[]{this})).floatValue() : this.f31343e;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-80537580")) {
            iSurgeon.surgeon$dispatch("-80537580", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        float radius = getRadius();
        Paint paint = this.f31339a;
        paint.setColor(Color.parseColor("#E6E6E6"));
        canvas.drawRoundRect(this.f31341c, radius, radius, paint);
        paint.setColor(this.f31340b);
        canvas.drawRoundRect(this.f31342d, radius, radius, paint);
    }

    public void refreshScrollIndicator(int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1735213709")) {
            iSurgeon.surgeon$dispatch("1735213709", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)});
            return;
        }
        float f12 = i15;
        this.f31341c.set(0.0f, 0.0f, i14, f12);
        boolean zP = com.aliexpress.service.utils.a.p(com.aidc.immortal.a.f8351a);
        RectF rectF = this.f31342d;
        if (zP) {
            rectF.set(i14 - i13, 0.0f, i14 - i12, f12);
        } else {
            rectF.set(i12, 0.0f, i13, f12);
        }
        invalidate();
    }

    public void setRadius(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-62749026")) {
            iSurgeon.surgeon$dispatch("-62749026", new Object[]{this, Float.valueOf(f12)});
        } else {
            this.f31343e = f12;
        }
    }

    public void setScrollBarThumbColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-274331648")) {
            iSurgeon.surgeon$dispatch("-274331648", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f31340b = i12;
        }
    }
}
