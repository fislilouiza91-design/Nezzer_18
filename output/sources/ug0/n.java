package ug0;

import android.media.MediaScannerConnection;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class n implements MediaScannerConnection.OnScanCompletedListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public final void onScanCompleted(String str, Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1548714551")) {
            iSurgeon.surgeon$dispatch("-1548714551", new Object[]{this, str, uri});
        } else {
            Objects.toString(uri);
        }
    }
}
