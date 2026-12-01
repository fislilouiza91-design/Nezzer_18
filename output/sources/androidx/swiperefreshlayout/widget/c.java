package androidx.swiperefreshlayout.widget;

import android.animation.Animator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CircularProgressDrawable.a f3988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CircularProgressDrawable f3989b;

    public c(CircularProgressDrawable circularProgressDrawable, CircularProgressDrawable.a aVar) {
        this.f3989b = circularProgressDrawable;
        this.f3988a = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        CircularProgressDrawable circularProgressDrawable = this.f3989b;
        CircularProgressDrawable.a aVar = this.f3988a;
        circularProgressDrawable.a(1.0f, aVar, true);
        aVar.f3941k = aVar.f3935e;
        aVar.f3942l = aVar.f3936f;
        aVar.f3943m = aVar.f3937g;
        aVar.a((aVar.f3940j + 1) % aVar.f3939i.length);
        if (!circularProgressDrawable.f3930f) {
            circularProgressDrawable.f3929e += 1.0f;
            return;
        }
        circularProgressDrawable.f3930f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (aVar.f3944n) {
            aVar.f3944n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f3989b.f3929e = 0.0f;
    }
}
