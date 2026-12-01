package com.aliexpress.android.aesearch.srp.module.feedback;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FeedbackButtonView a;
    public final /* synthetic */ FeedbackButtonView.AnonymousClass1 b;

    public h(FeedbackButtonView feedbackButtonView, FeedbackButtonView.AnonymousClass1 anonymousClass1) {
        this.a = feedbackButtonView;
        this.b = anonymousClass1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1068252553")) {
            iSurgeon.surgeon$dispatch("1068252553", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        this.a.h = false;
        FeedbackButtonView.AnonymousClass1 anonymousClass1 = this.b;
        if (anonymousClass1 != null) {
            anonymousClass1.invoke();
        }
    }
}
