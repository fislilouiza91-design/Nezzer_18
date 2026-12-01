package com.aliexpress.module.smart.sku.ui.view;

import android.animation.Animator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class n implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RollingTextView f38503a;

    public n(RollingTextView rollingTextView) {
        this.f38503a = rollingTextView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136414799")) {
            iSurgeon.surgeon$dispatch("2136414799", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animator");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "501603136")) {
            iSurgeon.surgeon$dispatch("501603136", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animator");
        RollingTextView rollingTextView = this.f38503a;
        rollingTextView.setText(String.valueOf(rollingTextView.f38401a));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155023118")) {
            iSurgeon.surgeon$dispatch("155023118", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animator");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-440125287")) {
            iSurgeon.surgeon$dispatch("-440125287", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animator");
        }
    }
}
