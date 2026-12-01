package com.aliexpress.android.aesearch.srp.module.shoppingcartfloating;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ ShoppingCartFloatingButtonView a;

    public d(ShoppingCartFloatingButtonView shoppingCartFloatingButtonView) {
        this.a = shoppingCartFloatingButtonView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1975516119")) {
            iSurgeon.surgeon$dispatch("-1975516119", new Object[]{this, animator});
        } else {
            i.f(animator, "animation");
            this.a.f = false;
        }
    }
}
