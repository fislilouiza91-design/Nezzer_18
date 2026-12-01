package com.aliexpress.component.ahe.view;

import android.animation.Animator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ AHEAERankingAnimatorView c;

    public f(AHEAERankingAnimatorView aHEAERankingAnimatorView, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.c = aHEAERankingAnimatorView;
        this.a = linearLayout;
        this.b = linearLayout2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "568584394")) {
            iSurgeon.surgeon$dispatch("568584394", new Object[]{this, animator});
        } else {
            this.a.setTranslationY(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            this.b.setTranslationY(this.c.getMeasuredHeight() / 2.0f);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1988553051")) {
            iSurgeon.surgeon$dispatch("-1988553051", new Object[]{this, animator});
            return;
        }
        AHEAERankingAnimatorView aHEAERankingAnimatorView = this.c;
        FrameLayout frameLayout = aHEAERankingAnimatorView.fl_container;
        LinearLayout linearLayout = this.a;
        frameLayout.removeView(linearLayout);
        aHEAERankingAnimatorView.fl_container.addView(linearLayout, 1);
        linearLayout.setTranslationY(aHEAERankingAnimatorView.getMeasuredHeight() / 2.0f);
        linearLayout.setAlpha(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        aHEAERankingAnimatorView.c = AHEAERankingAnimatorView.access$200(aHEAERankingAnimatorView, aHEAERankingAnimatorView.c + 1, aHEAERankingAnimatorView.b.size());
        aHEAERankingAnimatorView.b(linearLayout, aHEAERankingAnimatorView.b.getJSONObject(aHEAERankingAnimatorView.c));
        this.b.setTranslationY(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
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
