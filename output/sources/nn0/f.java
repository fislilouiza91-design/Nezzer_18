package nn0;

import android.media.MediaPlayer;
import com.aliexpress.module.dispute.view.AEFullScreenPlayVideoActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEFullScreenPlayVideoActivity f63167a;

    public f(AEFullScreenPlayVideoActivity aEFullScreenPlayVideoActivity) {
        this.f63167a = aEFullScreenPlayVideoActivity;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f63167a.finishVideo();
    }
}
