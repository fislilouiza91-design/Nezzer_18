package ug0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class k extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f70671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ObjectAnimator f70672b;

    public k(View view, ObjectAnimator objectAnimator) {
        this.f70671a = view;
        this.f70672b = objectAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1553672606")) {
            iSurgeon.surgeon$dispatch("1553672606", new Object[]{this, animator});
        } else {
            l.a(this.f70671a);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281320823")) {
            iSurgeon.surgeon$dispatch("1281320823", new Object[]{this, animator});
        } else {
            this.f70671a.setTag(2131368473, this.f70672b);
        }
    }
}
