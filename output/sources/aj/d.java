package aj;

import android.animation.Animator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.felin.core.progress.b f589c;

    public d(com.alibaba.felin.core.progress.b bVar) {
        this.f589c = bVar;
    }

    @Override // aj.i
    public final void a() {
        if (!this.f602a || this.f603b) {
            return;
        }
        com.alibaba.felin.core.progress.b bVar = this.f589c;
        bVar.f11994l = false;
        bVar.f11987e = false;
        bVar.f11991i += 360 - bVar.f11997o;
        bVar.f11984b.start();
    }

    @Override // aj.i, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        super.onAnimationStart(animator);
        this.f589c.f11987e = true;
    }
}
