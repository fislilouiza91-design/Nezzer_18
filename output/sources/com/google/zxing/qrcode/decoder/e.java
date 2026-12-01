package com.google.zxing.qrcode.decoder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[][] f46670c = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ErrorCorrectionLevel f46671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f46672b;

    public e(int i12) {
        this.f46671a = ErrorCorrectionLevel.forBits((i12 >> 3) & 3);
        this.f46672b = (byte) (i12 & 7);
    }

    public static e a(int i12, int i13) {
        int iBitCount;
        int[][] iArr = f46670c;
        int i14 = Integer.MAX_VALUE;
        int i15 = 0;
        for (int i16 = 0; i16 < 32; i16++) {
            int[] iArr2 = iArr[i16];
            int i17 = iArr2[0];
            if (i17 == i12 || i17 == i13) {
                return new e(iArr2[1]);
            }
            int iBitCount2 = Integer.bitCount(i12 ^ i17);
            if (iBitCount2 < i14) {
                i15 = iArr2[1];
                i14 = iBitCount2;
            }
            if (i12 != i13 && (iBitCount = Integer.bitCount(i17 ^ i13)) < i14) {
                i15 = iArr2[1];
                i14 = iBitCount;
            }
        }
        if (i14 <= 3) {
            return new e(i15);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f46671a == eVar.f46671a && this.f46672b == eVar.f46672b;
    }

    public final int hashCode() {
        return (this.f46671a.ordinal() << 3) | this.f46672b;
    }
}
