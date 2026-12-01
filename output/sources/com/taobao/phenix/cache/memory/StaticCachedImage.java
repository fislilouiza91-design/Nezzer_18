package com.taobao.phenix.cache.memory;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.taobao.phenix.common.SizeUtil;
import com.taobao.phenix.common.UnitedLog;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class StaticCachedImage extends CachedRootImage {
    private static final Map<Bitmap, Map<StaticCachedImage, Boolean>> bitmapGlobalMaps = new WeakHashMap(300);
    final Bitmap bitmap;
    final Rect bitmapPadding;
    private StaticImageRecycleListener mRecycleListener;

    public interface StaticImageRecycleListener {
        void recycle(StaticCachedImage staticCachedImage);
    }

    public StaticCachedImage(Bitmap bitmap, Rect rect, String str, String str2, int i12, int i13) {
        super(str, str2, i12, i13);
        this.bitmap = bitmap;
        this.bitmapPadding = rect;
        addBitmapGlobalReference();
        UnitedLog.d(ImageCacheAndPool.TAG_RECYCLE, "new image=%s", this);
    }

    private void addBitmapGlobalReference() {
        Map<Bitmap, Map<StaticCachedImage, Boolean>> map = bitmapGlobalMaps;
        synchronized (map) {
            try {
                Map<StaticCachedImage, Boolean> weakHashMap = map.get(this.bitmap);
                if (weakHashMap == null) {
                    weakHashMap = new WeakHashMap<>(1);
                    map.put(this.bitmap, weakHashMap);
                }
                weakHashMap.put(this, Boolean.TRUE);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public int getSize() {
        return SizeUtil.getBitmapSize(this.bitmap);
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public PassableBitmapDrawable newBitmapDrawable(String str, String str2, int i12, int i13, boolean z12, Resources resources) {
        return z12 ? new ReleasableBitmapDrawable(resources, this.bitmap, this.bitmapPadding, str, str2, i12, i13) : new PassableBitmapDrawable(resources, this.bitmap, this.bitmapPadding, str, str2, i12, i13);
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public void onCanBeRecycled() {
        StaticImageRecycleListener staticImageRecycleListener;
        boolean z12 = true;
        boolean z13 = false;
        Map<Bitmap, Map<StaticCachedImage, Boolean>> map = bitmapGlobalMaps;
        synchronized (map) {
            try {
                Map<StaticCachedImage, Boolean> map2 = map.get(this.bitmap);
                if (map2 != null) {
                    map2.remove(this);
                    int size = map2.size();
                    if (size == 0) {
                        map.remove(this.bitmap);
                        UnitedLog.d(ImageCacheAndPool.TAG_RECYCLE, "bitmap in the image can be recycled now, image=%s", this);
                    } else {
                        UnitedLog.w(ImageCacheAndPool.TAG_RECYCLE, "cannot recycled the image(bitmap referenced by %d image still), image=%s", Integer.valueOf(size), this);
                        z12 = false;
                    }
                    z13 = z12;
                } else {
                    UnitedLog.w(ImageCacheAndPool.TAG_RECYCLE, "cannot recycled the image(bitmap has been recycled ever), image=%s", this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z13 || (staticImageRecycleListener = this.mRecycleListener) == null) {
            return;
        }
        staticImageRecycleListener.recycle(this);
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public void onChange2NotRecycled() {
        UnitedLog.d(ImageCacheAndPool.TAG_RECYCLE, "image change to not recycled, image=%s", this);
        addBitmapGlobalReference();
    }

    public StaticCachedImage setStaticImageRecycleListener(StaticImageRecycleListener staticImageRecycleListener) {
        this.mRecycleListener = staticImageRecycleListener;
        return this;
    }

    @Override // com.taobao.phenix.cache.memory.CachedRootImage
    public String toString() {
        return "StaticCachedImage(" + Integer.toHexString(hashCode()) + ", bmp@" + this.bitmap + ", key@" + getMemoryCacheKey() + ")";
    }
}
