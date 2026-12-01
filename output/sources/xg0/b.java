package xg0;

import android.view.animation.Animation;
import com.alibaba.aliexpress.android.search.image.presenter.g;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements Animation.AnimationListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f73012a;

    public b(a aVar) {
        this.f73012a = aVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-524474297")) {
            iSurgeon.surgeon$dispatch("-524474297", new Object[]{this, animation});
            return;
        }
        a aVar = this.f73012a;
        aVar.f72995b = false;
        aVar.f72994a.post(new g(this, 6));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-35365427")) {
            iSurgeon.surgeon$dispatch("-35365427", new Object[]{this, animation});
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1281541600")) {
            iSurgeon.surgeon$dispatch("1281541600", new Object[]{this, animation});
        } else {
            this.f73012a.f72995b = true;
        }
    }
}
