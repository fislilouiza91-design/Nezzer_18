package com.alibaba.aliexpress.android.search.core.pop.feedback;

import android.animation.ValueAnimator;
import com.alibaba.aliexpresshd.home.splash.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9231b;

    public /* synthetic */ c(Object obj, int i12) {
        this.f9230a = i12;
        this.f9231b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f9230a) {
            case 0:
                FeedbackContainer.i((FeedbackContainer) this.f9231b, valueAnimator);
                break;
            default:
                a0.e(valueAnimator, (a0) this.f9231b);
                break;
        }
    }
}
