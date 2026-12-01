package com.alibaba.aliexpresshd.home.splash;

import android.animation.Animator;
import android.animation.ValueAnimator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o0 implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f8416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f8417b;

    public o0(ValueAnimator valueAnimator, a0 a0Var) {
        this.f8416a = valueAnimator;
        this.f8417b = a0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-353815216")) {
            iSurgeon.surgeon$dispatch("-353815216", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1492351009")) {
            iSurgeon.surgeon$dispatch("-1492351009", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        this.f8416a.removeAllListeners();
        a0 a0Var = this.f8417b;
        a0.B(a0Var);
        a0Var.f8327a.a(true);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1959760399")) {
            iSurgeon.surgeon$dispatch("1959760399", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1074644616")) {
            iSurgeon.surgeon$dispatch("-1074644616", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }
}
