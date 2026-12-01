package com.taobao.phenix.request;

import android.text.TextUtils;
import aq0.a0;
import com.taobao.phenix.builder.SchedulerBuilder;
import com.taobao.phenix.cache.CacheKeyInspector;
import com.taobao.phenix.common.SizeUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImageUriInfo {
    private static final int[] LEVEL_MODEL_SIZES = {10, 30, 60, 100, 200, 300, 500, 800, 1100, SchedulerBuilder.DEFAULT_PATIENCE_CAPACITY};
    private int mBaseCacheCatalog;
    private final CacheKeyInspector mCacheKeyInspector;
    private String mDiskCacheKey;
    private int mMaxViewHeight;
    private int mMaxViewWidth;
    private String mMemoryCacheKey;
    private String mMemoryCacheKeySuffix;
    private String mRequestPath;
    private final SchemeInfo mSchemeInfo;

    public ImageUriInfo(String str, CacheKeyInspector cacheKeyInspector) {
        this.mCacheKeyInspector = cacheKeyInspector;
        this.mRequestPath = str;
        if (str == null) {
            this.mSchemeInfo = new SchemeInfo(1);
            return;
        }
        SchemeInfo schemeInfo = SchemeInfo.parse(str);
        this.mSchemeInfo = schemeInfo;
        if (schemeInfo.isNetworkUri() && schemeInfo.isCdnSize) {
            this.mBaseCacheCatalog = SizeUtil.mergeWH(schemeInfo.width, schemeInfo.height);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0044  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    private int findBestLevel(int i) {
        int[] iArr;
        int i2;
        int length = LEVEL_MODEL_SIZES.length;
        int i3 = length / 2;
        byte b = -1;
        while (i3 >= 0 && i3 < length) {
            int i4 = LEVEL_MODEL_SIZES[i3];
            if (i > i4) {
                if (b >= 0) {
                    if (b == 2) {
                        break;
                    }
                } else {
                    b = 1;
                }
                i3++;
            } else {
                if (i >= i4) {
                    break;
                }
                if (b >= 0) {
                    if (b == 1) {
                        break;
                    }
                } else {
                    b = 2;
                }
                i3--;
            }
        }
        if (i3 < 0) {
            i3 = 0;
        } else if (i3 >= length) {
            i3 = length - 1;
        } else if (b == 1) {
            int[] iArr2 = LEVEL_MODEL_SIZES;
            if (i <= (iArr2[i3 - 1] + iArr2[i3]) / 2) {
                i3--;
            } else if (b == 2) {
                iArr = LEVEL_MODEL_SIZES;
                i2 = i3 + 1;
                if (i > (iArr[i3] + iArr[i2]) / 2) {
                    i3 = i2;
                }
            }
        } else if (b == 2) {
            iArr = LEVEL_MODEL_SIZES;
            i2 = i3 + 1;
            if (i > (iArr[i3] + iArr[i2]) / 2) {
                i3 = i2;
            }
        }
        return LEVEL_MODEL_SIZES[i3];
    }

    public void addMemoryCacheKeySuffix(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mMemoryCacheKeySuffix == null) {
            this.mMemoryCacheKeySuffix = str;
        } else {
            this.mMemoryCacheKeySuffix = a0.b(new StringBuilder(), this.mMemoryCacheKeySuffix, str);
        }
    }

    public boolean containsCdnSize() {
        return this.mSchemeInfo.isCdnSize;
    }

    public CacheKeyInspector getCacheKeyInspector() {
        return this.mCacheKeyInspector;
    }

    public int getDiskCacheCatalog() {
        CacheKeyInspector cacheKeyInspector = this.mCacheKeyInspector;
        return cacheKeyInspector != null ? cacheKeyInspector.inspectDiskCacheCatalog(this.mRequestPath, this.mBaseCacheCatalog) : this.mBaseCacheCatalog;
    }

    public String getDiskCacheKey() {
        if (this.mDiskCacheKey == null) {
            String str = this.mSchemeInfo.baseName;
            StringBuilder sb = str != null ? new StringBuilder(str) : new StringBuilder();
            sb.append(this.mSchemeInfo.extension);
            String string = sb.toString();
            this.mDiskCacheKey = string;
            CacheKeyInspector cacheKeyInspector = this.mCacheKeyInspector;
            if (cacheKeyInspector != null) {
                this.mDiskCacheKey = cacheKeyInspector.inspectDiskCacheKey(this.mRequestPath, string);
            }
        }
        return this.mDiskCacheKey;
    }

    public int getHeight() {
        return this.mSchemeInfo.height;
    }

    public String getImageExtension() {
        return this.mSchemeInfo.extension;
    }

    public String getMemoryCacheKey() {
        int i;
        if (this.mMemoryCacheKey == null) {
            String str = this.mSchemeInfo.baseName;
            StringBuilder sb = str != null ? new StringBuilder(str) : new StringBuilder();
            int i2 = this.mBaseCacheCatalog;
            if (i2 != 0 || ((i = this.mMaxViewWidth) == 0 && this.mMaxViewHeight == 0)) {
                sb.append(i2);
            } else {
                sb.append(SizeUtil.mergeWH(findBestLevel(i), findBestLevel(this.mMaxViewHeight)));
            }
            String string = sb.toString();
            this.mMemoryCacheKey = string;
            CacheKeyInspector cacheKeyInspector = this.mCacheKeyInspector;
            if (cacheKeyInspector != null) {
                this.mMemoryCacheKey = cacheKeyInspector.inspectMemoryCacheKey(this.mRequestPath, string);
            }
            if (this.mMemoryCacheKey != null && this.mMemoryCacheKeySuffix != null) {
                this.mMemoryCacheKey += this.mMemoryCacheKeySuffix;
            }
        }
        return this.mMemoryCacheKey;
    }

    public String getPath() {
        return this.mRequestPath;
    }

    public int getQuality() {
        return this.mSchemeInfo.quality;
    }

    public SchemeInfo getSchemeInfo() {
        return this.mSchemeInfo;
    }

    public int getWidth() {
        return this.mSchemeInfo.width;
    }

    public boolean isLocalUri() {
        return this.mSchemeInfo.isLocalUri();
    }

    public void setMaxViewSize(int i, int i2) {
        this.mMaxViewWidth = i;
        this.mMaxViewHeight = i2;
    }

    public String toString() {
        return "path: " + this.mRequestPath + "\nscheme info: " + this.mSchemeInfo + "\nbase cache catalog: " + getDiskCacheCatalog() + "\nmemory cache key: " + getMemoryCacheKey() + "\ndisk cache key: " + getDiskCacheKey() + "\ndisk cache catalog: " + getDiskCacheCatalog();
    }
}
