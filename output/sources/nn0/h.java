package nn0;

import android.view.animation.Animation;
import com.aliexpress.module.dispute.view.AEFullScreenPlayVideoActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEFullScreenPlayVideoActivity f63171a;

    public h(AEFullScreenPlayVideoActivity aEFullScreenPlayVideoActivity) {
        this.f63171a = aEFullScreenPlayVideoActivity;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        AEFullScreenPlayVideoActivity aEFullScreenPlayVideoActivity = this.f63171a;
        if (aEFullScreenPlayVideoActivity.f29937g) {
            return;
        }
        aEFullScreenPlayVideoActivity.f29936f.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
