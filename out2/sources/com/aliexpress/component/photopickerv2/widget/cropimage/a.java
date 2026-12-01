package com.aliexpress.component.photopickerv2.widget.cropimage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float g;
    public final /* synthetic */ float h;
    public final /* synthetic */ CropImageView i;

    public a(CropImageView cropImageView, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.i = cropImageView;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722084268")) {
            iSurgeon.surgeon$dispatch("-722084268", new Object[]{this, valueAnimator});
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        CropImageView cropImageView = this.i;
        RectF rectF = cropImageView.D;
        float f = this.a;
        float f2 = this.b;
        rectF.left = androidx.appcompat.graphics.drawable.a.a(f, f2, fFloatValue, f2);
        RectF rectF2 = cropImageView.D;
        float f3 = this.c;
        float f4 = this.d;
        rectF2.top = androidx.appcompat.graphics.drawable.a.a(f3, f4, fFloatValue, f4);
        RectF rectF3 = cropImageView.D;
        float f5 = this.e;
        float f6 = this.f;
        rectF3.right = androidx.appcompat.graphics.drawable.a.a(f5, f6, fFloatValue, f6);
        RectF rectF4 = cropImageView.D;
        float f7 = this.g;
        float f8 = this.h;
        rectF4.bottom = androidx.appcompat.graphics.drawable.a.a(f7, f8, fFloatValue, f8);
        cropImageView.c0 = fFloatValue < 1.0f;
        cropImageView.initBase();
        cropImageView.invalidate();
    }
}
