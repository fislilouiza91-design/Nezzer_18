package com.aliexpress.component.photopicker.crop;

import android.graphics.Bitmap;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ CropActivity c;

    public f(CropActivity cropActivity, Bitmap bitmap, Uri uri) {
        this.c = cropActivity;
        this.a = bitmap;
        this.b = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940910747")) {
            iSurgeon.surgeon$dispatch("940910747", new Object[]{this});
        } else {
            CropActivity.access$1200(this.c, this.a, this.b);
        }
    }
}
