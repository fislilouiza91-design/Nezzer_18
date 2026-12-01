package com.lazada.msg.ui.view.refresh;

import android.view.animation.Animation;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Animation.AnimationListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ MaterialProgressDrawable.c a;
    public final /* synthetic */ MaterialProgressDrawable b;

    public d(MaterialProgressDrawable materialProgressDrawable, MaterialProgressDrawable.c cVar) {
        this.b = materialProgressDrawable;
        this.a = cVar;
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
        MaterialProgressDrawable.c cVar = this.a;
        cVar.A();
        cVar.j();
        cVar.y(cVar.d());
        MaterialProgressDrawable materialProgressDrawable = this.b;
        materialProgressDrawable.h = (materialProgressDrawable.h + 1.0f) % 5.0f;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1360253330")) {
            iSurgeon.surgeon$dispatch("-1360253330", new Object[]{this, animation});
        } else {
            this.b.h = BitmapDescriptorFactory.HUE_RED;
        }
    }
}
