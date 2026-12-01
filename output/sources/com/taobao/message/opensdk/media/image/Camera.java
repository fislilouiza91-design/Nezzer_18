package com.taobao.message.opensdk.media.image;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface Camera {

    public interface OnCaptureImageListener {
        void onCaptureImageSaveError();

        void onCaptureImageSaveFinish(ImageInfo imageInfo);
    }

    void doTakePhoto(String str, OnCaptureImageListener onCaptureImageListener);
}
