package com.taobao.phenix.animate;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.taobao.pexode.Pexode;
import com.taobao.pexode.animate.AnimatedDrawableFrameInfo;
import com.taobao.pexode.animate.AnimatedImage;
import com.taobao.pexode.common.AshmemBitmapFactory;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.rxm.consume.Consumer;
import com.taobao.rxm.schedule.ScheduleResultWrapper;
import com.taobao.rxm.schedule.ScheduledAction;
import com.taobao.rxm.schedule.Scheduler;
import com.taobao.tcommon.core.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AnimatedFramesBuffer {
    private static final int MAX_CACHE_SIZE = 5242880;
    private static final int MAX_FREE_SIZE = 2097152;
    private final SparseArray<CachedEntity> mCachedEntities;
    private SparseArray<Runnable> mDecodeFlights;
    private boolean mDecodeRunning;
    private final Scheduler mDecodeScheduler;
    private String mDrawableId;
    private AnimatedFrameCompositor mFrameCompositor;
    private final int mFrameCount;
    private List<Bitmap> mFreeBitmaps;
    private final int mImageHeight;
    private final int mImageWidth;
    private final int mMaxCacheCount;
    private final int mMaxFreeCount;
    private final ScheduledAction mWeakDecodeAction = new WeakDecodeAction(this);
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    public static class CachedEntity {
        private Bitmap bitmap;
        private int references = 0;

        public CachedEntity(Bitmap bitmap) {
            this.bitmap = bitmap;
        }

        public static /* synthetic */ int access$008(CachedEntity cachedEntity) {
            int i = cachedEntity.references;
            cachedEntity.references = i + 1;
            return i;
        }

        public static /* synthetic */ int access$010(CachedEntity cachedEntity) {
            int i = cachedEntity.references;
            cachedEntity.references = i - 1;
            return i;
        }
    }

    public static class WeakDecodeAction extends ScheduledAction {
        private WeakReference<AnimatedFramesBuffer> frameBufferRef;

        public WeakDecodeAction(AnimatedFramesBuffer animatedFramesBuffer) {
            super(1, null, null, false);
            this.frameBufferRef = new WeakReference<>(animatedFramesBuffer);
        }

        @Override // com.taobao.rxm.schedule.ScheduledAction
        public void run(Consumer consumer, ScheduleResultWrapper scheduleResultWrapper) {
            AnimatedFramesBuffer animatedFramesBuffer = this.frameBufferRef.get();
            if (animatedFramesBuffer != null) {
                animatedFramesBuffer.onDecodeActionRun();
            }
        }
    }

    public AnimatedFramesBuffer(AnimatedImage animatedImage, Scheduler scheduler, String str) {
        this.mDrawableId = str;
        int width = animatedImage.getWidth();
        this.mImageWidth = width;
        int height = animatedImage.getHeight();
        this.mImageHeight = height;
        this.mFrameCount = animatedImage.getFrameCount();
        int iMin = Math.min(6, Math.max(1, MAX_CACHE_SIZE / ((width * height) * 4)));
        this.mMaxCacheCount = iMin;
        int iMin2 = Math.min(3, Math.max(1, 2097152 / ((width * height) * 4)));
        this.mMaxFreeCount = iMin2;
        this.mDecodeScheduler = scheduler;
        this.mCachedEntities = new SparseArray<>(iMin);
        this.mFreeBitmaps = new ArrayList(iMin2);
        this.mDecodeFlights = new SparseArray<>(iMin);
        this.mFrameCompositor = new AnimatedFrameCompositor(animatedImage, this, str);
    }

    private boolean isInRange(int i, int i2, int i3) {
        if (i2 > i && i3 >= i && i3 < i2) {
            return true;
        }
        if (i2 <= i) {
            return i3 >= i || i3 < i2;
        }
        return false;
    }

    private CachedEntity newCachedEntityAt(int i) {
        Bitmap bitmapRemove;
        synchronized (this) {
            try {
                bitmapRemove = this.mFreeBitmaps.size() > 0 ? this.mFreeBitmaps.remove(0) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bitmapRemove == null && Pexode.isAshmemSupported()) {
            bitmapRemove = AshmemBitmapFactory.instance().newBitmapWithPin(this.mImageWidth, this.mImageHeight, Bitmap.Config.ARGB_8888);
        }
        if (bitmapRemove == null) {
            bitmapRemove = Bitmap.createBitmap(this.mImageWidth, this.mImageHeight, Bitmap.Config.ARGB_8888);
        }
        this.mFrameCompositor.renderFrame(i, bitmapRemove);
        return new CachedEntity(bitmapRemove);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDecodeActionRun() {
        int iKeyAt;
        Runnable runnableValueAt;
        boolean z;
        while (true) {
            synchronized (this) {
                try {
                    if (this.mDecodeFlights.size() <= 0) {
                        this.mDecodeRunning = false;
                        return;
                    } else {
                        iKeyAt = this.mDecodeFlights.keyAt(0);
                        runnableValueAt = this.mDecodeFlights.valueAt(0);
                        this.mDecodeFlights.removeAt(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (this) {
                z = this.mCachedEntities.get(iKeyAt) == null;
            }
            if (z) {
                CachedEntity cachedEntityNewCachedEntityAt = newCachedEntityAt(iKeyAt);
                synchronized (this) {
                    this.mCachedEntities.put(iKeyAt, cachedEntityNewCachedEntityAt);
                }
            }
            if (runnableValueAt != null) {
                this.mHandler.post(runnableValueAt);
            }
        }
    }

    private void recycleAsFreeBitmap(Bitmap bitmap) {
        if (this.mFreeBitmaps.size() >= this.mMaxFreeCount || bitmap == null || !bitmap.isMutable() || bitmap.getWidth() != this.mImageWidth || bitmap.getHeight() != this.mImageHeight || this.mFreeBitmaps.contains(bitmap)) {
            return;
        }
        this.mFreeBitmaps.add(bitmap);
    }

    public synchronized void dropCaches() {
        this.mFrameCompositor.dropCaches();
        this.mDecodeFlights.clear();
        this.mCachedEntities.clear();
        this.mFreeBitmaps.clear();
        UnitedLog.d("AnimatedImage", "%s dropped frame caches", this.mDrawableId);
    }

    public synchronized void freeBitmap(Bitmap bitmap) {
        try {
            int size = this.mCachedEntities.size();
            int i = 0;
            while (i < size) {
                CachedEntity cachedEntityValueAt = this.mCachedEntities.valueAt(i);
                if (cachedEntityValueAt != null && cachedEntityValueAt.bitmap == bitmap) {
                    CachedEntity.access$010(cachedEntityValueAt);
                    break;
                }
                i++;
            }
            if (i == size) {
                recycleAsFreeBitmap(bitmap);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Bitmap getCachedBitmapAt(int i) {
        CachedEntity cachedEntity = this.mCachedEntities.get(i);
        if (cachedEntity == null) {
            return null;
        }
        CachedEntity.access$008(cachedEntity);
        return cachedEntity.bitmap;
    }

    public synchronized void startCacheFrom(int i, int i2, Runnable runnable) {
        try {
            Preconditions.checkArgument(i >= 0);
            Preconditions.checkArgument(i2 > 0);
            int i3 = this.mMaxCacheCount;
            if (i2 > i3) {
                i2 = i3;
            }
            int iMax = this.mFrameCompositor.getFrameInfoAt(i).mDisposalMode == AnimatedDrawableFrameInfo.DisposalMode.DISPOSE_TO_PREVIOUS ? Math.max(0, i - 1) : i;
            int i4 = iMax;
            while (true) {
                if (i4 < 0) {
                    i4 = -1;
                    break;
                } else if (this.mCachedEntities.get(i4) != null) {
                    break;
                } else {
                    i4--;
                }
            }
            int i5 = (iMax + i2) % this.mFrameCount;
            int i6 = 0;
            while (i6 < this.mCachedEntities.size()) {
                int iKeyAt = this.mCachedEntities.keyAt(i6);
                if (iKeyAt == i4 || isInRange(iMax, i5, iKeyAt)) {
                    i6++;
                } else {
                    CachedEntity cachedEntityValueAt = this.mCachedEntities.valueAt(i6);
                    this.mCachedEntities.removeAt(i6);
                    if (cachedEntityValueAt != null && cachedEntityValueAt.references <= 0) {
                        recycleAsFreeBitmap(cachedEntityValueAt.bitmap);
                    }
                }
            }
            int i7 = 0;
            while (i7 < this.mDecodeFlights.size()) {
                if (isInRange(iMax, i2, this.mDecodeFlights.keyAt(i7))) {
                    i7++;
                } else {
                    this.mDecodeFlights.removeAt(i7);
                }
            }
            for (int i8 = 0; i8 < i2; i8++) {
                int i9 = (iMax + i8) % this.mFrameCount;
                if (this.mCachedEntities.get(i9) != null) {
                    if (i == i9) {
                        this.mHandler.post(runnable);
                    }
                } else if (i == i9) {
                    this.mDecodeFlights.put(i9, runnable);
                } else {
                    this.mDecodeFlights.put(i9, null);
                }
            }
            if (!this.mDecodeRunning) {
                this.mDecodeRunning = true;
                this.mDecodeScheduler.schedule(this.mWeakDecodeAction);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void startCacheFrom(int i, Runnable runnable) {
        startCacheFrom(i, this.mMaxCacheCount, runnable);
    }
}
