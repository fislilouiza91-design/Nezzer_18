package com.aliexpress.module.qrcode.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class TakePhotoView extends RemoteImageView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int C;
    public final int D;
    public Paint E;
    public boolean F;
    public float G;

    @Nullable
    public ValueAnimator H;

    public TakePhotoView(Context context) {
        super(context);
        int iA = com.aliexpress.service.utils.a.a(getContext(), 40.0f);
        this.C = iA;
        this.D = com.aliexpress.service.utils.a.a(getContext(), 80.0f);
        this.F = false;
        this.G = iA;
        c();
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "416221632")) {
            iSurgeon.surgeon$dispatch("416221632", new Object[]{this});
            return;
        }
        Paint paint = new Paint(1);
        this.E = paint;
        paint.setColor(-1);
        this.E.setAlpha(51);
        this.E.setStyle(Paint.Style.FILL);
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "170856396")) {
            iSurgeon.surgeon$dispatch("170856396", new Object[]{this});
            return;
        }
        if (this.F) {
            return;
        }
        this.G = this.C;
        this.E.setAlpha(51);
        this.F = true;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, SecExceptionCode.SEC_ERROR_SENSOR);
        this.H = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(2800L);
        this.H.setInterpolator(new LinearInterpolator());
        this.H.setRepeatMode(1);
        this.H.setRepeatCount(-1);
        this.H.addUpdateListener(new s(this));
        this.H.start();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-21210663")) {
            iSurgeon.surgeon$dispatch("-21210663", new Object[]{this, canvas});
        } else {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, this.G, this.E);
            super.draw(canvas);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1328890946")) {
            iSurgeon.surgeon$dispatch("-1328890946", new Object[]{this});
            return;
        }
        if (this.F) {
            this.F = false;
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.H.end();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "803285698")) {
            iSurgeon.surgeon$dispatch("803285698", new Object[]{this});
        } else {
            super.onAttachedToWindow();
            d();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2046109339")) {
            iSurgeon.surgeon$dispatch("-2046109339", new Object[]{this});
        } else {
            super.onDetachedFromWindow();
            e();
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1286879592")) {
            iSurgeon.surgeon$dispatch("1286879592", new Object[]{this});
        } else {
            super.onFinishTemporaryDetach();
            d();
        }
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1842291857")) {
            iSurgeon.surgeon$dispatch("-1842291857", new Object[]{this});
        } else {
            super.onStartTemporaryDetach();
            e();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-577872472")) {
            iSurgeon.surgeon$dispatch("-577872472", new Object[]{this, view, Integer.valueOf(i12)});
            return;
        }
        super.onVisibilityChanged(view, i12);
        if (i12 == 0) {
            d();
        } else {
            e();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760876060")) {
            iSurgeon.surgeon$dispatch("760876060", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        super.onWindowVisibilityChanged(i12);
        if (i12 == 0) {
            d();
        } else {
            e();
        }
    }

    public TakePhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int iA = com.aliexpress.service.utils.a.a(getContext(), 40.0f);
        this.C = iA;
        this.D = com.aliexpress.service.utils.a.a(getContext(), 80.0f);
        this.F = false;
        this.G = iA;
        c();
    }
}
