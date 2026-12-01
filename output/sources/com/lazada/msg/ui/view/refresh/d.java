package com.lazada.msg.ui.view.refresh;

import android.view.animation.Animation;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Animation.AnimationListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialProgressDrawable.c f48589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialProgressDrawable f48590b;

    public d(MaterialProgressDrawable materialProgressDrawable, MaterialProgressDrawable.c cVar) {
        this.f48590b = materialProgressDrawable;
        this.f48589a = cVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66888619")) {
            iSurgeon.surgeon$dispatch("-66888619", new Object[]{this, animation});
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-326629633")) {
            iSurgeon.surgeon$dispatch("-326629633", new Object[]{this, animation});
            return;
        }
        MaterialProgressDrawable.c cVar = this.f48589a;
        cVar.A();
        cVar.j();
        cVar.y(cVar.d());
        MaterialProgressDrawable materialProgressDrawable = this.f48590b;
        materialProgressDrawable.f48521h = (materialProgressDrawable.f48521h + 1.0f) % 5.0f;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360253330")) {
            iSurgeon.surgeon$dispatch("-1360253330", new Object[]{this, animation});
        } else {
            this.f48590b.f48521h = 0.0f;
        }
    }
}
