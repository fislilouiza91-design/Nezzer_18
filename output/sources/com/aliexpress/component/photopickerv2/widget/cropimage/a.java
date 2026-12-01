package com.aliexpress.component.photopickerv2.widget.cropimage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f26881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f26882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f26883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f26884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f26885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f26886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f26887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f26888h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ CropImageView f26889i;

    public a(CropImageView cropImageView, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        this.f26889i = cropImageView;
        this.f26881a = f12;
        this.f26882b = f13;
        this.f26883c = f14;
        this.f26884d = f15;
        this.f26885e = f16;
        this.f26886f = f17;
        this.f26887g = f18;
        this.f26888h = f19;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-722084268")) {
            iSurgeon.surgeon$dispatch("-722084268", new Object[]{this, valueAnimator});
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        CropImageView cropImageView = this.f26889i;
        RectF rectF = cropImageView.D;
        float f12 = this.f26881a;
        float f13 = this.f26882b;
        rectF.left = androidx.appcompat.graphics.drawable.a.a(f12, f13, fFloatValue, f13);
        RectF rectF2 = cropImageView.D;
        float f14 = this.f26883c;
        float f15 = this.f26884d;
        rectF2.top = androidx.appcompat.graphics.drawable.a.a(f14, f15, fFloatValue, f15);
        RectF rectF3 = cropImageView.D;
        float f16 = this.f26885e;
        float f17 = this.f26886f;
        rectF3.right = androidx.appcompat.graphics.drawable.a.a(f16, f17, fFloatValue, f17);
        RectF rectF4 = cropImageView.D;
        float f18 = this.f26887g;
        float f19 = this.f26888h;
        rectF4.bottom = androidx.appcompat.graphics.drawable.a.a(f18, f19, fFloatValue, f19);
        cropImageView.f26831c0 = fFloatValue < 1.0f;
        cropImageView.initBase();
        cropImageView.invalidate();
    }
}
