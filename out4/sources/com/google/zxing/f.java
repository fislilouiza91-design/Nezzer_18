package com.google.zxing;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f extends c {
    public final byte[] c;
    public final int d;
    public final int e;

    public f(int i, int i2, int[] iArr) {
        super(i, i2);
        this.d = i;
        this.e = i2;
        int i3 = i * i2;
        this.c = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            this.c[i4] = (byte) (((((i5 >> 16) & 255) + ((i5 >> 7) & 510)) + (i5 & 255)) / 4);
        }
    }

    @Override // com.google.zxing.c
    public final byte[] a() {
        int i = this.d;
        byte[] bArr = this.c;
        int i2 = this.a;
        int i3 = this.b;
        if (i2 == i && i3 == this.e) {
            return bArr;
        }
        int i4 = i2 * i3;
        byte[] bArr2 = new byte[i4];
        if (i2 == i) {
            System.arraycopy(bArr, 0, bArr2, 0, i4);
            return bArr2;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            System.arraycopy(bArr, i5, bArr2, i6 * i2, i2);
            i5 += i;
        }
        return bArr2;
    }

    @Override // com.google.zxing.c
    public final byte[] b(int i, byte[] bArr) {
        if (i < 0 || i >= this.b) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i)));
        }
        int i2 = this.a;
        if (bArr == null || bArr.length < i2) {
            bArr = new byte[i2];
        }
        System.arraycopy(this.c, i * this.d, bArr, 0, i2);
        return bArr;
    }
}
