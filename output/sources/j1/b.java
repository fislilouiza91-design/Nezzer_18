package j1;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class b {

    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f56832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double[] f56833b;

        @Override // j1.b
        public final double b(double d12) {
            return this.f56833b[0];
        }

        @Override // j1.b
        public final void c(double d12, double[] dArr) {
            double[] dArr2 = this.f56833b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // j1.b
        public final void d(double d12, float[] fArr) {
            int i12 = 0;
            while (true) {
                double[] dArr = this.f56833b;
                if (i12 >= dArr.length) {
                    return;
                }
                fArr[i12] = (float) dArr[i12];
                i12++;
            }
        }

        @Override // j1.b
        public final double e(double d12) {
            return 0.0d;
        }

        @Override // j1.b
        public final void f(double d12, double[] dArr) {
            for (int i12 = 0; i12 < this.f56833b.length; i12++) {
                dArr[i12] = 0.0d;
            }
        }

        @Override // j1.b
        public final double[] g() {
            return new double[]{this.f56832a};
        }
    }

    public static b a(int i12, double[] dArr, double[][] dArr2) {
        int i13 = dArr.length == 1 ? 2 : i12;
        double d12 = 0.0d;
        if (i13 != 0) {
            if (i13 == 2) {
                double d13 = dArr[0];
                double[] dArr3 = dArr2[0];
                a aVar = new a();
                aVar.f56832a = d13;
                aVar.f56833b = dArr3;
                return aVar;
            }
            d dVar = new d();
            int length = dArr2[0].length;
            dVar.f56841a = dArr;
            dVar.f56842b = dArr2;
            if (length > 2) {
                double d14 = 0.0d;
                int i14 = 0;
                while (i14 < dArr.length) {
                    double d15 = dArr2[i14][0];
                    if (i14 > 0) {
                        Math.hypot(d15 - d12, d15 - d14);
                    }
                    i14++;
                    d14 = d15;
                    d12 = d14;
                }
            }
            return dVar;
        }
        e eVar = new e();
        int length2 = dArr.length;
        int length3 = dArr2[0].length;
        int i15 = length2 - 1;
        Class cls = Double.TYPE;
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, i15, length3);
        double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, length2, length3);
        for (int i16 = 0; i16 < length3; i16++) {
            int i17 = 0;
            while (i17 < i15) {
                int i18 = i17 + 1;
                double d16 = dArr[i18] - dArr[i17];
                double[] dArr6 = dArr4[i17];
                double d17 = (dArr2[i18][i16] - dArr2[i17][i16]) / d16;
                dArr6[i16] = d17;
                if (i17 == 0) {
                    dArr5[i17][i16] = d17;
                } else {
                    dArr5[i17][i16] = (dArr4[i17 - 1][i16] + d17) * 0.5d;
                }
                i17 = i18;
            }
            dArr5[i15][i16] = dArr4[length2 - 2][i16];
        }
        int i19 = 0;
        while (i19 < i15) {
            int i22 = 0;
            while (i22 < length3) {
                double d18 = dArr4[i19][i22];
                if (d18 == d12) {
                    dArr5[i19][i22] = d12;
                    dArr5[i19 + 1][i22] = d12;
                } else {
                    double d19 = dArr5[i19][i22] / d18;
                    int i23 = i19 + 1;
                    double d22 = dArr5[i23][i22] / d18;
                    double dHypot = Math.hypot(d19, d22);
                    if (dHypot > 9.0d) {
                        double d23 = 3.0d / dHypot;
                        double[] dArr7 = dArr5[i19];
                        double[] dArr8 = dArr4[i19];
                        dArr7[i22] = d19 * d23 * dArr8[i22];
                        dArr5[i23][i22] = d23 * d22 * dArr8[i22];
                    }
                }
                i22++;
                d12 = 0.0d;
            }
            i19++;
            d12 = 0.0d;
        }
        eVar.f56843a = dArr;
        eVar.f56844b = dArr2;
        eVar.f56845c = dArr5;
        return eVar;
    }

    public abstract double b(double d12);

    public abstract void c(double d12, double[] dArr);

    public abstract void d(double d12, float[] fArr);

    public abstract double e(double d12);

    public abstract void f(double d12, double[] dArr);

    public abstract double[] g();
}
