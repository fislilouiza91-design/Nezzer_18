package com.alibaba.aliexpresshd.home.splash;

import android.animation.Animator;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k0 implements Animator.AnimatorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f8402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f8403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f8404c;

    public static final class a implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ViewPropertyAnimator f8405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a0 f8406b;

        public a(ViewPropertyAnimator viewPropertyAnimator, a0 a0Var) {
            this.f8405a = viewPropertyAnimator;
            this.f8406b = a0Var;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1017562807")) {
                iSurgeon.surgeon$dispatch("1017562807", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-620509224")) {
                iSurgeon.surgeon$dispatch("-620509224", new Object[]{this, animator});
                return;
            }
            kotlin.jvm.internal.i.f(animator, "animation");
            this.f8405a.setListener(null);
            a0 a0Var = this.f8406b;
            a0.B(a0Var);
            a0Var.f8327a.a(true);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-963828874")) {
                iSurgeon.surgeon$dispatch("-963828874", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(@NotNull Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-753311951")) {
                iSurgeon.surgeon$dispatch("-753311951", new Object[]{this, animator});
            } else {
                kotlin.jvm.internal.i.f(animator, "animation");
            }
        }
    }

    public k0(ViewPropertyAnimator viewPropertyAnimator, ImageView imageView, a0 a0Var) {
        this.f8402a = viewPropertyAnimator;
        this.f8403b = imageView;
        this.f8404c = a0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "931704064")) {
            iSurgeon.surgeon$dispatch("931704064", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1073196591")) {
            iSurgeon.surgeon$dispatch("1073196591", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        this.f8402a.setListener(null);
        ViewPropertyAnimator duration = this.f8403b.animate().alpha(0.0f).setDuration(140L);
        kotlin.jvm.internal.i.e(duration, "animImgView.animate().alpha(0F).setDuration(time2)");
        duration.setListener(new a(duration, this.f8404c));
        duration.start();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1049687617")) {
            iSurgeon.surgeon$dispatch("-1049687617", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-894628920")) {
            iSurgeon.surgeon$dispatch("-894628920", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
        }
    }
}
