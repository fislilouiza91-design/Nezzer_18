package nn0;

import android.media.MediaPlayer;
import android.widget.Toast;
import com.aliexpress.module.dispute.view.AEFullScreenPlayVideoActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class e implements MediaPlayer.OnErrorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEFullScreenPlayVideoActivity f63165a;

    public e(AEFullScreenPlayVideoActivity aEFullScreenPlayVideoActivity) {
        this.f63165a = aEFullScreenPlayVideoActivity;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i12, int i13) {
        this.f63165a.finishVideo();
        AEFullScreenPlayVideoActivity.access$200(this.f63165a);
        this.f63165a.f29937g = true;
        AEFullScreenPlayVideoActivity aEFullScreenPlayVideoActivity = this.f63165a;
        Toast.makeText(aEFullScreenPlayVideoActivity, aEFullScreenPlayVideoActivity.getString(hn0.a.error_unknown), 0).show();
        return false;
    }
}
