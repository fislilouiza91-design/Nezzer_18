package com.aliexpress.android.aesearch.srp.module.feedback;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Handler;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FeedbackButtonView a;
    public final /* synthetic */ int b;
    public final /* synthetic */ kv1.a<l> c;

    public g(FeedbackButtonView feedbackButtonView, int i, kv1.a<l> aVar) {
        this.a = feedbackButtonView;
        this.b = i;
        this.c = aVar;
    }

    public static void a(FeedbackButtonView feedbackButtonView, int i, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431482726")) {
            iSurgeon.surgeon$dispatch("431482726", new Object[]{feedbackButtonView, Integer.valueOf(i), aVar});
        } else {
            kotlin.jvm.internal.i.f(aVar, "$onEnd");
            FeedbackButtonView.access$collapseText(feedbackButtonView, i, aVar);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088266191")) {
            iSurgeon.surgeon$dispatch("1088266191", new Object[]{this, animator});
            return;
        }
        kotlin.jvm.internal.i.f(animator, "animation");
        final FeedbackButtonView feedbackButtonView = this.a;
        Handler handler = feedbackButtonView.b;
        final int i = this.b;
        final kv1.a<l> aVar = this.c;
        handler.postDelayed(new Runnable() { // from class: com.aliexpress.android.aesearch.srp.module.feedback.f
            @Override // java.lang.Runnable
            public final void run() {
                g.a(feedbackButtonView, i, aVar);
            }
        }, feedbackButtonView.n);
    }
}
