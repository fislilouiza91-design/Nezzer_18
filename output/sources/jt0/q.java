package jt0;

import android.view.View;
import android.view.animation.Animation;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class q implements Animation.AnimationListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f57208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f57209b;

    public q(View view, int i12) {
        this.f57208a = view;
        this.f57209b = i12;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1565550457")) {
            iSurgeon.surgeon$dispatch("1565550457", new Object[]{this, animation});
        } else {
            this.f57208a.setVisibility(this.f57209b);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248809125")) {
            iSurgeon.surgeon$dispatch("-248809125", new Object[]{this, animation});
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-249364334")) {
            iSurgeon.surgeon$dispatch("-249364334", new Object[]{this, animation});
        }
    }
}
