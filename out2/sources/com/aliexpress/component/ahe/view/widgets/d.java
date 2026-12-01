package com.aliexpress.component.ahe.view.widgets;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.taobao.android.animationkit.GuardedLottieAnimationView;
import java.io.UnsupportedEncodingException;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ GuardedLottieAnimationView a;
    public final /* synthetic */ LottieView b;

    public d(LottieView lottieView, GuardedLottieAnimationView guardedLottieAnimationView) {
        this.a = guardedLottieAnimationView;
        this.b = lottieView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@Nullable Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-199629287")) {
            iSurgeon.surgeon$dispatch("-199629287", new Object[]{this, animator});
        } else {
            super.onAnimationCancel(animator);
            this.a.setProgress(CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@Nullable Animator animator) throws UnsupportedEncodingException {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1890169782")) {
            iSurgeon.surgeon$dispatch("1890169782", new Object[]{this, animator});
            return;
        }
        super.onAnimationEnd(animator);
        LottieView lottieView = this.b;
        if (lottieView.q > 0) {
            LottieView.access$writePlayCount(lottieView);
        }
    }
}
