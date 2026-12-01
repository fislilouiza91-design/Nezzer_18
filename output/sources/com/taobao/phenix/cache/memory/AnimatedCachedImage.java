package com.taobao.phenix.cache.memory;

import android.content.res.Resources;
import com.taobao.pexode.animate.AnimatedImage;
import com.taobao.phenix.animate.AnimatedImageDrawable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AnimatedCachedImage extends CachedRootImage {
    final AnimatedImage animated;

    public AnimatedCachedImage(AnimatedImage animatedImage, String str, String str2, int i12, int i13) {
        super(str, str2, i12, i13);
        this.animated = animatedImage;
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public int getSize() {
        AnimatedImage animatedImage = this.animated;
        if (animatedImage == null) {
            return 0;
        }
        return animatedImage.getSizeInBytes();
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public PassableBitmapDrawable newBitmapDrawable(String str, String str2, int i12, int i13, boolean z12, Resources resources) {
        return new AnimatedImageDrawable(str, str2, i12, i13, this.animated);
    }
}
