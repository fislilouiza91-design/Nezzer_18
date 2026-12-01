package com.lazada.msg.ui.view.refresh;

import android.view.animation.Animation;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Animation.AnimationListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialProgressDrawable.c f48585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MaterialProgressDrawable f48586b;

    public b(MaterialProgressDrawable materialProgressDrawable, MaterialProgressDrawable.c cVar) {
        this.f48586b = materialProgressDrawable;
        this.f48585a = cVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-942907625")) {
            iSurgeon.surgeon$dispatch("-942907625", new Object[]{this, animation});
            return;
        }
        MaterialProgressDrawable materialProgressDrawable = this.f48586b;
        if (materialProgressDrawable.f48514a) {
            return;
        }
        MaterialProgressDrawable.c cVar = this.f48585a;
        cVar.j();
        cVar.A();
        cVar.x(false);
        materialProgressDrawable.f48519f.startAnimation(materialProgressDrawable.f48520g);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587546883")) {
            iSurgeon.surgeon$dispatch("-1587546883", new Object[]{this, animation});
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1400928080")) {
            iSurgeon.surgeon$dispatch("-1400928080", new Object[]{this, animation});
        }
    }
}
