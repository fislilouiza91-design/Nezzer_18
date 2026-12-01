package aj;

import android.animation.Animator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.felin.core.progress.b f129c;

    public d(com.alibaba.felin.core.progress.b bVar) {
        this.f129c = bVar;
    }

    @Override // aj.i
    public final void a() {
        if (!this.f142a || this.f143b) {
            return;
        }
        com.alibaba.felin.core.progress.b bVar = this.f129c;
        bVar.f9885l = false;
        bVar.f9878e = false;
        bVar.f9882i += 360 - bVar.f9888o;
        bVar.f9875b.start();
    }

    @Override // aj.i, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        this.f129c.f9878e = true;
    }
}
