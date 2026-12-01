package com.taobao.phenix.entity;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.taobao.pexode.animate.AnimatedImage;
import com.taobao.rxm.common.Releasable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DecodedImage implements Releasable {
    public static final int ANIMATE_IMAGE = 2;
    public static final int STATIC_BITMAP = 1;
    private final AnimatedImage mAnimatedImage;
    private final Bitmap mBitmap;
    private final Rect mBitmapPadding;
    private EncodedImage mEncodedImage;
    private final int mType;

    public DecodedImage(EncodedImage encodedImage, Bitmap bitmap) {
        this(encodedImage, bitmap, null, null);
    }

    public AnimatedImage getAnimatedImage() {
        return this.mAnimatedImage;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public Rect getBitmapPadding() {
        return this.mBitmapPadding;
    }

    public EncodedImage getEncodedImage() {
        return this.mEncodedImage;
    }

    public int getType() {
        return this.mType;
    }

    public boolean isAvailable() {
        int i12 = this.mType;
        return (i12 == 1 && this.mBitmap != null) || (i12 == 2 && this.mAnimatedImage != null);
    }

    public boolean isStaticBitmap() {
        return this.mType == 1;
    }

    public boolean needCached() {
        EncodedImage encodedImage = this.mEncodedImage;
        return encodedImage == null || encodedImage.completed;
    }

    @Override // com.taobao.rxm.common.Releasable
    public void release() {
        EncodedImage encodedImage = this.mEncodedImage;
        if (encodedImage != null) {
            encodedImage.release();
        }
        AnimatedImage animatedImage = this.mAnimatedImage;
        if (animatedImage != null) {
            animatedImage.dispose();
        }
    }

    public String toString() {
        return "DecodedImage(type=" + this.mType + ", bitmap=" + this.mBitmap + ", animated=" + this.mAnimatedImage + ")";
    }

    public DecodedImage(EncodedImage encodedImage, Bitmap bitmap, AnimatedImage animatedImage, Rect rect) {
        if (bitmap != null) {
            this.mType = 1;
        } else {
            this.mType = 2;
        }
        this.mEncodedImage = encodedImage;
        this.mBitmap = bitmap;
        this.mAnimatedImage = animatedImage;
        this.mBitmapPadding = rect;
    }
}
