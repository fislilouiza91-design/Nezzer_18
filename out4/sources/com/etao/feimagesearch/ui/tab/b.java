package com.etao.feimagesearch.ui.tab;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends AnimatorListenerAdapter {
    public final /* synthetic */ ScanIcon a;

    public b(ScanIcon scanIcon) {
        this.a = scanIcon;
    }

    public final void a() {
        ScanIcon scanIcon = this.a;
        try {
            if (scanIcon.j == null || scanIcon.j.isRecycled()) {
                return;
            }
            scanIcon.j.recycle();
            scanIcon.j = null;
            String str = ScanIcon.TAG;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        super.onAnimationCancel(animator);
        a();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        a();
    }
}
