package com.aliexpress.component.photopicker.crop;

import android.graphics.Bitmap;
import android.net.Uri;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f26611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f26612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CropActivity f26613c;

    public f(CropActivity cropActivity, Bitmap bitmap, Uri uri) {
        this.f26613c = cropActivity;
        this.f26611a = bitmap;
        this.f26612b = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "940910747")) {
            iSurgeon.surgeon$dispatch("940910747", new Object[]{this});
        } else {
            CropActivity.access$1200(this.f26613c, this.f26611a, this.f26612b);
        }
    }
}
