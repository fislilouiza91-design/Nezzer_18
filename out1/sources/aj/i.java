package aj;

import android.animation.Animator;
import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class i implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f142a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f143b = false;

    public abstract void a();

    @Override // android.animation.Animator.AnimatorListener
    @CallSuper
    public final void onAnimationCancel(Animator animator) {
        this.f143b = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a();
        this.f142a = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    @CallSuper
    public void onAnimationStart(Animator animator) {
        this.f143b = false;
        this.f142a = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
