package com.alibaba.global.payment.ui.pager;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentMaterialPagerIndicator f11333a;

    public c(PaymentMaterialPagerIndicator paymentMaterialPagerIndicator) {
        this.f11333a = paymentMaterialPagerIndicator;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1716740667")) {
            iSurgeon.surgeon$dispatch("-1716740667", new Object[]{this, valueAnimator});
            return;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        PaymentMaterialPagerIndicator paymentMaterialPagerIndicator = this.f11333a;
        paymentMaterialPagerIndicator.f11301o = fFloatValue;
        paymentMaterialPagerIndicator.F.a(paymentMaterialPagerIndicator.f11301o);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.d.k(paymentMaterialPagerIndicator);
    }
}
