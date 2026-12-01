package il1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f56033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f56034b;

    public b(a aVar, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f56033a = aVar;
        int length = iArr.length;
        int i12 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f56034b = iArr;
            return;
        }
        while (i12 < length && iArr[i12] == 0) {
            i12++;
        }
        if (i12 == length) {
            this.f56034b = new int[]{0};
            return;
        }
        int i13 = length - i12;
        int[] iArr2 = new int[i13];
        this.f56034b = iArr2;
        System.arraycopy(iArr, i12, iArr2, 0, i13);
    }

    public final b a(b bVar) {
        a aVar = bVar.f56033a;
        a aVar2 = this.f56033a;
        if (!aVar2.equals(aVar)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (e()) {
            return bVar;
        }
        if (bVar.e()) {
            return this;
        }
        int[] iArr = this.f56034b;
        int length = iArr.length;
        int[] iArr2 = bVar.f56034b;
        if (length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length2 = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length2);
        for (int i12 = length2; i12 < iArr.length; i12++) {
            iArr3[i12] = iArr2[i12 - length2] ^ iArr[i12];
        }
        return new b(aVar2, iArr3);
    }

    public final int b(int i12) {
        if (i12 == 0) {
            return c(0);
        }
        int[] iArr = this.f56034b;
        if (i12 != 1) {
            int iC = iArr[0];
            int length = iArr.length;
            for (int i13 = 1; i13 < length; i13++) {
                iC = this.f56033a.c(i12, iC) ^ iArr[i13];
            }
            return iC;
        }
        int i14 = 0;
        for (int i15 : iArr) {
            a aVar = a.f56020h;
            i14 ^= i15;
        }
        return i14;
    }

    public final int c(int i12) {
        int[] iArr = this.f56034b;
        return iArr[(iArr.length - 1) - i12];
    }

    public final int d() {
        return this.f56034b.length - 1;
    }

    public final boolean e() {
        return this.f56034b[0] == 0;
    }

    public final b f(int i12) {
        a aVar = this.f56033a;
        if (i12 == 0) {
            return aVar.f56028c;
        }
        if (i12 == 1) {
            return this;
        }
        int[] iArr = this.f56034b;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i13 = 0; i13 < length; i13++) {
            iArr2[i13] = aVar.c(iArr[i13], i12);
        }
        return new b(aVar, iArr2);
    }

    public final b g(b bVar) {
        a aVar = bVar.f56033a;
        a aVar2 = this.f56033a;
        if (!aVar2.equals(aVar)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (e() || bVar.e()) {
            return aVar2.f56028c;
        }
        int[] iArr = this.f56034b;
        int length = iArr.length;
        int[] iArr2 = bVar.f56034b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            for (int i14 = 0; i14 < length2; i14++) {
                int i15 = i12 + i14;
                iArr3[i15] = iArr3[i15] ^ aVar2.c(i13, iArr2[i14]);
            }
        }
        return new b(aVar2, iArr3);
    }

    public final b h(int i12, int i13) {
        if (i12 < 0) {
            throw new IllegalArgumentException();
        }
        a aVar = this.f56033a;
        if (i13 == 0) {
            return aVar.f56028c;
        }
        int[] iArr = this.f56034b;
        int length = iArr.length;
        int[] iArr2 = new int[i12 + length];
        for (int i14 = 0; i14 < length; i14++) {
            iArr2[i14] = aVar.c(iArr[i14], i13);
        }
        return new b(aVar, iArr2);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(d() * 8);
        for (int iD = d(); iD >= 0; iD--) {
            int iC = c(iD);
            if (iC != 0) {
                if (iC < 0) {
                    sb2.append(" - ");
                    iC = -iC;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iD == 0 || iC != 1) {
                    a aVar = this.f56033a;
                    if (iC == 0) {
                        aVar.getClass();
                        throw new IllegalArgumentException();
                    }
                    int i12 = aVar.f56027b[iC];
                    if (i12 == 0) {
                        sb2.append('1');
                    } else if (i12 == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(i12);
                    }
                }
                if (iD != 0) {
                    if (iD == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iD);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
