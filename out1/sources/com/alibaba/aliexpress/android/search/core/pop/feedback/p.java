package com.alibaba.aliexpress.android.search.core.pop.feedback;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class p extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FeedbackContainer f7148a;

    public p(FeedbackContainer feedbackContainer) {
        this.f7148a = feedbackContainer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "316840745")) {
            iSurgeon.surgeon$dispatch("316840745", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        FeedbackContainer feedbackContainer = this.f7148a;
        feedbackContainer.f7112z = false;
        TextView textView = feedbackContainer.f7088b;
        if (textView == null) {
            kotlin.jvm.internal.i.o("mFeedbackText");
            throw null;
        }
        textView.setVisibility(8);
        feedbackContainer.F = false;
        if (feedbackContainer.E) {
            feedbackContainer.u();
        }
    }
}
