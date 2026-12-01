package nn0;

import android.media.MediaPlayer;
import android.widget.Toast;
import com.aliexpress.module.dispute.view.AEFullScreenOnlyPlayVideoActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a implements MediaPlayer.OnErrorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AEFullScreenOnlyPlayVideoActivity f63157a;

    public a(AEFullScreenOnlyPlayVideoActivity aEFullScreenOnlyPlayVideoActivity) {
        this.f63157a = aEFullScreenOnlyPlayVideoActivity;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i12, int i13) {
        this.f63157a.finishVideo();
        AEFullScreenOnlyPlayVideoActivity.access$200(this.f63157a);
        this.f63157a.f29926g = true;
        AEFullScreenOnlyPlayVideoActivity aEFullScreenOnlyPlayVideoActivity = this.f63157a;
        Toast.makeText(aEFullScreenOnlyPlayVideoActivity, aEFullScreenOnlyPlayVideoActivity.getString(hn0.a.error_unknown), 0).show();
        return false;
    }
}
