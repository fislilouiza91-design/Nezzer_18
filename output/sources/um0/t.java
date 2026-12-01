package um0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class t extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f70854a;

    public t(u uVar) {
        this.f70854a = uVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        com.aliexpress.adc.adapter.prerender.i iVar;
        u uVar = this.f70854a;
        uVar.A = null;
        ol.g.a("reward.overlay complete outcome=".concat(!uVar.f70880z ? "FINISHED" : "CANCELLED"));
        if (uVar.f70880z || (iVar = uVar.H) == null) {
            return;
        }
        iVar.run();
    }
}
