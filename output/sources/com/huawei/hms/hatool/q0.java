package com.huawei.hms.hatool;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f47333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47334b = 0;

    public q0(int i12) {
        this.f47333a = null;
        this.f47333a = new byte[i12];
    }

    public void a(byte[] bArr, int i12) {
        if (i12 <= 0) {
            return;
        }
        byte[] bArr2 = this.f47333a;
        int length = bArr2.length;
        int i13 = this.f47334b;
        if (length - i13 >= i12) {
            System.arraycopy(bArr, 0, bArr2, i13, i12);
        } else {
            byte[] bArr3 = new byte[(bArr2.length + i12) << 1];
            System.arraycopy(bArr2, 0, bArr3, 0, i13);
            System.arraycopy(bArr, 0, bArr3, this.f47334b, i12);
            this.f47333a = bArr3;
        }
        this.f47334b += i12;
    }

    public int b() {
        return this.f47334b;
    }

    public byte[] a() {
        int i12 = this.f47334b;
        if (i12 <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i12];
        System.arraycopy(this.f47333a, 0, bArr, 0, i12);
        return bArr;
    }
}
