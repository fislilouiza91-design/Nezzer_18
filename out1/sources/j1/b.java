package j1;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b {

    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f14116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double[] f14117b;

        @Override // j1.b
        public final double b(double d10) {
            return this.f14117b[0];
        }

        @Override // j1.b
        public final void c(double d10, double[] dArr) {
            double[] dArr2 = this.f14117b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // j1.b
        public final void d(double d10, float[] fArr) {
            int i10 = 0;
            while (true) {
                double[] dArr = this.f14117b;
                if (i10 >= dArr.length) {
                    return;
                }
                fArr[i10] = (float) dArr[i10];
                i10++;
            }
        }

        @Override // j1.b
        public final double e(double d10) {
            return 0.0d;
        }

        @Override // j1.b
        public final void f(double d10, double[] dArr) {
            for (int i10 = 0; i10 < this.f14117b.length; i10++) {
                dArr[i10] = 0.0d;
            }
        }

        @Override // j1.b
        public final double[] g() {
            return new double[]{this.f14116a};
        }
    }

    public static b a(int i10, double[] dArr, double[][] dArr2) {
        int i11 = dArr.length == 1 ? 2 : i10;
        double d10 = 0.0d;
        if (i11 != 0) {
            if (i11 == 2) {
                double d11 = dArr[0];
                double[] dArr3 = dArr2[0];
                a aVar = new a();
                aVar.f14116a = d11;
                aVar.f14117b = dArr3;
                return aVar;
            }
            d dVar = new d();
            int length = dArr2[0].length;
            dVar.f14125a = dArr;
            dVar.f14126b = dArr2;
            if (length > 2) {
                double d12 = 0.0d;
                int i12 = 0;
                while (i12 < dArr.length) {
                    double d13 = dArr2[i12][0];
                    if (i12 > 0) {
                        Math.hypot(d13 - d10, d13 - d12);
                    }
                    i12++;
                    d12 = d13;
                    d10 = d12;
                }
            }
            return dVar;
        }
        e eVar = new e();
        int length2 = dArr.length;
        int length3 = dArr2[0].length;
        int i13 = length2 - 1;
        Class cls = Double.TYPE;
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, i13, length3);
        double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, length2, length3);
        for (int i14 = 0; i14 < length3; i14++) {
            int i15 = 0;
            while (i15 < i13) {
                int i16 = i15 + 1;
                double d14 = dArr[i16] - dArr[i15];
                double[] dArr6 = dArr4[i15];
                double d15 = (dArr2[i16][i14] - dArr2[i15][i14]) / d14;
                dArr6[i14] = d15;
                if (i15 == 0) {
                    dArr5[i15][i14] = d15;
                } else {
                    dArr5[i15][i14] = (dArr4[i15 - 1][i14] + d15) * 0.5d;
                }
                i15 = i16;
            }
            dArr5[i13][i14] = dArr4[length2 - 2][i14];
        }
        int i17 = 0;
        while (i17 < i13) {
            int i18 = 0;
            while (i18 < length3) {
                double d16 = dArr4[i17][i18];
                if (d16 == d10) {
                    dArr5[i17][i18] = d10;
                    dArr5[i17 + 1][i18] = d10;
                } else {
                    double d17 = dArr5[i17][i18] / d16;
                    int i19 = i17 + 1;
                    double d18 = dArr5[i19][i18] / d16;
                    double dHypot = Math.hypot(d17, d18);
                    if (dHypot > 9.0d) {
                        double d19 = 3.0d / dHypot;
                        double[] dArr7 = dArr5[i17];
                        double[] dArr8 = dArr4[i17];
                        dArr7[i18] = d17 * d19 * dArr8[i18];
                        dArr5[i19][i18] = d19 * d18 * dArr8[i18];
                    }
                }
                i18++;
                d10 = 0.0d;
            }
            i17++;
            d10 = 0.0d;
        }
        eVar.f14127a = dArr;
        eVar.f14128b = dArr2;
        eVar.f14129c = dArr5;
        return eVar;
    }

    public abstract double b(double d10);

    public abstract void c(double d10, double[] dArr);

    public abstract void d(double d10, float[] fArr);

    public abstract double e(double d10);

    public abstract void f(double d10, double[] dArr);

    public abstract double[] g();
}
