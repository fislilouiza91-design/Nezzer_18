package com.ahe.android.hybridengine.widget.recycler.refresh;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CustomProgressBar extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f5950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f5953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f5956g;
    float preDistance;

    public CustomProgressBar(Context context) {
        this(context, null);
    }

    public void changeProgressBarState(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5416957")) {
            iSurgeon.surgeon$dispatch("-5416957", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        if (i10 < 0) {
            this.f5952c = 260.0f;
            this.f5953d = 0.0f;
            invalidate();
            return;
        }
        float f10 = i10;
        float f11 = ((f10 - this.preDistance) / this.f5954e) * 340.0f;
        float f12 = this.f5952c - f11;
        this.f5952c = f12;
        this.f5953d += f11;
        if (f12 < -80.0f) {
            b5.a.i("CustomProgressBar", "不在距离范围之内");
            this.f5952c = -80.0f;
            this.f5953d = 340.0f;
            float f13 = this.preDistance;
            int i11 = this.f5954e;
            if (f13 == i11) {
                return;
            } else {
                this.preDistance = i11;
            }
        } else {
            b5.a.i("CustomProgressBar", "在距离中");
            this.preDistance = f10;
        }
        invalidate();
    }

    public void isInitShow(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1286444784")) {
            iSurgeon.surgeon$dispatch("1286444784", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f5955f = z10;
        if (z10) {
            this.f5953d = 340.0f;
            this.f5952c = -80.0f;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192790733")) {
            iSurgeon.surgeon$dispatch("192790733", new Object[]{this, canvas});
            return;
        }
        this.f5956g.set(3.0f, 3.0f, getWidth() - 3.0f, getHeight() - 3.0f);
        canvas.drawArc(this.f5956g, this.f5952c, this.f5953d, false, this.f5950a);
        if (this.f5951b) {
            this.f5952c += 10.0f;
            invalidate();
        }
    }

    public void setPaintColor(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716340507")) {
            iSurgeon.surgeon$dispatch("1716340507", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        Paint paint = this.f5950a;
        if (paint != null) {
            paint.setColor(i10);
        }
    }

    public void setPullDownDistance(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188184466")) {
            iSurgeon.surgeon$dispatch("1188184466", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.f5954e = i10;
        }
    }

    public void startLoadingAnimaton() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-678142178")) {
            iSurgeon.surgeon$dispatch("-678142178", new Object[]{this});
            return;
        }
        this.f5953d = 340.0f;
        this.f5952c = -80.0f;
        this.f5951b = true;
        invalidate();
    }

    public void stopLoadingAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-441486927")) {
            iSurgeon.surgeon$dispatch("-441486927", new Object[]{this});
            return;
        }
        this.f5951b = false;
        this.preDistance = 0.0f;
        if (this.f5955f) {
            this.f5953d = 340.0f;
            this.f5952c = -80.0f;
        } else {
            this.f5952c = 260.0f;
            this.f5953d = 0.0f;
        }
        invalidate();
    }

    public CustomProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5951b = false;
        this.f5952c = 260.0f;
        this.f5953d = 0.0f;
        this.f5955f = false;
        this.preDistance = 0.0f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1993396395")) {
            iSurgeon.surgeon$dispatch("1993396395", new Object[]{this});
            return;
        }
        Paint paint = new Paint();
        this.f5950a = paint;
        paint.setColor(-6710887);
        this.f5950a.setAntiAlias(true);
        this.f5950a.setFlags(1);
        this.f5950a.setStyle(Paint.Style.STROKE);
        this.f5950a.setStrokeWidth(3.0f);
        this.f5956g = new RectF();
    }
}
