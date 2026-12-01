package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ e b;
    public final /* synthetic */ h c;

    public g(h hVar, boolean z, e eVar) {
        this.c = hVar;
        this.a = z;
        this.b = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h hVar = this.c;
        hVar.t = 0;
        hVar.n = null;
        e eVar = this.b;
        if (eVar != null) {
            eVar.a.b();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        h hVar = this.c;
        hVar.x.internalSetVisibility(0, this.a);
        hVar.t = 2;
        hVar.n = animator;
    }
}
