package com.taobao.phenix.entity;

import android.text.TextUtils;
import com.taobao.pexode.mimetype.DefaultMimeTypes;
import com.taobao.pexode.mimetype.MimeType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class EncodedImage extends EncodedData {
    public static final int EXACT_SIZE_LEVEL = 1;
    public static final int LARGE_SIZE_LEVEL = 4;
    public static final int SMALL_SIZE_LEVEL = 2;
    public final String extension;
    public final boolean fromDisk;
    public final boolean fromScale;
    public boolean isSecondary;
    private boolean mForcedNoCache;
    private MimeType mMimeType;
    public final String path;
    public final int sizeLevel;
    public int targetHeight;
    public int targetWidth;

    public EncodedImage(EncodedData encodedData, String str, int i12, boolean z12, String str2) {
        this(encodedData, str, i12, z12, str2, false);
    }

    public static MimeType getMimeTypeByExtension(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.indexOf(46) == 0) {
            str = str.substring(1);
        }
        for (MimeType mimeType : DefaultMimeTypes.ALL_EXTENSION_TYPES) {
            if (mimeType.isMyExtension(str)) {
                return mimeType;
            }
        }
        return null;
    }

    public EncodedImage cloneExcept(EncodedData encodedData, int i12) {
        return cloneExcept(encodedData, i12, this.fromScale);
    }

    public void finalize() {
        try {
            release(false);
            super.finalize();
        } catch (Throwable unused) {
        }
    }

    public EncodedImage forceNoCache(boolean z12) {
        this.mForcedNoCache = z12;
        return this;
    }

    public MimeType getMimeType() {
        if (this.mMimeType == null) {
            this.mMimeType = getMimeTypeByExtension(this.extension);
        }
        return this.mMimeType;
    }

    public boolean notNeedCache() {
        return this.mForcedNoCache || this.type != 1 || (this.fromDisk && !this.fromScale) || !this.completed || this.bytes == null;
    }

    public void setMimeType(MimeType mimeType) {
        this.mMimeType = mimeType;
    }

    public EncodedImage(EncodedData encodedData, String str, int i12, boolean z12, String str2, boolean z13) {
        super(encodedData == null ? new EncodedData(false, null, 0, 0) : encodedData);
        this.path = str;
        this.sizeLevel = i12;
        this.fromDisk = z12;
        this.extension = str2;
        this.fromScale = z13;
    }

    public EncodedImage cloneExcept(EncodedData encodedData, int i12, boolean z12) {
        EncodedImage encodedImage = new EncodedImage(encodedData, this.path, i12, this.fromDisk, this.extension, z12);
        encodedImage.targetWidth = this.targetWidth;
        encodedImage.targetHeight = this.targetHeight;
        encodedImage.isSecondary = this.isSecondary;
        return encodedImage;
    }
}
