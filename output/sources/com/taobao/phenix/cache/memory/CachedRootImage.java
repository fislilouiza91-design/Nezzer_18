package com.taobao.phenix.cache.memory;

import android.content.res.Resources;
import aq0.a0;
import com.taobao.phenix.common.UnitedLog;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class CachedRootImage implements ReleasableReferenceListener {
    private final int mDiskCacheCatalog;
    private final String mDiskCacheKey;
    private final int mDiskPriority;
    private boolean mIsReferenceDirty;
    private final String mMemoryCacheKey;
    private boolean mRecycled;
    private final Set<Integer> mReleasableReferenceSet = new HashSet(2);
    private boolean mReleasedFromCache;

    public CachedRootImage(String str, String str2, int i12, int i13) {
        this.mMemoryCacheKey = str;
        this.mDiskCacheKey = str2;
        this.mDiskCacheCatalog = i12;
        this.mDiskPriority = i13;
    }

    private synchronized void addReference(PassableBitmapDrawable passableBitmapDrawable) {
        if (passableBitmapDrawable == null) {
            return;
        }
        try {
            if (this.mRecycled) {
                this.mRecycled = false;
                onChange2NotRecycled();
            }
            if (this.mIsReferenceDirty) {
                return;
            }
            if (passableBitmapDrawable instanceof ReleasableBitmapDrawable) {
                Set<Integer> set = this.mReleasableReferenceSet;
                Integer numValueOf = Integer.valueOf(passableBitmapDrawable.hashCode());
                if (set.contains(numValueOf)) {
                    this.mIsReferenceDirty = true;
                    UnitedLog.w(ImageCacheAndPool.TAG_RECYCLE, "references dirty now(last releasable drawable same with the hash is lost), refer=%d, image=%s, drawable=%s", Integer.valueOf(this.mReleasableReferenceSet.size()), this, passableBitmapDrawable);
                } else {
                    this.mReleasableReferenceSet.add(numValueOf);
                    ((ReleasableBitmapDrawable) passableBitmapDrawable).setReleasableReferenceListener(this);
                }
            } else {
                this.mIsReferenceDirty = true;
            }
            UnitedLog.d(ImageCacheAndPool.TAG_RECYCLE, "image reference added, isDirty=%b, refer=%d, image=%s, drawable=%s", Boolean.valueOf(this.mIsReferenceDirty), Integer.valueOf(this.mReleasableReferenceSet.size()), this, passableBitmapDrawable);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void recycleIfPossible() {
        if (this.mRecycled || this.mIsReferenceDirty || !this.mReleasedFromCache || this.mReleasableReferenceSet.size() != 0) {
            return;
        }
        onCanBeRecycled();
        this.mRecycled = true;
    }

    public String getMemoryCacheKey() {
        return this.mMemoryCacheKey;
    }

    public abstract int getSize();

    public abstract PassableBitmapDrawable newBitmapDrawable(String str, String str2, int i12, int i13, boolean z12, Resources resources);

    public PassableBitmapDrawable newImageDrawableWith(boolean z12, Resources resources) {
        PassableBitmapDrawable passableBitmapDrawableNewBitmapDrawable = newBitmapDrawable(this.mMemoryCacheKey, this.mDiskCacheKey, this.mDiskCacheCatalog, this.mDiskPriority, z12, resources);
        addReference(passableBitmapDrawableNewBitmapDrawable);
        return passableBitmapDrawableNewBitmapDrawable;
    }

    public void onCanBeRecycled() {
    }

    public void onChange2NotRecycled() {
    }

    @Override // com.taobao.phenix.cache.memory.ReleasableReferenceListener
    public synchronized void onReferenceDowngrade2Passable(ReleasableBitmapDrawable releasableBitmapDrawable) {
        if (releasableBitmapDrawable == null) {
            return;
        }
        this.mIsReferenceDirty = true;
        releasableBitmapDrawable.setReleasableReferenceListener(null);
        this.mReleasableReferenceSet.remove(Integer.valueOf(releasableBitmapDrawable.hashCode()));
        UnitedLog.d(ImageCacheAndPool.TAG_RECYCLE, "image reference downgraded to passable, isDirty=%b, refer=%d, image=%s, drawable=%s", Boolean.valueOf(this.mIsReferenceDirty), Integer.valueOf(this.mReleasableReferenceSet.size()), this, releasableBitmapDrawable);
    }

    @Override // com.taobao.phenix.cache.memory.ReleasableReferenceListener
    public synchronized void onReferenceReleased(ReleasableBitmapDrawable releasableBitmapDrawable) {
        if (releasableBitmapDrawable == null) {
            return;
        }
        this.mReleasableReferenceSet.remove(Integer.valueOf(releasableBitmapDrawable.hashCode()));
        UnitedLog.d(ImageCacheAndPool.TAG_RECYCLE, "image reference released, isDirty=%b, refer=%d, image=%s, drawable=%s", Boolean.valueOf(this.mIsReferenceDirty), Integer.valueOf(this.mReleasableReferenceSet.size()), this, releasableBitmapDrawable);
        recycleIfPossible();
    }

    public synchronized void releaseFromCache(boolean z12) {
        try {
            if (this.mRecycled && !z12) {
                this.mRecycled = false;
                onChange2NotRecycled();
            }
            this.mReleasedFromCache = z12;
            UnitedLog.d(ImageCacheAndPool.TAG_RECYCLE, "release from cache, result=%b, isDirty=%b, refer=%d, image=%s", Boolean.valueOf(z12), Boolean.valueOf(this.mIsReferenceDirty), Integer.valueOf(this.mReleasableReferenceSet.size()), this);
            recycleIfPossible();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void removeFromCache() {
        this.mIsReferenceDirty = true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(", key@");
        return a0.b(sb2, this.mMemoryCacheKey, ")");
    }
}
