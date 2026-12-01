package com.aliexpress.module.cart.anc.engine;

import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import um0.u;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class r implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28932b;

    public /* synthetic */ r(Object obj, int i12) {
        this.f28931a = i12;
        this.f28932b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f28931a) {
            case 0:
                ANCShopCartAheAdapterDelegate.CartAHEHolder.t0((ColorDrawable) this.f28932b, valueAnimator);
                break;
            default:
                u uVar = (u) this.f28932b;
                uVar.getClass();
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                uVar.f70875u = iIntValue;
                uVar.d(iIntValue);
                break;
        }
    }
}
