package hl1;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f55073b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f55072a = new int[1];

    public final void a(boolean z12) {
        c(this.f55073b + 1);
        if (z12) {
            int[] iArr = this.f55072a;
            int i12 = this.f55073b;
            int i13 = i12 / 32;
            iArr[i13] = (1 << (i12 & 31)) | iArr[i13];
        }
        this.f55073b++;
    }

    public final void b(int i12, int i13) {
        if (i13 < 0 || i13 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        c(this.f55073b + i13);
        while (i13 > 0) {
            boolean z12 = true;
            if (((i12 >> (i13 - 1)) & 1) != 1) {
                z12 = false;
            }
            a(z12);
            i13--;
        }
    }

    public final void c(int i12) {
        int[] iArr = this.f55072a;
        if (i12 > (iArr.length << 5)) {
            int[] iArr2 = new int[(i12 + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f55072a = iArr2;
        }
    }

    public final Object clone() throws CloneNotSupportedException {
        int[] iArr = (int[]) this.f55072a.clone();
        int i12 = this.f55073b;
        a aVar = new a();
        aVar.f55072a = iArr;
        aVar.f55073b = i12;
        return aVar;
    }

    public final boolean d(int i12) {
        return ((1 << (i12 & 31)) & this.f55072a[i12 / 32]) != 0;
    }

    public final int e() {
        return (this.f55073b + 7) / 8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f55073b == aVar.f55073b && Arrays.equals(this.f55072a, aVar.f55072a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f55072a) + (this.f55073b * 31);
    }

    public final String toString() {
        int i12 = this.f55073b;
        StringBuilder sb2 = new StringBuilder((i12 / 8) + i12 + 1);
        for (int i13 = 0; i13 < this.f55073b; i13++) {
            if ((i13 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(d(i13) ? 'X' : '.');
        }
        return sb2.toString();
    }
}
