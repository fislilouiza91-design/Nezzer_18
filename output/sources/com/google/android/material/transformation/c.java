package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.circularreveal.b f46152a;

    public c(com.google.android.material.circularreveal.b bVar) {
        this.f46152a = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        com.google.android.material.circularreveal.b bVar = this.f46152a;
        com.google.android.material.circularreveal.b.d revealInfo = bVar.getRevealInfo();
        revealInfo.f45136c = Float.MAX_VALUE;
        bVar.setRevealInfo(revealInfo);
    }
}
