package com.taobao.phenix.cache.memory;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;
import aq0.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PassableBitmapDrawable extends BitmapDrawable {
    private Rect mBitmapPadding;
    private int mDiskCacheCatalog;
    private String mDiskCacheKey;
    private int mDiskPriority;
    private boolean mFromDisk;
    private boolean mFromMemory;
    private boolean mFromSecondary;
    private boolean mIsNinePatch;
    private String mMemoryCacheKey;

    public PassableBitmapDrawable(Resources resources, Bitmap bitmap, Rect rect, String str, String str2, int i12, int i13) {
        super(resources, bitmap);
        this.mBitmapPadding = rect;
        this.mIsNinePatch = (bitmap == null || bitmap.getNinePatchChunk() == null || !NinePatch.isNinePatchChunk(bitmap.getNinePatchChunk())) ? false : true;
        init(str, str2, i12, i13);
    }

    private void init(String str, String str2, int i12, int i13) {
        this.mMemoryCacheKey = str;
        this.mDiskCacheKey = str2;
        this.mDiskCacheCatalog = i12;
        this.mDiskPriority = i13;
    }

    public NinePatchDrawable convert2NinePatchDrawable() {
        if (!this.mIsNinePatch) {
            return null;
        }
        Bitmap bitmap = getBitmap();
        byte[] ninePatchChunk = bitmap.getNinePatchChunk();
        Rect rect = this.mBitmapPadding;
        if (rect == null) {
            rect = new Rect();
        }
        return new NinePatchDrawable(bitmap, ninePatchChunk, rect, null);
    }

    public void fromDisk(boolean z12) {
        this.mFromDisk = z12;
    }

    public void fromMemory(boolean z12) {
        this.mFromMemory = z12;
    }

    public void fromSecondary(boolean z12) {
        this.mFromSecondary = z12;
    }

    public int getDiskCacheCatalog() {
        return this.mDiskCacheCatalog;
    }

    public String getDiskCacheKey() {
        return this.mDiskCacheKey;
    }

    public int getDiskPriority() {
        return this.mDiskPriority;
    }

    public String getMemoryCacheKey() {
        return this.mMemoryCacheKey;
    }

    public boolean isFromDisk() {
        return this.mFromDisk;
    }

    public boolean isFromMemory() {
        return this.mFromMemory;
    }

    public boolean isFromSecondary() {
        return this.mFromSecondary;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("(");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(", key@");
        return a0.b(sb2, this.mMemoryCacheKey, ")");
    }

    public PassableBitmapDrawable(String str, String str2, int i12, int i13) {
        init(str, str2, i12, i13);
    }
}
