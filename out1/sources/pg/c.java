package pg;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.aliexpresshd.notification.headsup.view.HeadsUpViewPresenter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HeadsUpViewPresenter f15308b;

    public c(HeadsUpViewPresenter headsUpViewPresenter, int i10) {
        this.f15308b = headsUpViewPresenter;
        this.f15307a = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1358635581")) {
            iSurgeon.surgeon$dispatch("1358635581", new Object[]{this, animator});
            return;
        }
        HeadsUpViewPresenter headsUpViewPresenter = this.f15308b;
        headsUpViewPresenter.f8624n = null;
        headsUpViewPresenter.r();
        com.alibaba.aliexpresshd.notification.headsup.c cVar = headsUpViewPresenter.f8612b;
        if (cVar != null) {
            cVar.a(this.f15307a, headsUpViewPresenter.f8614d);
        }
    }
}
