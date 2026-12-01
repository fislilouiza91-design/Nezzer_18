package com.taobao.pexode.mimetype;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MimeType {
    private final String[] mFileExtensions;
    private final boolean mHasAlpha;
    private final boolean mIsAnimation;
    private final String mMajorName;
    private final MimeTypeChecker mMimeTypeChecker;
    private final String mMinorName;

    public interface MimeTypeChecker {
        boolean isMyHeader(byte[] bArr);

        int requestMinHeaderSize();
    }

    public MimeType(String str, String str2, String[] strArr, MimeTypeChecker mimeTypeChecker) {
        this(str, str2, strArr, false, false, mimeTypeChecker);
    }

    public String getMajorName() {
        return this.mMajorName;
    }

    public String getMinorName() {
        return this.mMinorName;
    }

    public boolean hasAlpha() {
        return this.mHasAlpha;
    }

    public boolean isAnimation() {
        return this.mIsAnimation;
    }

    public boolean isMyExtension(String str) {
        for (String str2 : this.mFileExtensions) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean isMyHeader(byte[] bArr) {
        return this.mMimeTypeChecker.isMyHeader(bArr);
    }

    public boolean isSame(MimeType mimeType) {
        String minorName;
        return (mimeType == null || (minorName = getMinorName()) == null || !minorName.equals(mimeType.getMinorName())) ? false : true;
    }

    public int requestMinHeaderSize() {
        return this.mMimeTypeChecker.requestMinHeaderSize();
    }

    public String toString() {
        return "image/" + getMinorName();
    }

    public MimeType(String str, String str2, String[] strArr, boolean z12, MimeTypeChecker mimeTypeChecker) {
        this(str, str2, strArr, z12, false, mimeTypeChecker);
    }

    public MimeType(String str, String str2, boolean z12, String[] strArr, MimeTypeChecker mimeTypeChecker) {
        this(str, str2, strArr, false, z12, mimeTypeChecker);
    }

    private MimeType(String str, String str2, String[] strArr, boolean z12, boolean z13, MimeTypeChecker mimeTypeChecker) {
        this.mMajorName = str;
        this.mMinorName = str2;
        this.mFileExtensions = strArr;
        this.mHasAlpha = z12;
        this.mIsAnimation = z13;
        this.mMimeTypeChecker = mimeTypeChecker;
    }
}
