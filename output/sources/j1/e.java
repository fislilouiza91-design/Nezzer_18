package j1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f56843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[][] f56844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[][] f56845c;

    public static double h(double d12, double d13, double d14, double d15, double d16, double d17) {
        double d18 = d13 * d13;
        double d19 = d13 * 6.0d;
        double d22 = 6.0d * d18 * d14;
        double d23 = (d22 + ((d19 * d15) + (((-6.0d) * d18) * d15))) - (d19 * d14);
        double d24 = 3.0d * d12;
        return (d12 * d16) + (((((d24 * d16) * d18) + (((d24 * d17) * d18) + d23)) - (((2.0d * d12) * d17) * d13)) - (((4.0d * d12) * d16) * d13));
    }

    public static double i(double d12, double d13, double d14, double d15, double d16, double d17) {
        double d18 = d13 * d13;
        double d19 = d18 * d13;
        double d22 = 3.0d * d18;
        double d23 = d19 * 2.0d * d14;
        double d24 = ((d23 + ((d22 * d15) + (((-2.0d) * d19) * d15))) - (d22 * d14)) + d14;
        double d25 = d12 * d17;
        double d26 = (d25 * d19) + d24;
        double d27 = d12 * d16;
        return (d27 * d13) + ((((d19 * d27) + d26) - (d25 * d18)) - (((d12 * 2.0d) * d16) * d18));
    }

    @Override // j1.b
    public final double b(double d12) {
        double[] dArr = this.f56843a;
        int length = dArr.length;
        double d13 = dArr[0];
        double[][] dArr2 = this.f56844b;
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
                double d16 = d15 - d14;
                double d17 = (d12 - d14) / d16;
                double d18 = dArr2[i13][0];
                double d19 = dArr2[i14][0];
                double[][] dArr3 = this.f56845c;
                return i(d16, d17, d18, d19, dArr3[i13][0], dArr3[i14][0]);
            }
            i13 = i14;
        }
        return 0.0d;
    }

    @Override // j1.b
    public final void c(double d12, double[] dArr) {
        double[] dArr2 = this.f56843a;
        int length = dArr2.length;
        double[][] dArr3 = this.f56844b;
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
                double d15 = d13 - d14;
                double d16 = (d12 - d14) / d15;
                while (i12 < length2) {
                    double d17 = dArr3[i15][i12];
                    double d18 = dArr3[i17][i12];
                    double[][] dArr4 = this.f56845c;
                    dArr[i12] = i(d15, d16, d17, d18, dArr4[i15][i12], dArr4[i17][i12]);
                    i12++;
                }
                return;
            }
            i15 = i17;
        }
    }

    @Override // j1.b
    public final void d(double d12, float[] fArr) {
        double[] dArr = this.f56843a;
        int length = dArr.length;
        double[][] dArr2 = this.f56844b;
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
                double d15 = d13 - d14;
                double d16 = (d12 - d14) / d15;
                while (i12 < length2) {
                    double d17 = dArr2[i15][i12];
                    double d18 = dArr2[i17][i12];
                    double[][] dArr3 = this.f56845c;
                    fArr[i12] = (float) i(d15, d16, d17, d18, dArr3[i15][i12], dArr3[i17][i12]);
                    i12++;
                }
                return;
            }
            i15 = i17;
        }
    }

    @Override // j1.b
    public final double e(double d12) {
        double[] dArr = this.f56843a;
        int length = dArr.length;
        double d13 = dArr[0];
        if (d12 >= d13) {
            d13 = dArr[length - 1];
            if (d12 < d13) {
                d13 = d12;
            }
        }
        int i12 = 0;
        while (i12 < length - 1) {
            int i13 = i12 + 1;
            double d14 = dArr[i13];
            if (d13 <= d14) {
                double d15 = dArr[i12];
                double d16 = d14 - d15;
                double[][] dArr2 = this.f56844b;
                double d17 = dArr2[i12][0];
                double d18 = dArr2[i13][0];
                double[][] dArr3 = this.f56845c;
                return h(d16, (d13 - d15) / d16, d17, d18, dArr3[i12][0], dArr3[i13][0]) / d16;
            }
            i12 = i13;
        }
        return 0.0d;
    }

    @Override // j1.b
    public final void f(double d12, double[] dArr) {
        double[] dArr2 = this.f56843a;
        int length = dArr2.length;
        double[][] dArr3 = this.f56844b;
        int length2 = dArr3[0].length;
        double d13 = dArr2[0];
        if (d12 > d13) {
            d13 = dArr2[length - 1];
            if (d12 < d13) {
                d13 = d12;
            }
        }
        int i12 = 0;
        while (i12 < length - 1) {
            int i13 = i12 + 1;
            double d14 = dArr2[i13];
            if (d13 <= d14) {
                double d15 = dArr2[i12];
                double d16 = d14 - d15;
                double d17 = (d13 - d15) / d16;
                for (int i14 = 0; i14 < length2; i14++) {
                    double d18 = dArr3[i12][i14];
                    double d19 = dArr3[i13][i14];
                    double[][] dArr4 = this.f56845c;
                    dArr[i14] = h(d16, d17, d18, d19, dArr4[i12][i14], dArr4[i13][i14]) / d16;
                }
                return;
            }
            i12 = i13;
        }
    }

    @Override // j1.b
    public final double[] g() {
        return this.f56843a;
    }
}
