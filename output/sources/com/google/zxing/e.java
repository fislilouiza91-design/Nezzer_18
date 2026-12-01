package com.google.zxing;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f46629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f46631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f46632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f46633g;

    public e(byte[] bArr, int i12, int i13, int i14, int i15, int i16, int i17) {
        super(i16, i17);
        if (i16 + i14 > i12 || i17 + i15 > i13) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f46629c = bArr;
        this.f46630d = i12;
        this.f46631e = i13;
        this.f46632f = i14;
        this.f46633g = i15;
    }

    @Override // com.google.zxing.c
    public final byte[] a() {
        int i12 = this.f46630d;
        byte[] bArr = this.f46629c;
        int i13 = this.f46626a;
        int i14 = this.f46627b;
        if (i13 == i12 && i14 == this.f46631e) {
            return bArr;
        }
        int i15 = i13 * i14;
        byte[] bArr2 = new byte[i15];
        int i16 = (this.f46633g * i12) + this.f46632f;
        if (i13 == i12) {
            System.arraycopy(bArr, i16, bArr2, 0, i15);
            return bArr2;
        }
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
        System.arraycopy(this.f46629c, ((i12 + this.f46633g) * this.f46630d) + this.f46632f, bArr, 0, i13);
        return bArr;
    }
}
