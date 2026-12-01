package nn0;

import android.media.MediaPlayer;
import com.aliexpress.module.dispute.view.AEFullScreenOnlyPlayVideoActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements MediaPlayer.OnVideoSizeChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEFullScreenOnlyPlayVideoActivity f63161a;

    public c(AEFullScreenOnlyPlayVideoActivity aEFullScreenOnlyPlayVideoActivity) {
        this.f63161a = aEFullScreenOnlyPlayVideoActivity;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i12, int i13) {
        if (i12 == 0 || i13 == 0) {
            return;
        }
        AEFullScreenOnlyPlayVideoActivity.access$400(this.f63161a, i12, i13);
    }
}
