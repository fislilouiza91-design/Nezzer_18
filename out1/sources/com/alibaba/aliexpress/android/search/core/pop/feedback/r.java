package com.alibaba.aliexpress.android.search.core.pop.feedback;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class r extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FeedbackContainer f7150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FeedbackContainer.AnonymousClass3 f7151b;

    public r(FeedbackContainer feedbackContainer, FeedbackContainer.AnonymousClass3 anonymousClass3) {
        this.f7150a = feedbackContainer;
        this.f7151b = anonymousClass3;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87475031")) {
            iSurgeon.surgeon$dispatch("-87475031", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        FeedbackContainer feedbackContainer = this.f7150a;
        feedbackContainer.f7106t = true;
        ValueAnimator valueAnimator = feedbackContainer.f7099m;
        if (valueAnimator == null) {
            kotlin.jvm.internal.i.o("mLayoutTranslationAnimator");
            throw null;
        }
        valueAnimator.removeAllListeners();
        this.f7151b.invoke();
    }
}
