package com.aliexpress.component.photopicker.crop;

import android.graphics.Bitmap;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ CropActivity b;

    public g(CropActivity cropActivity, Bitmap bitmap) {
        this.b = cropActivity;
        this.a = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-866543716")) {
            iSurgeon.surgeon$dispatch("-866543716", new Object[]{this});
        } else {
            this.b.o.clear();
            this.a.recycle();
        }
    }
}
