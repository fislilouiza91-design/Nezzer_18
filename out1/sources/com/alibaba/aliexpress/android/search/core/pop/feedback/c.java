package com.alibaba.aliexpress.android.search.core.pop.feedback;

import android.animation.ValueAnimator;
import com.alibaba.aliexpresshd.home.splash.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7126b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f7125a = i10;
        this.f7126b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f7125a) {
            case 0:
                FeedbackContainer.i((FeedbackContainer) this.f7126b, valueAnimator);
                break;
            default:
                a0.e(valueAnimator, (a0) this.f7126b);
                break;
        }
    }
}
