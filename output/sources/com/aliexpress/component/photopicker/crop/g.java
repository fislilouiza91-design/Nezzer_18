package com.aliexpress.component.photopicker.crop;

import android.graphics.Bitmap;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f26614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CropActivity f26615b;

    public g(CropActivity cropActivity, Bitmap bitmap) {
        this.f26615b = cropActivity;
        this.f26614a = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-866543716")) {
            iSurgeon.surgeon$dispatch("-866543716", new Object[]{this});
        } else {
            this.f26615b.f26557o.clear();
            this.f26614a.recycle();
        }
    }
}
