package com.aliexpress.android.moduleaisku.ui.view;

import android.animation.Animator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class i implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AISkuRollingTextView a;

    public i(AISkuRollingTextView aISkuRollingTextView) {
        this.a = aISkuRollingTextView;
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

    /* JADX WARN: Type inference failed for: r5v1, types: [android.widget.TextView, com.aliexpress.android.moduleaisku.ui.view.AISkuRollingTextView] */
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1304530188")) {
            iSurgeon.surgeon$dispatch("-1304530188", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animator");
        ?? r5 = this.a;
        r5.setText(String.valueOf(r5.a));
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
