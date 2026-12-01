package com.soundcloud.android.crop;

import android.view.View;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements View.OnClickListener {
    public final /* synthetic */ CropImageActivity a;

    public c(CropImageActivity cropImageActivity) {
        this.a = cropImageActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CropImageActivity cropImageActivity = this.a;
        cropImageActivity.setResult(0);
        cropImageActivity.finish();
    }
}
