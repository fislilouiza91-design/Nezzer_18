package com.alibaba.aliexpresshd.home.splash;

import android.animation.Animator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l0 implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f8411a;

    public l0(a0 a0Var) {
        this.f8411a = a0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235369538")) {
            iSurgeon.surgeon$dispatch("-235369538", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-958629839")) {
            iSurgeon.surgeon$dispatch("-958629839", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        a0 a0Var = this.f8411a;
        a0.A(a0Var);
        a0Var.f8327a.a(true);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2078206077")) {
            iSurgeon.surgeon$dispatch("2078206077", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "730291530")) {
            iSurgeon.surgeon$dispatch("730291530", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }
}
