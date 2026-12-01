package com.alibaba.aliexpresshd.home.splash;

import android.animation.Animator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c0 implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f8364a;

    public c0(a0 a0Var) {
        this.f8364a = a0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065276999")) {
            iSurgeon.surgeon$dispatch("-1065276999", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1460802582")) {
            iSurgeon.surgeon$dispatch("1460802582", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        a0 a0Var = this.f8364a;
        a0.C(a0Var);
        a0Var.f8327a.a(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1248298616")) {
            iSurgeon.surgeon$dispatch("1248298616", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2067426321")) {
            iSurgeon.surgeon$dispatch("-2067426321", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }
}
