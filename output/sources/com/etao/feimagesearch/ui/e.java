package com.etao.feimagesearch.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f42179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f42180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f42181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AnimatorSet f42182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f42183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ViewGroup f42184h;

    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            e.this.f42182f.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public final void a() {
        FrameLayout frameLayout = this.f42181e;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            this.f42182f.removeAllListeners();
            this.f42182f.end();
        }
    }
}
