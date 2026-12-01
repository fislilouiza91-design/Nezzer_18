package nn0;

import android.view.animation.Animation;
import com.aliexpress.module.dispute.view.AEFullScreenOnlyPlayVideoActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEFullScreenOnlyPlayVideoActivity f63163a;

    public d(AEFullScreenOnlyPlayVideoActivity aEFullScreenOnlyPlayVideoActivity) {
        this.f63163a = aEFullScreenOnlyPlayVideoActivity;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        AEFullScreenOnlyPlayVideoActivity aEFullScreenOnlyPlayVideoActivity = this.f63163a;
        if (aEFullScreenOnlyPlayVideoActivity.f29926g) {
            return;
        }
        aEFullScreenOnlyPlayVideoActivity.f29925f.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
