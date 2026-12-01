package com.lazada.msg.ui.view.refresh;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends Animation {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialProgressDrawable.c f48587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialProgressDrawable f48588b;

    public c(MaterialProgressDrawable materialProgressDrawable, MaterialProgressDrawable.c cVar) {
        this.f48588b = materialProgressDrawable;
        this.f48587a = cVar;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f12, Transformation transformation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-312308406")) {
            iSurgeon.surgeon$dispatch("-312308406", new Object[]{this, Float.valueOf(f12), transformation});
            return;
        }
        MaterialProgressDrawable.c cVar = this.f48587a;
        float radians = (float) Math.toRadians(((double) cVar.i()) / (cVar.c() * 6.283185307179586d));
        float f13 = cVar.f();
        float fH = cVar.h();
        float fG = cVar.g();
        cVar.u((MaterialProgressDrawable.f48512n.getInterpolation(f12) * (0.8f - radians)) + f13);
        cVar.y((MaterialProgressDrawable.f48511m.getInterpolation(f12) * 0.8f) + fH);
        cVar.w((0.25f * f12) + fG);
        MaterialProgressDrawable materialProgressDrawable = this.f48588b;
        materialProgressDrawable.setRotation(((materialProgressDrawable.f48521h / 5.0f) * 720.0f) + (f12 * 144.0f));
    }
}
