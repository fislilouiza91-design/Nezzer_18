package androidx.swiperefreshlayout.widget;

import android.animation.Animator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CircularProgressDrawable.a f3460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CircularProgressDrawable f3461b;

    public c(CircularProgressDrawable circularProgressDrawable, CircularProgressDrawable.a aVar) {
        this.f3461b = circularProgressDrawable;
        this.f3460a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        CircularProgressDrawable circularProgressDrawable = this.f3461b;
        CircularProgressDrawable.a aVar = this.f3460a;
        circularProgressDrawable.a(1.0f, aVar, true);
        aVar.f3413k = aVar.f3407e;
        aVar.f3414l = aVar.f3408f;
        aVar.f3415m = aVar.f3409g;
        aVar.a((aVar.f3412j + 1) % aVar.f3411i.length);
        if (!circularProgressDrawable.f3402f) {
            circularProgressDrawable.f3401e += 1.0f;
            return;
        }
        circularProgressDrawable.f3402f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (aVar.f3416n) {
            aVar.f3416n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f3461b.f3401e = 0.0f;
    }
}
