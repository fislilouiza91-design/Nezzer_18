package j1;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f56811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0654a[] f56812b;

    /* JADX INFO: renamed from: j1.a$a, reason: collision with other inner class name */
    public static class C0654a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final double[] f56813s = new double[91];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double[] f56814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f56815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f56816c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f56817d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f56818e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f56819f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f56820g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double f56821h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public double f56822i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public double f56823j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public double f56824k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public double f56825l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public double f56826m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public double f56827n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public double f56828o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public double f56829p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f56830q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f56831r;

        public final double a() {
            double d12 = this.f56823j * this.f56829p;
            double dHypot = this.f56827n / Math.hypot(d12, (-this.f56824k) * this.f56828o);
            return this.f56830q ? (-d12) * dHypot : d12 * dHypot;
        }

        public final double b(double d12) {
            double d13 = (d12 - this.f56816c) * this.f56822i;
            double d14 = this.f56819f;
            double d15 = this.f56818e;
            return ((d14 - d15) * d13) + d15;
        }

        public final double c(double d12) {
            double d13 = (d12 - this.f56816c) * this.f56822i;
            double d14 = this.f56821h;
            double d15 = this.f56820g;
            return ((d14 - d15) * d13) + d15;
        }

        public final void d(double d12) {
            double d13 = (this.f56830q ? this.f56817d - d12 : d12 - this.f56816c) * this.f56822i;
            double d14 = 0.0d;
            if (d13 > 0.0d) {
                d14 = 1.0d;
                if (d13 < 1.0d) {
                    double[] dArr = this.f56814a;
                    double length = d13 * ((double) (dArr.length - 1));
                    int i12 = (int) length;
                    double d15 = dArr[i12];
                    d14 = ((dArr[i12 + 1] - d15) * (length - ((double) i12))) + d15;
                }
            }
            double d16 = d14 * 1.5707963267948966d;
            this.f56828o = Math.sin(d16);
            this.f56829p = Math.cos(d16);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [j1.a, java.lang.Object] */
    public a(int[] iArr, double[] dArr, double[][] dArr2) {
        int i12;
        C0654a[] c0654aArr;
        double[] dArr3;
        int i13;
        double[] dArr4 = dArr;
        ?? obj = new Object();
        obj.f56811a = dArr4;
        int i14 = 1;
        obj.f56812b = new C0654a[dArr4.length - 1];
        char c12 = 0;
        int i15 = 0;
        int i16 = 1;
        int i17 = 1;
        a aVar = obj;
        while (true) {
            C0654a[] c0654aArr2 = aVar.f56812b;
            if (i15 >= c0654aArr2.length) {
                return;
            }
            int i18 = iArr[i15];
            if (i18 == 0) {
                i17 = 3;
            } else if (i18 == i14) {
                i16 = 1;
                i17 = 1;
            } else if (i18 == 2) {
                i16 = 2;
                i17 = 2;
            } else if (i18 == 3) {
                i16 = i16 == i14 ? 2 : 1;
                i17 = i16;
            }
            double d12 = dArr4[i15];
            int i19 = i15 + 1;
            double d13 = dArr4[i19];
            double[] dArr5 = dArr2[i15];
            double d14 = dArr5[c12];
            int i22 = i15;
            double d15 = dArr5[1];
            double[] dArr6 = dArr2[i19];
            double d16 = dArr6[c12];
            double d17 = dArr6[1];
            C0654a c0654a = new C0654a();
            c0654a.f56831r = false;
            boolean z12 = i17 == 1;
            c0654a.f56830q = z12;
            c0654a.f56816c = d12;
            c0654a.f56817d = d13;
            double d18 = d13 - d12;
            double d19 = 1.0d / d18;
            c0654a.f56822i = d19;
            if (3 == i17) {
                c0654a.f56831r = true;
            }
            double d22 = d16 - d14;
            boolean z13 = z12;
            int i23 = i16;
            double d23 = d17 - d15;
            if (c0654a.f56831r || Math.abs(d22) < 0.001d || Math.abs(d23) < 0.001d) {
                i12 = i17;
                c0654aArr = c0654aArr2;
                c0654a.f56831r = true;
                c0654a.f56818e = d14;
                c0654a.f56819f = d16;
                c0654a.f56820g = d15;
                c0654a.f56821h = d17;
                double dHypot = Math.hypot(d23, d22);
                c0654a.f56815b = dHypot;
                c0654a.f56827n = dHypot * d19;
                c0654a.f56825l = d22 / d18;
                c0654a.f56826m = d23 / d18;
            } else {
                c0654a.f56814a = new double[101];
                c0654a.f56823j = ((double) (z13 ? -1 : 1)) * d22;
                c0654a.f56824k = d23 * ((double) (z13 ? 1 : -1));
                c0654a.f56825l = z13 ? d16 : d14;
                c0654a.f56826m = z13 ? d15 : d17;
                double d24 = d15 - d17;
                int i24 = 0;
                double dHypot2 = 0.0d;
                double d25 = 0.0d;
                double d26 = 0.0d;
                while (true) {
                    dArr3 = C0654a.f56813s;
                    if (i24 >= 91) {
                        break;
                    }
                    double d27 = d25;
                    double radians = Math.toRadians((((double) i24) * 90.0d) / ((double) 90));
                    double dSin = Math.sin(radians) * d22;
                    double dCos = Math.cos(radians) * d24;
                    double d28 = d24;
                    if (i24 > 0) {
                        i13 = i24;
                        dHypot2 += Math.hypot(dSin - d27, dCos - d26);
                        dArr3[i13] = dHypot2;
                    } else {
                        i13 = i24;
                    }
                    i24 = i13 + 1;
                    d26 = dCos;
                    c0654aArr2 = c0654aArr2;
                    d24 = d28;
                    i17 = i17;
                    d25 = dSin;
                }
                i12 = i17;
                c0654aArr = c0654aArr2;
                c0654a.f56815b = dHypot2;
                for (int i25 = 0; i25 < 91; i25++) {
                    dArr3[i25] = dArr3[i25] / dHypot2;
                }
                int i26 = 0;
                while (true) {
                    double[] dArr7 = c0654a.f56814a;
                    if (i26 >= dArr7.length) {
                        break;
                    }
                    double length = ((double) i26) / ((double) (dArr7.length - 1));
                    int iBinarySearch = Arrays.binarySearch(dArr3, length);
                    if (iBinarySearch >= 0) {
                        dArr7[i26] = iBinarySearch / 90;
                    } else if (iBinarySearch == -1) {
                        dArr7[i26] = 0.0d;
                    } else {
                        int i27 = -iBinarySearch;
                        int i28 = i27 - 2;
                        double d29 = dArr3[i28];
                        dArr7[i26] = (((length - d29) / (dArr3[i27 - 1] - d29)) + ((double) i28)) / ((double) 90);
                    }
                    i26++;
                }
                c0654a.f56827n = c0654a.f56815b * c0654a.f56822i;
            }
            c0654aArr[i22] = c0654a;
            aVar = this;
            dArr4 = dArr;
            i16 = i23;
            i15 = i19;
            i17 = i12;
            c12 = 0;
            i14 = 1;
        }
    }

    @Override // j1.b
    public final double b(double d12) {
        C0654a[] c0654aArr = this.f56812b;
        double d13 = c0654aArr[0].f56816c;
        if (d12 < d13) {
            d12 = d13;
        } else if (d12 > c0654aArr[c0654aArr.length - 1].f56817d) {
            d12 = c0654aArr[c0654aArr.length - 1].f56817d;
        }
        for (int i12 = 0; i12 < c0654aArr.length; i12++) {
            C0654a c0654a = c0654aArr[i12];
            if (d12 <= c0654a.f56817d) {
                if (c0654a.f56831r) {
                    return c0654a.b(d12);
                }
                c0654a.d(d12);
                C0654a c0654a2 = c0654aArr[i12];
                return (c0654a2.f56823j * c0654a2.f56828o) + c0654a2.f56825l;
            }
        }
        return Double.NaN;
    }

    @Override // j1.b
    public final void c(double d12, double[] dArr) {
        C0654a[] c0654aArr = this.f56812b;
        double d13 = c0654aArr[0].f56816c;
        if (d12 < d13) {
            d12 = d13;
        }
        if (d12 > c0654aArr[c0654aArr.length - 1].f56817d) {
            d12 = c0654aArr[c0654aArr.length - 1].f56817d;
        }
        for (int i12 = 0; i12 < c0654aArr.length; i12++) {
            C0654a c0654a = c0654aArr[i12];
            if (d12 <= c0654a.f56817d) {
                if (c0654a.f56831r) {
                    dArr[0] = c0654a.b(d12);
                    dArr[1] = c0654aArr[i12].c(d12);
                    return;
                } else {
                    c0654a.d(d12);
                    C0654a c0654a2 = c0654aArr[i12];
                    dArr[0] = (c0654a2.f56823j * c0654a2.f56828o) + c0654a2.f56825l;
                    dArr[1] = (c0654a2.f56824k * c0654a2.f56829p) + c0654a2.f56826m;
                    return;
                }
            }
        }
    }

    @Override // j1.b
    public final void d(double d12, float[] fArr) {
        C0654a[] c0654aArr = this.f56812b;
        double d13 = c0654aArr[0].f56816c;
        if (d12 < d13) {
            d12 = d13;
        } else if (d12 > c0654aArr[c0654aArr.length - 1].f56817d) {
            d12 = c0654aArr[c0654aArr.length - 1].f56817d;
        }
        for (int i12 = 0; i12 < c0654aArr.length; i12++) {
            C0654a c0654a = c0654aArr[i12];
            if (d12 <= c0654a.f56817d) {
                if (c0654a.f56831r) {
                    fArr[0] = (float) c0654a.b(d12);
                    fArr[1] = (float) c0654aArr[i12].c(d12);
                    return;
                } else {
                    c0654a.d(d12);
                    C0654a c0654a2 = c0654aArr[i12];
                    fArr[0] = (float) ((c0654a2.f56823j * c0654a2.f56828o) + c0654a2.f56825l);
                    fArr[1] = (float) ((c0654a2.f56824k * c0654a2.f56829p) + c0654a2.f56826m);
                    return;
                }
            }
        }
    }

    @Override // j1.b
    public final double e(double d12) {
        C0654a[] c0654aArr = this.f56812b;
        double d13 = c0654aArr[0].f56816c;
        if (d12 < d13) {
            d12 = d13;
        }
        if (d12 > c0654aArr[c0654aArr.length - 1].f56817d) {
            d12 = c0654aArr[c0654aArr.length - 1].f56817d;
        }
        for (int i12 = 0; i12 < c0654aArr.length; i12++) {
            C0654a c0654a = c0654aArr[i12];
            if (d12 <= c0654a.f56817d) {
                if (c0654a.f56831r) {
                    return c0654a.f56825l;
                }
                c0654a.d(d12);
                return c0654aArr[i12].a();
            }
        }
        return Double.NaN;
    }

    @Override // j1.b
    public final void f(double d12, double[] dArr) {
        C0654a[] c0654aArr = this.f56812b;
        double d13 = c0654aArr[0].f56816c;
        if (d12 < d13) {
            d12 = d13;
        } else if (d12 > c0654aArr[c0654aArr.length - 1].f56817d) {
            d12 = c0654aArr[c0654aArr.length - 1].f56817d;
        }
        for (int i12 = 0; i12 < c0654aArr.length; i12++) {
            C0654a c0654a = c0654aArr[i12];
            if (d12 <= c0654a.f56817d) {
                if (c0654a.f56831r) {
                    dArr[0] = c0654a.f56825l;
                    dArr[1] = c0654a.f56826m;
                    return;
                }
                c0654a.d(d12);
                dArr[0] = c0654aArr[i12].a();
                C0654a c0654a2 = c0654aArr[i12];
                double d14 = c0654a2.f56823j * c0654a2.f56829p;
                double d15 = (-c0654a2.f56824k) * c0654a2.f56828o;
                double dHypot = c0654a2.f56827n / Math.hypot(d14, d15);
                dArr[1] = c0654a2.f56830q ? (-d15) * dHypot : d15 * dHypot;
                return;
            }
        }
    }

    @Override // j1.b
    public final double[] g() {
        return this.f56811a;
    }
}
