package com.aliexpress.component.ahe.view;

import android.animation.Animator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f25610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f25611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AHEAERankingAnimatorView f25612c;

    public f(AHEAERankingAnimatorView aHEAERankingAnimatorView, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.f25612c = aHEAERankingAnimatorView;
        this.f25610a = linearLayout;
        this.f25611b = linearLayout2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568584394")) {
            iSurgeon.surgeon$dispatch("568584394", new Object[]{this, animator});
        } else {
            this.f25610a.setTranslationY(0.0f);
            this.f25611b.setTranslationY(this.f25612c.getMeasuredHeight() / 2.0f);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1988553051")) {
            iSurgeon.surgeon$dispatch("-1988553051", new Object[]{this, animator});
            return;
        }
        AHEAERankingAnimatorView aHEAERankingAnimatorView = this.f25612c;
        FrameLayout frameLayout = aHEAERankingAnimatorView.fl_container;
        LinearLayout linearLayout = this.f25610a;
        frameLayout.removeView(linearLayout);
        aHEAERankingAnimatorView.fl_container.addView(linearLayout, 1);
        linearLayout.setTranslationY(aHEAERankingAnimatorView.getMeasuredHeight() / 2.0f);
        linearLayout.setAlpha(0.0f);
        aHEAERankingAnimatorView.f25436c = AHEAERankingAnimatorView.access$200(aHEAERankingAnimatorView, aHEAERankingAnimatorView.f25436c + 1, aHEAERankingAnimatorView.f25435b.size());
        aHEAERankingAnimatorView.b(linearLayout, aHEAERankingAnimatorView.f25435b.getJSONObject(aHEAERankingAnimatorView.f25436c));
        this.f25611b.setTranslationY(0.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1412807287")) {
            iSurgeon.surgeon$dispatch("-1412807287", new Object[]{this, animator});
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1183437122")) {
            iSurgeon.surgeon$dispatch("-1183437122", new Object[]{this, animator});
        }
    }
}
