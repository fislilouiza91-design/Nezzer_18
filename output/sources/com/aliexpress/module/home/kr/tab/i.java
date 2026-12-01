package com.aliexpress.module.home.kr.tab;

import android.animation.ValueAnimator;
import com.aliexpress.sky.user.widgets.PasswordEditText;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class i implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31698b;

    public /* synthetic */ i(Object obj, int i12) {
        this.f31697a = i12;
        this.f31698b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f31697a) {
            case 0:
                KRHomeViewPagerFragment.m82runResetAnim$lambda32((KRHomeViewPagerFragment) this.f31698b, valueAnimator);
                break;
            default:
                PasswordEditText.f((PasswordEditText) this.f31698b, valueAnimator);
                break;
        }
    }
}
