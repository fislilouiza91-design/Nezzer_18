package com.aliexpress.module.qrcode.view;

import android.animation.ValueAnimator;
import android.view.View;
import com.aliexpress.android.aeaicart.ui.widget.island.CircularProgressBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class t implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f34993b;

    public /* synthetic */ t(View view, int i12) {
        this.f34992a = i12;
        this.f34993b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f34992a) {
            case 0:
                TakePhotoViewV2.a((TakePhotoViewV2) this.f34993b, valueAnimator);
                break;
            default:
                CircularProgressBar.a((CircularProgressBar) this.f34993b, valueAnimator);
                break;
        }
    }
}
