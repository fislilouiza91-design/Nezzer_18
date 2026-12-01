package com.aliexpress.android.moduleaisku.ui.view;

import android.animation.Animator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AISkuRollingTextView f23074a;

    public i(AISkuRollingTextView aISkuRollingTextView) {
        this.f23074a = aISkuRollingTextView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1326123493")) {
            iSurgeon.surgeon$dispatch("-1326123493", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animator");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304530188")) {
            iSurgeon.surgeon$dispatch("-1304530188", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animator");
        AISkuRollingTextView aISkuRollingTextView = this.f23074a;
        aISkuRollingTextView.setText(String.valueOf(aISkuRollingTextView.f23009a));
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "987452122")) {
            iSurgeon.surgeon$dispatch("987452122", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animator");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-967462067")) {
            iSurgeon.surgeon$dispatch("-967462067", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animator");
        }
    }
}
