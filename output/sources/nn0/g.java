package nn0;

import android.media.MediaPlayer;
import com.aliexpress.module.dispute.view.AEFullScreenPlayVideoActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g implements MediaPlayer.OnVideoSizeChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEFullScreenPlayVideoActivity f63169a;

    public g(AEFullScreenPlayVideoActivity aEFullScreenPlayVideoActivity) {
        this.f63169a = aEFullScreenPlayVideoActivity;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i12, int i13) {
        if (i12 == 0 || i13 == 0) {
            return;
        }
        AEFullScreenPlayVideoActivity.access$400(this.f63169a, i12, i13);
    }
}
