package com.taobao.pexode.animate;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AnimatedDrawableFrameInfo {
    public final int frameNumber;
    public final int height;
    public final BlendMode mBlendMode;
    public final DisposalMode mDisposalMode;
    public final int width;
    public final int xOffset;
    public final int yOffset;

    public enum BlendMode {
        BLEND_WITH_PREVIOUS,
        NO_BLEND
    }

    public enum DisposalMode {
        DISPOSE_DO_NOT,
        DISPOSE_TO_BACKGROUND,
        DISPOSE_TO_PREVIOUS
    }

    public AnimatedDrawableFrameInfo(int i12, int i13, int i14, int i15, int i16, BlendMode blendMode, DisposalMode disposalMode) {
        this.frameNumber = i12;
        this.xOffset = i13;
        this.yOffset = i14;
        this.width = i15;
        this.height = i16;
        this.mBlendMode = blendMode;
        this.mDisposalMode = disposalMode;
    }
}
