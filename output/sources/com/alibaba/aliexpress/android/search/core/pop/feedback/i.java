package com.alibaba.aliexpress.android.search.core.pop.feedback;

import android.animation.ValueAnimator;
import com.aliexpress.android.moduleaisku.ui.AISkuPanelFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9241b;

    public /* synthetic */ i(Object obj, int i12) {
        this.f9240a = i12;
        this.f9241b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f9240a) {
            case 0:
                FeedbackContainer.k((FeedbackContainer) this.f9241b, valueAnimator);
                break;
            default:
                AISkuPanelFragment.h3((AISkuPanelFragment) this.f9241b, valueAnimator);
                break;
        }
    }
}
