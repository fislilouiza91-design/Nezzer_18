package com.taobao.pexode.animate;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface AnimatedImageFrame {
    void dispose();

    int getDurationMs();

    AnimatedDrawableFrameInfo getFrameInfo();

    int getHeight();

    int getWidth();

    int getXOffset();

    int getYOffset();

    void renderFrame(int i12, int i13, Bitmap bitmap);
}
