package com.alibaba.felin.core.pager;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaterialPagerIndicator f9825a;

    public c(MaterialPagerIndicator materialPagerIndicator) {
        this.f9825a = materialPagerIndicator;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        MaterialPagerIndicator materialPagerIndicator = this.f9825a;
        materialPagerIndicator.f9792o = fFloatValue;
        materialPagerIndicator.F.a(materialPagerIndicator.f9792o);
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        ViewCompat.d.k(materialPagerIndicator);
    }
}
