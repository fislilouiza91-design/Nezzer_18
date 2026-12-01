package j1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f14125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[][] f14126b;

    @Override // j1.b
    public final double b(double d10) {
        double[] dArr = this.f14125a;
        int length = dArr.length;
        double d11 = dArr[0];
        double[][] dArr2 = this.f14126b;
        if (d10 <= d11) {
            return dArr2[0][0];
        }
        int i10 = length - 1;
        if (d10 >= dArr[i10]) {
            return dArr2[i10][0];
        }
        int i11 = 0;
        while (i11 < i10) {
            double d12 = dArr[i11];
            if (d10 == d12) {
                return dArr2[i11][0];
            }
            int i12 = i11 + 1;
            double d13 = dArr[i12];
            if (d10 < d13) {
                double d14 = (d10 - d12) / (d13 - d12);
                return (dArr2[i12][0] * d14) + ((1.0d - d14) * dArr2[i11][0]);
            }
            i11 = i12;
        }
        return 0.0d;
    }

    @Override // j1.b
    public final void c(double d10, double[] dArr) {
        double[] dArr2 = this.f14125a;
        int length = dArr2.length;
        double[][] dArr3 = this.f14126b;
        int i10 = 0;
        int length2 = dArr3[0].length;
        if (d10 <= dArr2[0]) {
            for (int i11 = 0; i11 < length2; i11++) {
                dArr[i11] = dArr3[0][i11];
            }
            return;
        }
        int i12 = length - 1;
        if (d10 >= dArr2[i12]) {
            while (i10 < length2) {
                dArr[i10] = dArr3[i12][i10];
                i10++;
            }
            return;
        }
        int i13 = 0;
        while (i13 < i12) {
            if (d10 == dArr2[i13]) {
                for (int i14 = 0; i14 < length2; i14++) {
                    dArr[i14] = dArr3[i13][i14];
                }
            }
            int i15 = i13 + 1;
            double d11 = dArr2[i15];
            if (d10 < d11) {
                double d12 = dArr2[i13];
                double d13 = (d10 - d12) / (d11 - d12);
                while (i10 < length2) {
                    dArr[i10] = (dArr3[i15][i10] * d13) + ((1.0d - d13) * dArr3[i13][i10]);
                    i10++;
                }
                return;
            }
            i13 = i15;
        }
    }

    @Override // j1.b
    public final void d(double d10, float[] fArr) {
        double[] dArr = this.f14125a;
        int length = dArr.length;
        double[][] dArr2 = this.f14126b;
        int i10 = 0;
        int length2 = dArr2[0].length;
        if (d10 <= dArr[0]) {
            for (int i11 = 0; i11 < length2; i11++) {
                fArr[i11] = (float) dArr2[0][i11];
            }
            return;
        }
        int i12 = length - 1;
        if (d10 >= dArr[i12]) {
            while (i10 < length2) {
                fArr[i10] = (float) dArr2[i12][i10];
                i10++;
            }
            return;
        }
        int i13 = 0;
        while (i13 < i12) {
            if (d10 == dArr[i13]) {
                for (int i14 = 0; i14 < length2; i14++) {
                    fArr[i14] = (float) dArr2[i13][i14];
                }
            }
            int i15 = i13 + 1;
            double d11 = dArr[i15];
            if (d10 < d11) {
                double d12 = dArr[i13];
                double d13 = (d10 - d12) / (d11 - d12);
                while (i10 < length2) {
                    fArr[i10] = (float) ((dArr2[i15][i10] * d13) + ((1.0d - d13) * dArr2[i13][i10]));
                    i10++;
                }
                return;
            }
            i13 = i15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
      0x000a: PHI (r3v6 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // j1.b
    public final double e(double d10) {
        double[] dArr = this.f14125a;
        int length = dArr.length;
        double d11 = dArr[0];
        if (d10 < d11) {
            d10 = d11;
        } else {
            d11 = dArr[length - 1];
            if (d10 >= d11) {
                d10 = d11;
            }
        }
        int i10 = 0;
        while (i10 < length - 1) {
            int i11 = i10 + 1;
            double d12 = dArr[i11];
            if (d10 <= d12) {
                double d13 = d12 - dArr[i10];
                double[][] dArr2 = this.f14126b;
                return (dArr2[i11][0] - dArr2[i10][0]) / d13;
            }
            i10 = i11;
        }
        return 0.0d;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r5
      0x000f: PHI (r5v6 double) = (r5v0 double), (r5v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // j1.b
    public final void f(double d10, double[] dArr) {
        double[] dArr2 = this.f14125a;
        int length = dArr2.length;
        double[][] dArr3 = this.f14126b;
        int length2 = dArr3[0].length;
        double d11 = dArr2[0];
        if (d10 <= d11) {
            d10 = d11;
        } else {
            d11 = dArr2[length - 1];
            if (d10 >= d11) {
                d10 = d11;
            }
        }
        int i10 = 0;
        while (i10 < length - 1) {
            int i11 = i10 + 1;
            double d12 = dArr2[i11];
            if (d10 <= d12) {
                double d13 = d12 - dArr2[i10];
                for (int i12 = 0; i12 < length2; i12++) {
                    dArr[i12] = (dArr3[i11][i12] - dArr3[i10][i12]) / d13;
                }
                return;
            }
            i10 = i11;
        }
    }

    @Override // j1.b
    public final double[] g() {
        return this.f14125a;
    }
}
