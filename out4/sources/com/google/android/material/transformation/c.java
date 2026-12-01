package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends AnimatorListenerAdapter {
    public final /* synthetic */ com.google.android.material.circularreveal.b a;

    public c(com.google.android.material.circularreveal.b bVar) {
        this.a = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        com.google.android.material.circularreveal.b bVar = this.a;
        com.google.android.material.circularreveal.b.d revealInfo = bVar.getRevealInfo();
        revealInfo.c = Float.MAX_VALUE;
        bVar.setRevealInfo(revealInfo);
    }
}
