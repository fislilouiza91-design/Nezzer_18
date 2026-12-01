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
    public final Paint f8053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f8059g;
    float preDistance;

    public CustomProgressBar(Context context) {
        this(context, null);
    }

    public void changeProgressBarState(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5416957")) {
            iSurgeon.surgeon$dispatch("-5416957", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (i12 < 0) {
            this.f8055c = 260.0f;
            this.f8056d = 0.0f;
            invalidate();
            return;
        }
        float f12 = i12;
        float f13 = ((f12 - this.preDistance) / this.f8057e) * 340.0f;
        float f14 = this.f8055c - f13;
        this.f8055c = f14;
        this.f8056d += f13;
        if (f14 < -80.0f) {
            b5.a.i("CustomProgressBar", "不在距离范围之内");
            this.f8055c = -80.0f;
            this.f8056d = 340.0f;
            float f15 = this.preDistance;
            int i13 = this.f8057e;
            if (f15 == i13) {
                return;
            } else {
                this.preDistance = i13;
            }
        } else {
            b5.a.i("CustomProgressBar", "在距离中");
            this.preDistance = f12;
        }
        invalidate();
    }

    public void isInitShow(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1286444784")) {
            iSurgeon.surgeon$dispatch("1286444784", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        this.f8058f = z12;
        if (z12) {
            this.f8056d = 340.0f;
            this.f8055c = -80.0f;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192790733")) {
            iSurgeon.surgeon$dispatch("192790733", new Object[]{this, canvas});
            return;
        }
        this.f8059g.set(3.0f, 3.0f, getWidth() - 3.0f, getHeight() - 3.0f);
        canvas.drawArc(this.f8059g, this.f8055c, this.f8056d, false, this.f8053a);
        if (this.f8054b) {
            this.f8055c += 10.0f;
            invalidate();
        }
    }

    public void setPaintColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716340507")) {
            iSurgeon.surgeon$dispatch("1716340507", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        Paint paint = this.f8053a;
        if (paint != null) {
            paint.setColor(i12);
        }
    }

    public void setPullDownDistance(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1188184466")) {
            iSurgeon.surgeon$dispatch("1188184466", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f8057e = i12;
        }
    }

    public void startLoadingAnimaton() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-678142178")) {
            iSurgeon.surgeon$dispatch("-678142178", new Object[]{this});
            return;
        }
        this.f8056d = 340.0f;
        this.f8055c = -80.0f;
        this.f8054b = true;
        invalidate();
    }

    public void stopLoadingAnimation() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-441486927")) {
            iSurgeon.surgeon$dispatch("-441486927", new Object[]{this});
            return;
        }
        this.f8054b = false;
        this.preDistance = 0.0f;
        if (this.f8058f) {
            this.f8056d = 340.0f;
            this.f8055c = -80.0f;
        } else {
            this.f8055c = 260.0f;
            this.f8056d = 0.0f;
        }
        invalidate();
    }

    public CustomProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomProgressBar(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f8054b = false;
        this.f8055c = 260.0f;
        this.f8056d = 0.0f;
        this.f8058f = false;
        this.preDistance = 0.0f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1993396395")) {
            iSurgeon.surgeon$dispatch("1993396395", new Object[]{this});
            return;
        }
        Paint paint = new Paint();
        this.f8053a = paint;
        paint.setColor(-6710887);
        this.f8053a.setAntiAlias(true);
        this.f8053a.setFlags(1);
        this.f8053a.setStyle(Paint.Style.STROKE);
        this.f8053a.setStrokeWidth(3.0f);
        this.f8059g = new RectF();
    }
}
