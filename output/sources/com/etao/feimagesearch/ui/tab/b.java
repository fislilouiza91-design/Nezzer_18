package com.etao.feimagesearch.ui.tab;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanIcon f42239a;

    public b(ScanIcon scanIcon) {
        this.f42239a = scanIcon;
    }

    public final void a() {
        ScanIcon scanIcon = this.f42239a;
        try {
            if (scanIcon.f42215j == null || scanIcon.f42215j.isRecycled()) {
                return;
            }
            scanIcon.f42215j.recycle();
            scanIcon.f42215j = null;
            String str = ScanIcon.TAG;
        } catch (Throwable th2) {
            th2.printStackTrace();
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
