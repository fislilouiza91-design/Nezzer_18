package com.taobao.phenix.animate;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.taobao.pexode.animate.AnimatedImage;
import com.taobao.phenix.cache.memory.PassableBitmapDrawable;
import com.taobao.phenix.chain.DefaultSchedulerSupplier;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.intf.Phenix;
import com.taobao.rxm.schedule.SchedulerSupplier;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AnimatedImageDrawable extends PassableBitmapDrawable {
    private static final int CHOREOGRAPHER_SUBTRACT_FRAME_DELAY = 10;
    private static final int FRAME_DURATION_MS_FOR_MIN = 100;
    private static final int MIN_FRAME_DURATION_MS = 11;
    private static final int TIMEOUT_FOR_DRAW_MS = 1000;
    private static SchedulerSupplier sOneSchedulerSupplier;
    private int[] mAccruedFrameDurations;
    private boolean mAllowPlaying;
    private AnimatedFramesBuffer mAnimatedFramesBuffer;
    private int mCurrAbsFrameNum;
    private int mCurrRelFrameNum;
    private final int mDurationMs;
    private final int mFrameCount;
    private int[] mFrameDurations;
    private final Handler mHandler;
    private final int mImageHeight;
    private final int mImageWidth;
    private final Runnable mInvalidateTask;
    private boolean mIsPaused;
    private int mLastFrameAbsNum;
    private int mLoopCountAtLastPause;
    private AnimatedLoopListener mLoopListener;
    private int mMaxLoopCount;
    private final Runnable mNextFrameTask;
    private long mNextFrameTaskMs;
    private Bitmap mRenderingBitmap;
    private int mStartFrameMustBeRendered;
    private final Runnable mStartTask;
    private long mStartTimeMs;
    private final Runnable mTimeout4DrawTask;
    private boolean mWaitingForUpdate;

    public static class WeakFrameTask implements Runnable {
        public static final int INVALIDATE_TYPE = 2;
        public static final int NEXT_TYPE = 1;
        public static final int START_TYPE = 0;
        public static final int TIMEOUT_FOR_DRAW_TYPE = 3;
        private WeakReference<AnimatedImageDrawable> drawableRef;
        private int type;

        public WeakFrameTask(AnimatedImageDrawable animatedImageDrawable, int i12) {
            this.drawableRef = new WeakReference<>(animatedImageDrawable);
            this.type = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            AnimatedImageDrawable animatedImageDrawable = this.drawableRef.get();
            if (animatedImageDrawable != null) {
                int i12 = this.type;
                if (i12 == 0) {
                    animatedImageDrawable.onStart();
                    return;
                }
                if (i12 == 1) {
                    animatedImageDrawable.onNextFrame();
                } else if (i12 == 2) {
                    animatedImageDrawable.doInvalidateSelf();
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    animatedImageDrawable.onTimeout4Draw();
                }
            }
        }
    }

    public AnimatedImageDrawable(AnimatedImage animatedImage) {
        this(null, null, 0, 0, animatedImage);
    }

    private int accrueAndFixDurations() {
        this.mAccruedFrameDurations = new int[this.mFrameCount];
        int i12 = 0;
        for (int i13 = 0; i13 < this.mFrameCount; i13++) {
            int[] iArr = this.mFrameDurations;
            if (iArr[i13] < 11) {
                iArr[i13] = 100;
            }
            this.mAccruedFrameDurations[i13] = i12;
            i12 += iArr[i13];
        }
        return i12;
    }

    private void computeAndScheduleNextFrame(boolean z12, boolean z13) {
        if (this.mDurationMs == 0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j12 = jUptimeMillis - this.mStartTimeMs;
        int i12 = this.mDurationMs;
        int i13 = (int) (j12 / ((long) i12));
        int i14 = (int) (j12 % ((long) i12));
        int frameNumWithTimestamp = getFrameNumWithTimestamp(i14);
        boolean z14 = this.mCurrRelFrameNum != frameNumWithTimestamp;
        this.mCurrRelFrameNum = frameNumWithTimestamp;
        int i15 = this.mFrameCount;
        this.mCurrAbsFrameNum = (i13 * i15) + frameNumWithTimestamp;
        if (z12) {
            if (z14) {
                UnitedLog.d("AnimatedImage", "%s schedule next frame changed to %d, drawing=%b, now=%d", this, Integer.valueOf(frameNumWithTimestamp), Boolean.valueOf(z13), Long.valueOf(jUptimeMillis));
                doInvalidateSelf();
                return;
            }
            int i16 = (this.mAccruedFrameDurations[frameNumWithTimestamp] + this.mFrameDurations[frameNumWithTimestamp]) - i14;
            int i17 = (frameNumWithTimestamp + 1) % i15;
            long j13 = ((long) i16) + jUptimeMillis + 10;
            long j14 = this.mNextFrameTaskMs;
            if (j14 == -1 || j14 > j13) {
                UnitedLog.d("AnimatedImage", "%s schedule next frame=%d at %d[last:%d], drawing=%b, now=%d", this, Integer.valueOf(i17), Long.valueOf(j13), Long.valueOf(this.mNextFrameTaskMs), Boolean.valueOf(z13), Long.valueOf(jUptimeMillis));
                unscheduleSelf(this.mNextFrameTask);
                scheduleSelf(this.mNextFrameTask, j13);
                this.mNextFrameTaskMs = j13;
            }
        }
    }

    private void doEnd() {
        this.mLoopCountAtLastPause = 0;
        this.mAnimatedFramesBuffer.dropCaches();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doInvalidateSelf() {
        this.mWaitingForUpdate = true;
        this.mHandler.removeCallbacks(this.mTimeout4DrawTask);
        this.mHandler.postDelayed(this.mTimeout4DrawTask, 1000L);
        invalidateSelf();
    }

    private int getFrameNumWithTimestamp(int i12) {
        int iBinarySearch = Arrays.binarySearch(this.mAccruedFrameDurations, i12);
        return iBinarySearch < 0 ? (-iBinarySearch) - 2 : iBinarySearch;
    }

    private boolean updateRenderingBitmap(int i12, int i13) {
        Bitmap cachedBitmapAt = this.mAnimatedFramesBuffer.getCachedBitmapAt(i12);
        if (cachedBitmapAt == null) {
            return false;
        }
        Bitmap bitmap = this.mRenderingBitmap;
        if (bitmap != null) {
            this.mAnimatedFramesBuffer.freeBitmap(bitmap);
        }
        this.mRenderingBitmap = cachedBitmapAt;
        int i14 = this.mLastFrameAbsNum;
        if (i13 - i14 > 1) {
            UnitedLog.w("AnimatedImage", "%s dropped %d frames", this, Integer.valueOf((i13 - i14) - 1));
        }
        this.mLastFrameAbsNum = i13;
        return true;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Runnable runnable;
        int i12;
        int i13;
        AnimatedLoopListener animatedLoopListener;
        UnitedLog.d("AnimatedImage", "%s start to draw, waiting=%b, playing=%b", this, Boolean.valueOf(this.mWaitingForUpdate), Boolean.valueOf(this.mAllowPlaying));
        this.mHandler.removeCallbacks(this.mTimeout4DrawTask);
        if (this.mWaitingForUpdate && (this.mAllowPlaying || this.mRenderingBitmap == null)) {
            this.mWaitingForUpdate = false;
            try {
                if (this.mStartFrameMustBeRendered >= 0) {
                    this.mStartTimeMs = SystemClock.uptimeMillis() - ((long) this.mAccruedFrameDurations[this.mStartFrameMustBeRendered]);
                }
                computeAndScheduleNextFrame(false, true);
                int i14 = this.mCurrRelFrameNum;
                int i15 = this.mCurrAbsFrameNum;
                int i16 = this.mLastFrameAbsNum;
                boolean zUpdateRenderingBitmap = updateRenderingBitmap(i14, i15);
                UnitedLog.d("AnimatedImage", "%s drew frame=%d|%d, success=%B", this, Integer.valueOf(i14), Integer.valueOf(i15), Boolean.valueOf(zUpdateRenderingBitmap));
                if (zUpdateRenderingBitmap) {
                    boolean z12 = this.mStartFrameMustBeRendered == i14;
                    if (z12) {
                        this.mStartFrameMustBeRendered = -1;
                    }
                    int i17 = this.mLoopCountAtLastPause;
                    int i18 = this.mFrameCount;
                    int i19 = ((i15 + 1) / i18) + i17;
                    boolean z13 = i19 != ((i16 + 1) / i18) + i17;
                    if ((!((z12 && i17 == 0 && i15 == 0) || z13) || (animatedLoopListener = this.mLoopListener) == null || animatedLoopListener.onLoopCompleted(i19, this.mMaxLoopCount)) && (!z13 || (i13 = this.mMaxLoopCount) == 0 || i19 < i13)) {
                        computeAndScheduleNextFrame(true, true);
                    } else {
                        this.mAllowPlaying = false;
                    }
                    if (!this.mAllowPlaying) {
                        doEnd();
                    }
                }
                boolean z14 = this.mAllowPlaying;
                if (z14 || this.mRenderingBitmap == null) {
                    if (zUpdateRenderingBitmap) {
                        runnable = null;
                        i12 = 1;
                    } else {
                        runnable = this.mInvalidateTask;
                        i12 = 0;
                    }
                    if (z14) {
                        this.mAnimatedFramesBuffer.startCacheFrom((i14 + i12) % this.mFrameCount, runnable);
                    } else {
                        this.mAnimatedFramesBuffer.startCacheFrom((i14 + i12) % this.mFrameCount, 1, runnable);
                    }
                }
            } catch (Throwable th2) {
                UnitedLog.e("AnimatedImage", "%s frame render error=%s", this, th2);
            }
        }
        Bitmap bitmap = this.mRenderingBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, getBounds(), (Paint) null);
        }
    }

    public int getDurationMs() {
        return this.mDurationMs;
    }

    public int getFrameCount() {
        return this.mFrameCount;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mImageHeight;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mImageWidth;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean isPlaying() {
        return this.mAllowPlaying;
    }

    public void onNextFrame() {
        this.mNextFrameTaskMs = -1L;
        if (!this.mAllowPlaying || this.mDurationMs == 0 || this.mFrameCount <= 1) {
            return;
        }
        computeAndScheduleNextFrame(true, false);
    }

    public void onStart() {
        if (this.mAllowPlaying) {
            if (this.mIsPaused) {
                this.mStartFrameMustBeRendered = this.mCurrRelFrameNum;
            } else {
                this.mCurrRelFrameNum = 0;
                this.mCurrAbsFrameNum = 0;
                this.mStartFrameMustBeRendered = 0;
            }
            doInvalidateSelf();
        }
    }

    public void onTimeout4Draw() {
        unscheduleSelf(this.mNextFrameTask);
        this.mNextFrameTaskMs = -1L;
        this.mStartFrameMustBeRendered = 0;
        this.mLastFrameAbsNum = 0;
        this.mRenderingBitmap = null;
        doEnd();
        UnitedLog.d("AnimatedImage", "%s timeout for draw, maybe terminate", this);
    }

    public void pause() {
        pause(true);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i12) {
        invalidateSelf();
    }

    public void setAnimatedLoopListener(AnimatedLoopListener animatedLoopListener) {
        this.mLoopListener = animatedLoopListener;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        invalidateSelf();
    }

    public void setMaxLoopCount(int i12) {
        this.mMaxLoopCount = i12;
    }

    public void start() {
        if (this.mDurationMs == 0 || this.mFrameCount <= 1) {
            return;
        }
        this.mAllowPlaying = true;
        scheduleSelf(this.mStartTask, SystemClock.uptimeMillis());
    }

    public void stop() {
        this.mIsPaused = false;
        this.mAllowPlaying = false;
        doEnd();
    }

    @Override // com.taobao.phenix.cache.memory.PassableBitmapDrawable
    public String toString() {
        return "AnimatedImageDrawable(" + Integer.toHexString(hashCode()) + ", key@" + getMemoryCacheKey() + ")";
    }

    public AnimatedImageDrawable(String str, String str2, int i12, int i13, AnimatedImage animatedImage) {
        super(str, str2, i12, i13);
        this.mStartTask = new WeakFrameTask(this, 0);
        this.mNextFrameTask = new WeakFrameTask(this, 1);
        this.mInvalidateTask = new WeakFrameTask(this, 2);
        this.mTimeout4DrawTask = new WeakFrameTask(this, 3);
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mImageWidth = animatedImage.getWidth();
        this.mImageHeight = animatedImage.getHeight();
        this.mFrameDurations = animatedImage.getFrameDurations();
        this.mMaxLoopCount = animatedImage.getLoopCount();
        this.mFrameCount = animatedImage.getFrameCount();
        this.mStartFrameMustBeRendered = 0;
        this.mLoopCountAtLastPause = 0;
        this.mNextFrameTaskMs = -1L;
        this.mWaitingForUpdate = true;
        this.mAllowPlaying = true;
        this.mDurationMs = accrueAndFixDurations();
        SchedulerSupplier schedulerSupplierUsedInProducer = Phenix.instance().getSchedulerSupplierUsedInProducer();
        if (schedulerSupplierUsedInProducer == null) {
            synchronized (AnimatedImageDrawable.class) {
                try {
                    if (sOneSchedulerSupplier == null) {
                        sOneSchedulerSupplier = new DefaultSchedulerSupplier(null, 0, 3, 8, 5, 1500, 3, 0, 0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            schedulerSupplierUsedInProducer = sOneSchedulerSupplier;
        }
        this.mAnimatedFramesBuffer = new AnimatedFramesBuffer(animatedImage, schedulerSupplierUsedInProducer.forDecode(), toString());
    }

    public void pause(boolean z12) {
        this.mIsPaused = true;
        this.mAllowPlaying = false;
        if (z12) {
            this.mAnimatedFramesBuffer.dropCaches();
        }
        this.mLoopCountAtLastPause = ((this.mCurrAbsFrameNum + 1) / this.mFrameCount) + this.mLoopCountAtLastPause;
    }
}
