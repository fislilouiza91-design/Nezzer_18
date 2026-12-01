package com.taobao.message.opensdk.media.image;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface PictureChooser {

    public interface OnChooseImageListener {
        void onChooseImageFinish(List<ImageInfo> list);
    }

    void doChoosePicture(String str, OnChooseImageListener onChooseImageListener);
}
