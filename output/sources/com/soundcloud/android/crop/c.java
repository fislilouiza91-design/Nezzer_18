package com.soundcloud.android.crop;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CropImageActivity f48696a;

    public c(CropImageActivity cropImageActivity) {
        this.f48696a = cropImageActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CropImageActivity cropImageActivity = this.f48696a;
        cropImageActivity.setResult(0);
        cropImageActivity.finish();
    }
}
