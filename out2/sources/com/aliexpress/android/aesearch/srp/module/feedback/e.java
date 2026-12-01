package com.aliexpress.android.aesearch.srp.module.feedback;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ FeedbackButtonView a;
    public final /* synthetic */ kv1.a<l> b;

    public e(FeedbackButtonView feedbackButtonView, kv1.a<l> aVar) {
        this.a = feedbackButtonView;
        this.b = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "225613862")) {
            iSurgeon.surgeon$dispatch("225613862", new Object[]{this, animator});
        } else {
            kotlin.jvm.internal.i.f(animator, "animation");
            this.a.h(this.b);
        }
    }
}
