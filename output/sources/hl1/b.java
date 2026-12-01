package hl1;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f55075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f55077d;

    public b(int i12, int i13) {
        if (i12 <= 0 || i13 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f55074a = i12;
        this.f55075b = i13;
        int i14 = (i12 + 31) / 32;
        this.f55076c = i14;
        this.f55077d = new int[i14 * i13];
    }

    public final void a(int i12, int i13) {
        int i14 = (i12 / 32) + (i13 * this.f55076c);
        int[] iArr = this.f55077d;
        iArr[i14] = (1 << (i12 & 31)) ^ iArr[i14];
    }

    public final boolean b(int i12, int i13) {
        return ((this.f55077d[(i12 / 32) + (i13 * this.f55076c)] >>> (i12 & 31)) & 1) != 0;
    }

    public final void c(int i12, int i13) {
        int i14 = (i12 / 32) + (i13 * this.f55076c);
        int[] iArr = this.f55077d;
        iArr[i14] = (1 << (i12 & 31)) | iArr[i14];
    }

    public final Object clone() throws CloneNotSupportedException {
        return new b((int[]) this.f55077d.clone(), this.f55074a, this.f55075b, this.f55076c);
    }

    public final void d(int i12, int i13, int i14, int i15) {
        if (i13 < 0 || i12 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i15 <= 0 || i14 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i16 = i14 + i12;
        int i17 = i15 + i13;
        if (i17 > this.f55075b || i16 > this.f55074a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i13 < i17) {
            int i18 = this.f55076c * i13;
            for (int i19 = i12; i19 < i16; i19++) {
                int i22 = (i19 / 32) + i18;
                int[] iArr = this.f55077d;
                iArr[i22] = iArr[i22] | (1 << (i19 & 31));
            }
            i13++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f55074a == bVar.f55074a && this.f55075b == bVar.f55075b && this.f55076c == bVar.f55076c && Arrays.equals(this.f55077d, bVar.f55077d);
    }

    public final int hashCode() {
        int i12 = this.f55074a;
        return Arrays.hashCode(this.f55077d) + (((((((i12 * 31) + i12) * 31) + this.f55075b) * 31) + this.f55076c) * 31);
    }

    public final String toString() {
        int i12 = this.f55074a;
        int i13 = this.f55075b;
        StringBuilder sb2 = new StringBuilder((i12 + 1) * i13);
        for (int i14 = 0; i14 < i13; i14++) {
            for (int i15 = 0; i15 < i12; i15++) {
                sb2.append(b(i15, i14) ? "X " : "  ");
            }
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public b(int[] iArr, int i12, int i13, int i14) {
        this.f55074a = i12;
        this.f55075b = i13;
        this.f55076c = i14;
        this.f55077d = iArr;
    }
}
