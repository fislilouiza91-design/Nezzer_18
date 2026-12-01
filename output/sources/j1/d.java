package j1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f56841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[][] f56842b;

    @Override // j1.b
    public final double b(double d12) {
        double[] dArr = this.f56841a;
        int length = dArr.length;
        double d13 = dArr[0];
        double[][] dArr2 = this.f56842b;
        if (d12 <= d13) {
            return dArr2[0][0];
        }
        int i12 = length - 1;
        if (d12 >= dArr[i12]) {
            return dArr2[i12][0];
        }
        int i13 = 0;
        while (i13 < i12) {
            double d14 = dArr[i13];
            if (d12 == d14) {
                return dArr2[i13][0];
            }
            int i14 = i13 + 1;
            double d15 = dArr[i14];
            if (d12 < d15) {
                double d16 = (d12 - d14) / (d15 - d14);
                return (dArr2[i14][0] * d16) + ((1.0d - d16) * dArr2[i13][0]);
            }
            i13 = i14;
        }
        return 0.0d;
    }

    @Override // j1.b
    public final void c(double d12, double[] dArr) {
        double[] dArr2 = this.f56841a;
        int length = dArr2.length;
        double[][] dArr3 = this.f56842b;
        int i12 = 0;
        int length2 = dArr3[0].length;
        if (d12 <= dArr2[0]) {
            for (int i13 = 0; i13 < length2; i13++) {
                dArr[i13] = dArr3[0][i13];
            }
            return;
        }
        int i14 = length - 1;
        if (d12 >= dArr2[i14]) {
            while (i12 < length2) {
                dArr[i12] = dArr3[i14][i12];
                i12++;
            }
            return;
        }
        int i15 = 0;
        while (i15 < i14) {
            if (d12 == dArr2[i15]) {
                for (int i16 = 0; i16 < length2; i16++) {
                    dArr[i16] = dArr3[i15][i16];
                }
            }
            int i17 = i15 + 1;
            double d13 = dArr2[i17];
            if (d12 < d13) {
                double d14 = dArr2[i15];
                double d15 = (d12 - d14) / (d13 - d14);
                while (i12 < length2) {
                    dArr[i12] = (dArr3[i17][i12] * d15) + ((1.0d - d15) * dArr3[i15][i12]);
                    i12++;
                }
                return;
            }
            i15 = i17;
        }
    }

    @Override // j1.b
    public final void d(double d12, float[] fArr) {
        double[] dArr = this.f56841a;
        int length = dArr.length;
        double[][] dArr2 = this.f56842b;
        int i12 = 0;
        int length2 = dArr2[0].length;
        if (d12 <= dArr[0]) {
            for (int i13 = 0; i13 < length2; i13++) {
                fArr[i13] = (float) dArr2[0][i13];
            }
            return;
        }
        int i14 = length - 1;
        if (d12 >= dArr[i14]) {
            while (i12 < length2) {
                fArr[i12] = (float) dArr2[i14][i12];
                i12++;
            }
            return;
        }
        int i15 = 0;
        while (i15 < i14) {
            if (d12 == dArr[i15]) {
                for (int i16 = 0; i16 < length2; i16++) {
                    fArr[i16] = (float) dArr2[i15][i16];
                }
            }
            int i17 = i15 + 1;
            double d13 = dArr[i17];
            if (d12 < d13) {
                double d14 = dArr[i15];
                double d15 = (d12 - d14) / (d13 - d14);
                while (i12 < length2) {
                    fArr[i12] = (float) ((dArr2[i17][i12] * d15) + ((1.0d - d15) * dArr2[i15][i12]));
                    i12++;
                }
                return;
            }
            i15 = i17;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
      0x000a: PHI (r3v6 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // j1.b
    public final double e(double d12) {
        double[] dArr = this.f56841a;
        int length = dArr.length;
        double d13 = dArr[0];
        if (d12 < d13) {
            d12 = d13;
        } else {
            d13 = dArr[length - 1];
            if (d12 >= d13) {
                d12 = d13;
            }
        }
        int i12 = 0;
        while (i12 < length - 1) {
            int i13 = i12 + 1;
            double d14 = dArr[i13];
            if (d12 <= d14) {
                double d15 = d14 - dArr[i12];
                double[][] dArr2 = this.f56842b;
                return (dArr2[i13][0] - dArr2[i12][0]) / d15;
            }
            i12 = i13;
        }
        return 0.0d;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r5
      0x000f: PHI (r5v6 double) = (r5v0 double), (r5v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // j1.b
    public final void f(double d12, double[] dArr) {
        double[] dArr2 = this.f56841a;
        int length = dArr2.length;
        double[][] dArr3 = this.f56842b;
        int length2 = dArr3[0].length;
        double d13 = dArr2[0];
        if (d12 <= d13) {
            d12 = d13;
        } else {
            d13 = dArr2[length - 1];
            if (d12 >= d13) {
                d12 = d13;
            }
        }
        int i12 = 0;
        while (i12 < length - 1) {
            int i13 = i12 + 1;
            double d14 = dArr2[i13];
            if (d12 <= d14) {
                double d15 = d14 - dArr2[i12];
                for (int i14 = 0; i14 < length2; i14++) {
                    dArr[i14] = (dArr3[i13][i14] - dArr3[i12][i14]) / d15;
                }
                return;
            }
            i12 = i13;
        }
    }

    @Override // j1.b
    public final double[] g() {
        return this.f56841a;
    }
}
