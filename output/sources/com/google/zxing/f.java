package com.google.zxing;

import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f46634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f46636e;

    public f(int i12, int i13, int[] iArr) {
        super(i12, i13);
        this.f46635d = i12;
        this.f46636e = i13;
        int i14 = i12 * i13;
        this.f46634c = new byte[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = iArr[i15];
            int i17 = (i16 >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE;
            int i18 = (i16 >> 7) & 510;
            this.f46634c[i15] = (byte) (((i17 + i18) + (i16 & CommonSearchBar.STROKE_ALPHA_OPAQUE)) / 4);
        }
    }

    @Override // com.google.zxing.c
    public final byte[] a() {
        int i12 = this.f46635d;
        byte[] bArr = this.f46634c;
        int i13 = this.f46626a;
        int i14 = this.f46627b;
        if (i13 == i12 && i14 == this.f46636e) {
            return bArr;
        }
        int i15 = i13 * i14;
        byte[] bArr2 = new byte[i15];
        if (i13 == i12) {
            System.arraycopy(bArr, 0, bArr2, 0, i15);
            return bArr2;
        }
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            System.arraycopy(bArr, i16, bArr2, i17 * i13, i13);
            i16 += i12;
        }
        return bArr2;
    }

    @Override // com.google.zxing.c
    public final byte[] b(int i12, byte[] bArr) {
        if (i12 < 0 || i12 >= this.f46627b) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i12)));
        }
        int i13 = this.f46626a;
        if (bArr == null || bArr.length < i13) {
            bArr = new byte[i13];
        }
        System.arraycopy(this.f46634c, i12 * this.f46635d, bArr, 0, i13);
        return bArr;
    }
}
