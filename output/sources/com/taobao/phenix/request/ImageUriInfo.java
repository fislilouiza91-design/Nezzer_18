package com.taobao.phenix.request;

import android.text.TextUtils;
import aq0.a0;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.phenix.cache.CacheKeyInspector;
import com.taobao.phenix.common.SizeUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImageUriInfo {
    private static final int[] LEVEL_MODEL_SIZES = {10, 30, 60, 100, 200, 300, 500, SecExceptionCode.SEC_ERROR_PKG_VALID, SecExceptionCode.SEC_ERROR_OPENSDK, 1500};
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
    private int findBestLevel(int i12) {
        int[] iArr;
        int i13;
        int length = LEVEL_MODEL_SIZES.length;
        int i14 = length / 2;
        byte b12 = -1;
        while (i14 >= 0 && i14 < length) {
            int i15 = LEVEL_MODEL_SIZES[i14];
            if (i12 > i15) {
                if (b12 >= 0) {
                    if (b12 == 2) {
                        break;
                    }
                } else {
                    b12 = 1;
                }
                i14++;
            } else {
                if (i12 >= i15) {
                    break;
                }
                if (b12 >= 0) {
                    if (b12 == 1) {
                        break;
                    }
                } else {
                    b12 = 2;
                }
                i14--;
            }
        }
        if (i14 < 0) {
            i14 = 0;
        } else if (i14 >= length) {
            i14 = length - 1;
        } else if (b12 == 1) {
            int[] iArr2 = LEVEL_MODEL_SIZES;
            if (i12 <= (iArr2[i14 - 1] + iArr2[i14]) / 2) {
                i14--;
            } else if (b12 == 2) {
                iArr = LEVEL_MODEL_SIZES;
                i13 = i14 + 1;
                if (i12 > (iArr[i14] + iArr[i13]) / 2) {
                    i14 = i13;
                }
            }
        } else if (b12 == 2) {
            iArr = LEVEL_MODEL_SIZES;
            i13 = i14 + 1;
            if (i12 > (iArr[i14] + iArr[i13]) / 2) {
                i14 = i13;
            }
        }
        return LEVEL_MODEL_SIZES[i14];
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
            StringBuilder sb2 = str != null ? new StringBuilder(str) : new StringBuilder();
            sb2.append(this.mSchemeInfo.extension);
            String string = sb2.toString();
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
        int i12;
        if (this.mMemoryCacheKey == null) {
            String str = this.mSchemeInfo.baseName;
            StringBuilder sb2 = str != null ? new StringBuilder(str) : new StringBuilder();
            int i13 = this.mBaseCacheCatalog;
            if (i13 != 0 || ((i12 = this.mMaxViewWidth) == 0 && this.mMaxViewHeight == 0)) {
                sb2.append(i13);
            } else {
                sb2.append(SizeUtil.mergeWH(findBestLevel(i12), findBestLevel(this.mMaxViewHeight)));
            }
            String string = sb2.toString();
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

    public void setMaxViewSize(int i12, int i13) {
        this.mMaxViewWidth = i12;
        this.mMaxViewHeight = i13;
    }

    public String toString() {
        return "path: " + this.mRequestPath + "\nscheme info: " + this.mSchemeInfo + "\nbase cache catalog: " + getDiskCacheCatalog() + "\nmemory cache key: " + getMemoryCacheKey() + "\ndisk cache key: " + getDiskCacheKey() + "\ndisk cache catalog: " + getDiskCacheCatalog();
    }
}
