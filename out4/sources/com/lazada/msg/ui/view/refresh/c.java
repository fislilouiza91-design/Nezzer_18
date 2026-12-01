package com.lazada.msg.ui.view.refresh;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends Animation {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MaterialProgressDrawable.c a;
    public final /* synthetic */ MaterialProgressDrawable b;

    public c(MaterialProgressDrawable materialProgressDrawable, MaterialProgressDrawable.c cVar) {
        this.b = materialProgressDrawable;
        this.a = cVar;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-312308406")) {
            iSurgeon.surgeon$dispatch("-312308406", new Object[]{this, Float.valueOf(f), transformation});
            return;
        }
        MaterialProgressDrawable.c cVar = this.a;
        float radians = (float) Math.toRadians(((double) cVar.i()) / (cVar.c() * 6.283185307179586d));
        float f2 = cVar.f();
        float fH = cVar.h();
        float fG = cVar.g();
        cVar.u((MaterialProgressDrawable.n.getInterpolation(f) * (0.8f - radians)) + f2);
        cVar.y((MaterialProgressDrawable.m.getInterpolation(f) * 0.8f) + fH);
        cVar.w((0.25f * f) + fG);
        MaterialProgressDrawable materialProgressDrawable = this.b;
        materialProgressDrawable.setRotation(((materialProgressDrawable.h / 5.0f) * 720.0f) + (f * 144.0f));
    }
}
