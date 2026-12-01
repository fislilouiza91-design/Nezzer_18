package com.aliexpress.component.photopicker;

import android.media.MediaScannerConnection;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class y implements MediaScannerConnection.OnScanCompletedListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public final void onScanCompleted(String str, Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1469081605")) {
            iSurgeon.surgeon$dispatch("-1469081605", new Object[]{this, str, uri});
        }
    }
}
