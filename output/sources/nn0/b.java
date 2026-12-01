package nn0;

import android.media.MediaPlayer;
import com.aliexpress.module.dispute.view.AEFullScreenOnlyPlayVideoActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEFullScreenOnlyPlayVideoActivity f63159a;

    public b(AEFullScreenOnlyPlayVideoActivity aEFullScreenOnlyPlayVideoActivity) {
        this.f63159a = aEFullScreenOnlyPlayVideoActivity;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f63159a.finishVideo();
    }
}
