package j1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f14127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[][] f14128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[][] f14129c;

    public static double h(double d10, double d11, double d12, double d13, double d14, double d15) {
        double d16 = d11 * d11;
        double d17 = d11 * 6.0d;
        double d18 = 6.0d * d16 * d12;
        double d19 = (d18 + ((d17 * d13) + (((-6.0d) * d16) * d13))) - (d17 * d12);
        double d20 = 3.0d * d10;
        return (d10 * d14) + (((((d20 * d14) * d16) + (((d20 * d15) * d16) + d19)) - (((2.0d * d10) * d15) * d11)) - (((4.0d * d10) * d14) * d11));
    }

    public static double i(double d10, double d11, double d12, double d13, double d14, double d15) {
        double d16 = d11 * d11;
        double d17 = d16 * d11;
        double d18 = 3.0d * d16;
        double d19 = d17 * 2.0d * d12;
        double d20 = ((d19 + ((d18 * d13) + (((-2.0d) * d17) * d13))) - (d18 * d12)) + d12;
        double d21 = d10 * d15;
        double d22 = (d21 * d17) + d20;
        double d23 = d10 * d14;
        return (d23 * d11) + ((((d17 * d23) + d22) - (d21 * d16)) - (((d10 * 2.0d) * d14) * d16));
    }

    @Override // j1.b
    public final double b(double d10) {
        double[] dArr = this.f14127a;
        int length = dArr.length;
        double d11 = dArr[0];
        double[][] dArr2 = this.f14128b;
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
                double d14 = d13 - d12;
                double d15 = (d10 - d12) / d14;
                double d16 = dArr2[i11][0];
                double d17 = dArr2[i12][0];
                double[][] dArr3 = this.f14129c;
                return i(d14, d15, d16, d17, dArr3[i11][0], dArr3[i12][0]);
            }
            i11 = i12;
        }
        return 0.0d;
    }

    @Override // j1.b
    public final void c(double d10, double[] dArr) {
        double[] dArr2 = this.f14127a;
        int length = dArr2.length;
        double[][] dArr3 = this.f14128b;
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
                double d13 = d11 - d12;
                double d14 = (d10 - d12) / d13;
                while (i10 < length2) {
                    double d15 = dArr3[i13][i10];
                    double d16 = dArr3[i15][i10];
                    double[][] dArr4 = this.f14129c;
                    dArr[i10] = i(d13, d14, d15, d16, dArr4[i13][i10], dArr4[i15][i10]);
                    i10++;
                }
                return;
            }
            i13 = i15;
        }
    }

    @Override // j1.b
    public final void d(double d10, float[] fArr) {
        double[] dArr = this.f14127a;
        int length = dArr.length;
        double[][] dArr2 = this.f14128b;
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
                double d13 = d11 - d12;
                double d14 = (d10 - d12) / d13;
                while (i10 < length2) {
                    double d15 = dArr2[i13][i10];
                    double d16 = dArr2[i15][i10];
                    double[][] dArr3 = this.f14129c;
                    fArr[i10] = (float) i(d13, d14, d15, d16, dArr3[i13][i10], dArr3[i15][i10]);
                    i10++;
                }
                return;
            }
            i13 = i15;
        }
    }

    @Override // j1.b
    public final double e(double d10) {
        double[] dArr = this.f14127a;
        int length = dArr.length;
        double d11 = dArr[0];
        if (d10 >= d11) {
            d11 = dArr[length - 1];
            if (d10 < d11) {
                d11 = d10;
            }
        }
        int i10 = 0;
        while (i10 < length - 1) {
            int i11 = i10 + 1;
            double d12 = dArr[i11];
            if (d11 <= d12) {
                double d13 = dArr[i10];
                double d14 = d12 - d13;
                double[][] dArr2 = this.f14128b;
                double d15 = dArr2[i10][0];
                double d16 = dArr2[i11][0];
                double[][] dArr3 = this.f14129c;
                return h(d14, (d11 - d13) / d14, d15, d16, dArr3[i10][0], dArr3[i11][0]) / d14;
            }
            i10 = i11;
        }
        return 0.0d;
    }

    @Override // j1.b
    public final void f(double d10, double[] dArr) {
        double[] dArr2 = this.f14127a;
        int length = dArr2.length;
        double[][] dArr3 = this.f14128b;
        int length2 = dArr3[0].length;
        double d11 = dArr2[0];
        if (d10 > d11) {
            d11 = dArr2[length - 1];
            if (d10 < d11) {
                d11 = d10;
            }
        }
        int i10 = 0;
        while (i10 < length - 1) {
            int i11 = i10 + 1;
            double d12 = dArr2[i11];
            if (d11 <= d12) {
                double d13 = dArr2[i10];
                double d14 = d12 - d13;
                double d15 = (d11 - d13) / d14;
                for (int i12 = 0; i12 < length2; i12++) {
                    double d16 = dArr3[i10][i12];
                    double d17 = dArr3[i11][i12];
                    double[][] dArr4 = this.f14129c;
                    dArr[i12] = h(d14, d15, d16, d17, dArr4[i10][i12], dArr4[i11][i12]) / d14;
                }
                return;
            }
            i10 = i11;
        }
    }

    @Override // j1.b
    public final double[] g() {
        return this.f14127a;
    }
}
