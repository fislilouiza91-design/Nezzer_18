package pg;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.alibaba.aliexpresshd.notification.headsup.view.HeadsUpViewPresenter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends AnimatorListenerAdapter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HeadsUpViewPresenter f15306b;

    public b(HeadsUpViewPresenter headsUpViewPresenter, int i10) {
        this.f15306b = headsUpViewPresenter;
        this.f15305a = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-580526465")) {
            iSurgeon.surgeon$dispatch("-580526465", new Object[]{this, animator});
            return;
        }
        HeadsUpViewPresenter headsUpViewPresenter = this.f15306b;
        headsUpViewPresenter.f8624n = null;
        com.alibaba.aliexpresshd.notification.headsup.b bVar = headsUpViewPresenter.f8613c;
        if (bVar != null) {
            bVar.a();
        }
        headsUpViewPresenter.q(this.f15305a, true);
    }
}
