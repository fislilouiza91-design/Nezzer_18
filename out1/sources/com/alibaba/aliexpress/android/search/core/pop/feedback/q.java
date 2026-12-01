package com.alibaba.aliexpress.android.search.core.pop.feedback;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FeedbackContainer f7149a;

    public q(FeedbackContainer feedbackContainer) {
        this.f7149a = feedbackContainer;
    }

    public static void a(FeedbackContainer feedbackContainer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-936832751")) {
            iSurgeon.surgeon$dispatch("-936832751", new Object[]{feedbackContainer});
        } else {
            kotlin.jvm.internal.i.f(feedbackContainer, "this$0");
            FeedbackContainer.access$playTextCollapseAnimation(feedbackContainer);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-815441035")) {
            iSurgeon.surgeon$dispatch("-815441035", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        FeedbackContainer feedbackContainer = this.f7149a;
        feedbackContainer.f7110x.postDelayed(new a5.b(feedbackContainer, 3), 2500L);
    }
}
