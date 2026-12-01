package com.taobao.phenix.animate;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.taobao.pexode.animate.AnimatedDrawableFrameInfo;
import com.taobao.pexode.animate.AnimatedImage;
import com.taobao.pexode.animate.AnimatedImageFrame;
import com.taobao.phenix.bitmap.BitmapSupplier;
import com.taobao.phenix.common.UnitedLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AnimatedFrameCompositor {
    private final AnimatedFramesBuffer mAnimatedFramesBuffer;
    private final AnimatedImage mAnimatedImage;
    private String mDrawableId;
    private final AnimatedDrawableFrameInfo[] mFrameInfos;
    private final int mImageHeight;
    private final int mImageWidth;
    private Bitmap mTempRenderBitmap;
    private final Paint mTransparentFillPaint;

    /* JADX INFO: renamed from: com.taobao.phenix.animate.AnimatedFrameCompositor$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$phenix$animate$AnimatedFrameCompositor$CompositedFrameRenderingType;

        static {
            int[] iArr = new int[CompositedFrameRenderingType.values().length];
            $SwitchMap$com$taobao$phenix$animate$AnimatedFrameCompositor$CompositedFrameRenderingType = iArr;
            try {
                iArr[CompositedFrameRenderingType.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$phenix$animate$AnimatedFrameCompositor$CompositedFrameRenderingType[CompositedFrameRenderingType.NOT_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$phenix$animate$AnimatedFrameCompositor$CompositedFrameRenderingType[CompositedFrameRenderingType.ABORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$phenix$animate$AnimatedFrameCompositor$CompositedFrameRenderingType[CompositedFrameRenderingType.SKIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public interface Callback {
        Bitmap getCachedBitmap(int i);

        void onIntermediateResult(int i, Bitmap bitmap);
    }

    public enum CompositedFrameRenderingType {
        REQUIRED,
        NOT_REQUIRED,
        SKIP,
        ABORT
    }

    public AnimatedFrameCompositor(AnimatedImage animatedImage, AnimatedFramesBuffer animatedFramesBuffer, String str) {
        this.mAnimatedImage = animatedImage;
        this.mDrawableId = str;
        this.mImageWidth = animatedImage.getWidth();
        this.mImageHeight = animatedImage.getHeight();
        this.mAnimatedFramesBuffer = animatedFramesBuffer;
        Paint paint = new Paint();
        this.mTransparentFillPaint = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.mFrameInfos = new AnimatedDrawableFrameInfo[animatedImage.getFrameCount()];
        for (int i = 0; i < this.mAnimatedImage.getFrameCount(); i++) {
            AnimatedImageFrame frame = this.mAnimatedImage.getFrame(i);
            try {
                this.mFrameInfos[i] = frame.getFrameInfo();
                frame.dispose();
            } catch (Throwable th) {
                frame.dispose();
                throw th;
            }
        }
    }

    private void disposeToBackground(Canvas canvas, AnimatedDrawableFrameInfo animatedDrawableFrameInfo) {
        int i = animatedDrawableFrameInfo.xOffset;
        int i2 = animatedDrawableFrameInfo.yOffset;
        canvas.drawRect(i, i2, i + animatedDrawableFrameInfo.width, i2 + animatedDrawableFrameInfo.height, this.mTransparentFillPaint);
    }

    private void ensureTempRenderBitmap() {
        Bitmap bitmap = this.mTempRenderBitmap;
        if (bitmap == null) {
            this.mTempRenderBitmap = BitmapSupplier.getInstance().get(this.mImageWidth, this.mImageHeight, Bitmap.Config.ARGB_8888);
        } else {
            bitmap.eraseColor(0);
        }
    }

    private CompositedFrameRenderingType getCompositedFrameRenderingType(int i) {
        AnimatedDrawableFrameInfo animatedDrawableFrameInfo = this.mFrameInfos[i];
        AnimatedDrawableFrameInfo.DisposalMode disposalMode = animatedDrawableFrameInfo.mDisposalMode;
        if (disposalMode == AnimatedDrawableFrameInfo.DisposalMode.DISPOSE_DO_NOT) {
            return CompositedFrameRenderingType.REQUIRED;
        }
        if (disposalMode == AnimatedDrawableFrameInfo.DisposalMode.DISPOSE_TO_BACKGROUND) {
            return isFullFrame(animatedDrawableFrameInfo) ? CompositedFrameRenderingType.NOT_REQUIRED : CompositedFrameRenderingType.REQUIRED;
        }
        return disposalMode == AnimatedDrawableFrameInfo.DisposalMode.DISPOSE_TO_PREVIOUS ? CompositedFrameRenderingType.SKIP : CompositedFrameRenderingType.ABORT;
    }

    private boolean isFullFrame(AnimatedDrawableFrameInfo animatedDrawableFrameInfo) {
        return animatedDrawableFrameInfo.xOffset == 0 && animatedDrawableFrameInfo.yOffset == 0 && animatedDrawableFrameInfo.width == this.mImageWidth && animatedDrawableFrameInfo.height == this.mImageHeight;
    }

    private boolean isKeyFrame(int i) {
        if (i == 0) {
            return true;
        }
        AnimatedDrawableFrameInfo[] animatedDrawableFrameInfoArr = this.mFrameInfos;
        AnimatedDrawableFrameInfo animatedDrawableFrameInfo = animatedDrawableFrameInfoArr[i];
        AnimatedDrawableFrameInfo animatedDrawableFrameInfo2 = animatedDrawableFrameInfoArr[i - 1];
        return (animatedDrawableFrameInfo.mBlendMode == AnimatedDrawableFrameInfo.BlendMode.NO_BLEND && isFullFrame(animatedDrawableFrameInfo)) || (animatedDrawableFrameInfo2.mDisposalMode == AnimatedDrawableFrameInfo.DisposalMode.DISPOSE_TO_BACKGROUND && isFullFrame(animatedDrawableFrameInfo2));
    }

    private int prepareWithClosestCompositedFrame(int i, Canvas canvas) {
        while (i >= 0) {
            int i2 = AnonymousClass1.$SwitchMap$com$taobao$phenix$animate$AnimatedFrameCompositor$CompositedFrameRenderingType[getCompositedFrameRenderingType(i).ordinal()];
            if (i2 == 1) {
                AnimatedDrawableFrameInfo animatedDrawableFrameInfo = this.mFrameInfos[i];
                Bitmap cachedBitmapAt = this.mAnimatedFramesBuffer.getCachedBitmapAt(i);
                if (cachedBitmapAt != null) {
                    canvas.drawBitmap(cachedBitmapAt, 0.0f, 0.0f, (Paint) null);
                    this.mAnimatedFramesBuffer.freeBitmap(cachedBitmapAt);
                    if (animatedDrawableFrameInfo.mDisposalMode == AnimatedDrawableFrameInfo.DisposalMode.DISPOSE_TO_BACKGROUND) {
                        disposeToBackground(canvas, animatedDrawableFrameInfo);
                    }
                    return i + 1;
                }
                if (isKeyFrame(i)) {
                    return i;
                }
                i--;
            } else {
                if (i2 == 2) {
                    return i + 1;
                }
                if (i2 == 3) {
                    return i;
                }
                i--;
            }
        }
        return 0;
    }

    private void renderFrameAt(int i, Canvas canvas) {
        AnimatedImageFrame frame = this.mAnimatedImage.getFrame(i);
        try {
            synchronized (this) {
                ensureTempRenderBitmap();
                frame.renderFrame(frame.getWidth(), frame.getHeight(), this.mTempRenderBitmap);
                canvas.save();
                canvas.translate(frame.getXOffset(), frame.getYOffset());
                canvas.drawBitmap(this.mTempRenderBitmap, 0.0f, 0.0f, (Paint) null);
                canvas.restore();
            }
            frame.dispose();
        } catch (Throwable th) {
            try {
                UnitedLog.e("AnimatedImage", "%s compositor render frame[%d] error=%s", this.mDrawableId, Integer.valueOf(i), th);
            } finally {
                frame.dispose();
            }
        }
    }

    public synchronized void dropCaches() {
        this.mTempRenderBitmap = null;
    }

    public AnimatedDrawableFrameInfo getFrameInfoAt(int i) {
        return this.mFrameInfos[i];
    }

    public void renderFrame(int i, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        for (int iPrepareWithClosestCompositedFrame = isKeyFrame(i) ? i : prepareWithClosestCompositedFrame(i - 1, canvas); iPrepareWithClosestCompositedFrame < i; iPrepareWithClosestCompositedFrame++) {
            AnimatedDrawableFrameInfo animatedDrawableFrameInfo = this.mFrameInfos[iPrepareWithClosestCompositedFrame];
            AnimatedDrawableFrameInfo.DisposalMode disposalMode = animatedDrawableFrameInfo.mDisposalMode;
            if (disposalMode != AnimatedDrawableFrameInfo.DisposalMode.DISPOSE_TO_PREVIOUS) {
                if (animatedDrawableFrameInfo.mBlendMode == AnimatedDrawableFrameInfo.BlendMode.NO_BLEND) {
                    disposeToBackground(canvas, animatedDrawableFrameInfo);
                }
                renderFrameAt(iPrepareWithClosestCompositedFrame, canvas);
                if (disposalMode == AnimatedDrawableFrameInfo.DisposalMode.DISPOSE_TO_BACKGROUND) {
                    disposeToBackground(canvas, animatedDrawableFrameInfo);
                }
            }
        }
        AnimatedDrawableFrameInfo animatedDrawableFrameInfo2 = this.mFrameInfos[i];
        if (animatedDrawableFrameInfo2.mBlendMode == AnimatedDrawableFrameInfo.BlendMode.NO_BLEND) {
            disposeToBackground(canvas, animatedDrawableFrameInfo2);
        }
        renderFrameAt(i, canvas);
    }
}
