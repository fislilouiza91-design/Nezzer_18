package androidx.profileinstaller;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
enum FileSectionType {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    private final long mValue;

    FileSectionType(long j12) {
        this.mValue = j12;
    }

    public static FileSectionType fromValue(long j12) {
        FileSectionType[] fileSectionTypeArrValues = values();
        for (int i12 = 0; i12 < fileSectionTypeArrValues.length; i12++) {
            if (fileSectionTypeArrValues[i12].getValue() == j12) {
                return fileSectionTypeArrValues[i12];
            }
        }
        throw new IllegalArgumentException(androidx.credentials.e.b(j12, "Unsupported FileSection Type "));
    }

    public long getValue() {
        return this.mValue;
    }
}
