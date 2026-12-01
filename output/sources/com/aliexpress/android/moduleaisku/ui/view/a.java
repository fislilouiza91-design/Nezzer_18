package com.aliexpress.android.moduleaisku.ui.view;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.aliexpress.sky.user.widgets.SkyEditText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f23043b;

    public /* synthetic */ a(ViewGroup viewGroup, int i12) {
        this.f23042a = i12;
        this.f23043b = viewGroup;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f23042a) {
            case 0:
                AISkuBezierAnimatorColorCircleView.a((AISkuBezierAnimatorColorCircleView) this.f23043b, valueAnimator);
                break;
            default:
                SkyEditText.c((SkyEditText) this.f23043b, valueAnimator);
                break;
        }
    }
}
