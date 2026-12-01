package td0;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j implements MediaScannerConnection.MediaScannerConnectionClient {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public MediaScannerConnection a;
    public String b;

    public static void a(FragmentActivity fragmentActivity, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-449277848")) {
            iSurgeon.surgeon$dispatch("-449277848", new Object[]{fragmentActivity, str, null});
            return;
        }
        Context applicationContext = fragmentActivity.getApplicationContext();
        j jVar = new j();
        jVar.b = str;
        MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(applicationContext, jVar);
        jVar.a = mediaScannerConnection;
        mediaScannerConnection.connect();
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public final void onMediaScannerConnected() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "260686777")) {
            iSurgeon.surgeon$dispatch("260686777", new Object[]{this});
        } else {
            this.a.scanFile(this.b, null);
        }
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public final void onScanCompleted(String str, Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-803740221")) {
            iSurgeon.surgeon$dispatch("-803740221", new Object[]{this, str, uri});
        } else {
            this.a.disconnect();
        }
    }
}
