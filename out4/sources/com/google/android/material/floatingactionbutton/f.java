package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ e c;
    public final /* synthetic */ h d;

    public f(h hVar, boolean z, e eVar) {
        this.d = hVar;
        this.b = z;
        this.c = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h hVar = this.d;
        hVar.t = 0;
        hVar.n = null;
        if (this.a) {
            return;
        }
        boolean z = this.b;
        hVar.x.internalSetVisibility(z ? 8 : 4, z);
        e eVar = this.c;
        if (eVar != null) {
            eVar.a.a(eVar.b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        h hVar = this.d;
        hVar.x.internalSetVisibility(0, this.b);
        hVar.t = 1;
        hVar.n = animator;
        this.a = false;
    }
}
