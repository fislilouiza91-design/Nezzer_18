package com.aliexpress.android.moduleaisku.ui.view;

import android.animation.ValueAnimator;
import android.view.View;
import com.aliexpress.sky.user.widgets.SkyEditText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f23059b;

    public /* synthetic */ b(View view, int i12) {
        this.f23058a = i12;
        this.f23059b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f23058a) {
            case 0:
                AISkuCircularProgressBar.a((AISkuCircularProgressBar) this.f23059b, valueAnimator);
                break;
            default:
                SkyEditText.d((SkyEditText) this.f23059b, valueAnimator);
                break;
        }
    }
}
