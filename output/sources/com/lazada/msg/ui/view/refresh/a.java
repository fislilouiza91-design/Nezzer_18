package com.lazada.msg.ui.view.refresh;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends Animation {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialProgressDrawable.c f48584a;

    public a(MaterialProgressDrawable.c cVar) {
        this.f48584a = cVar;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f12, Transformation transformation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1373871432")) {
            iSurgeon.surgeon$dispatch("1373871432", new Object[]{this, Float.valueOf(f12), transformation});
            return;
        }
        MaterialProgressDrawable.c cVar = this.f48584a;
        float fFloor = (float) (Math.floor(cVar.g() / 0.8f) + 1.0d);
        cVar.y(((cVar.f() - cVar.h()) * f12) + cVar.h());
        cVar.w(((fFloor - cVar.g()) * f12) + cVar.g());
        cVar.o(1.0f - f12);
    }
}
