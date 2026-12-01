package com.aliexpress.component.photopicker.crop;

import android.graphics.Bitmap;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements ImageViewTouchBase.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public final void a(Bitmap bitmap) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1372434433")) {
            iSurgeon.surgeon$dispatch("-1372434433", new Object[]{this, bitmap});
        } else {
            bitmap.recycle();
        }
    }
}
