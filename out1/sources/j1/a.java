package j1;

import com.alibaba.aliexpresshd.data.model.AgooPushMessageRecallInfo;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f14095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0141a[] f14096b;

    /* JADX INFO: renamed from: j1.a$a, reason: collision with other inner class name */
    public static class C0141a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final double[] f14097s = new double[91];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double[] f14098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f14099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f14100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f14101d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f14102e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f14103f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f14104g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public double f14105h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public double f14106i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public double f14107j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public double f14108k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public double f14109l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public double f14110m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public double f14111n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public double f14112o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public double f14113p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f14114q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f14115r;

        public final double a() {
            double d10 = this.f14107j * this.f14113p;
            double dHypot = this.f14111n / Math.hypot(d10, (-this.f14108k) * this.f14112o);
            return this.f14114q ? (-d10) * dHypot : d10 * dHypot;
        }

        public final double b(double d10) {
            double d11 = (d10 - this.f14100c) * this.f14106i;
            double d12 = this.f14103f;
            double d13 = this.f14102e;
            return ((d12 - d13) * d11) + d13;
        }

        public final double c(double d10) {
            double d11 = (d10 - this.f14100c) * this.f14106i;
            double d12 = this.f14105h;
            double d13 = this.f14104g;
            return ((d12 - d13) * d11) + d13;
        }

        public final void d(double d10) {
            double d11 = (this.f14114q ? this.f14101d - d10 : d10 - this.f14100c) * this.f14106i;
            double d12 = 0.0d;
            if (d11 > 0.0d) {
                d12 = 1.0d;
                if (d11 < 1.0d) {
                    double[] dArr = this.f14098a;
                    double length = d11 * ((double) (dArr.length - 1));
                    int i10 = (int) length;
                    double d13 = dArr[i10];
                    d12 = ((dArr[i10 + 1] - d13) * (length - ((double) i10))) + d13;
                }
            }
            double d14 = d12 * 1.5707963267948966d;
            this.f14112o = Math.sin(d14);
            this.f14113p = Math.cos(d14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [j1.a, java.lang.Object] */
    public a(int[] iArr, double[] dArr, double[][] dArr2) {
        int i10;
        C0141a[] c0141aArr;
        double[] dArr3;
        int i11;
        double[] dArr4 = dArr;
        ?? obj = new Object();
        obj.f14095a = dArr4;
        int i12 = 1;
        obj.f14096b = new C0141a[dArr4.length - 1];
        char c10 = 0;
        int i13 = 0;
        int i14 = 1;
        int i15 = 1;
        a aVar = obj;
        while (true) {
            C0141a[] c0141aArr2 = aVar.f14096b;
            if (i13 >= c0141aArr2.length) {
                return;
            }
            int i16 = iArr[i13];
            if (i16 == 0) {
                i15 = 3;
            } else if (i16 == i12) {
                i14 = 1;
                i15 = 1;
            } else if (i16 == 2) {
                i14 = 2;
                i15 = 2;
            } else if (i16 == 3) {
                i14 = i14 == i12 ? 2 : 1;
                i15 = i14;
            }
            double d10 = dArr4[i13];
            int i17 = i13 + 1;
            double d11 = dArr4[i17];
            double[] dArr5 = dArr2[i13];
            double d12 = dArr5[c10];
            int i18 = i13;
            double d13 = dArr5[1];
            double[] dArr6 = dArr2[i17];
            double d14 = dArr6[c10];
            double d15 = dArr6[1];
            C0141a c0141a = new C0141a();
            c0141a.f14115r = false;
            boolean z10 = i15 == 1;
            c0141a.f14114q = z10;
            c0141a.f14100c = d10;
            c0141a.f14101d = d11;
            double d16 = d11 - d10;
            double d17 = 1.0d / d16;
            c0141a.f14106i = d17;
            if (3 == i15) {
                c0141a.f14115r = true;
            }
            double d18 = d14 - d12;
            boolean z11 = z10;
            int i19 = i14;
            double d19 = d15 - d13;
            if (c0141a.f14115r || Math.abs(d18) < 0.001d || Math.abs(d19) < 0.001d) {
                i10 = i15;
                c0141aArr = c0141aArr2;
                c0141a.f14115r = true;
                c0141a.f14102e = d12;
                c0141a.f14103f = d14;
                c0141a.f14104g = d13;
                c0141a.f14105h = d15;
                double dHypot = Math.hypot(d19, d18);
                c0141a.f14099b = dHypot;
                c0141a.f14111n = dHypot * d17;
                c0141a.f14109l = d18 / d16;
                c0141a.f14110m = d19 / d16;
            } else {
                c0141a.f14098a = new double[AgooPushMessageRecallInfo.STATUS_DISMISS_BY_SWIPE];
                c0141a.f14107j = ((double) (z11 ? -1 : 1)) * d18;
                c0141a.f14108k = d19 * ((double) (z11 ? 1 : -1));
                c0141a.f14109l = z11 ? d14 : d12;
                c0141a.f14110m = z11 ? d13 : d15;
                double d20 = d13 - d15;
                int i20 = 0;
                double dHypot2 = 0.0d;
                double d21 = 0.0d;
                double d22 = 0.0d;
                while (true) {
                    dArr3 = C0141a.f14097s;
                    if (i20 >= 91) {
                        break;
                    }
                    double d23 = d21;
                    double radians = Math.toRadians((((double) i20) * 90.0d) / ((double) 90));
                    double dSin = Math.sin(radians) * d18;
                    double dCos = Math.cos(radians) * d20;
                    double d24 = d20;
                    if (i20 > 0) {
                        i11 = i20;
                        dHypot2 += Math.hypot(dSin - d23, dCos - d22);
                        dArr3[i11] = dHypot2;
                    } else {
                        i11 = i20;
                    }
                    i20 = i11 + 1;
                    d22 = dCos;
                    c0141aArr2 = c0141aArr2;
                    d20 = d24;
                    i15 = i15;
                    d21 = dSin;
                }
                i10 = i15;
                c0141aArr = c0141aArr2;
                c0141a.f14099b = dHypot2;
                for (int i21 = 0; i21 < 91; i21++) {
                    dArr3[i21] = dArr3[i21] / dHypot2;
                }
                int i22 = 0;
                while (true) {
                    double[] dArr7 = c0141a.f14098a;
                    if (i22 >= dArr7.length) {
                        break;
                    }
                    double length = ((double) i22) / ((double) (dArr7.length - 1));
                    int iBinarySearch = Arrays.binarySearch(dArr3, length);
                    if (iBinarySearch >= 0) {
                        dArr7[i22] = iBinarySearch / 90;
                    } else if (iBinarySearch == -1) {
                        dArr7[i22] = 0.0d;
                    } else {
                        int i23 = -iBinarySearch;
                        int i24 = i23 - 2;
                        double d25 = dArr3[i24];
                        dArr7[i22] = (((length - d25) / (dArr3[i23 - 1] - d25)) + ((double) i24)) / ((double) 90);
                    }
                    i22++;
                }
                c0141a.f14111n = c0141a.f14099b * c0141a.f14106i;
            }
            c0141aArr[i18] = c0141a;
            aVar = this;
            dArr4 = dArr;
            i14 = i19;
            i13 = i17;
            i15 = i10;
            c10 = 0;
            i12 = 1;
        }
    }

    @Override // j1.b
    public final double b(double d10) {
        C0141a[] c0141aArr = this.f14096b;
        double d11 = c0141aArr[0].f14100c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > c0141aArr[c0141aArr.length - 1].f14101d) {
            d10 = c0141aArr[c0141aArr.length - 1].f14101d;
        }
        for (int i10 = 0; i10 < c0141aArr.length; i10++) {
            C0141a c0141a = c0141aArr[i10];
            if (d10 <= c0141a.f14101d) {
                if (c0141a.f14115r) {
                    return c0141a.b(d10);
                }
                c0141a.d(d10);
                C0141a c0141a2 = c0141aArr[i10];
                return (c0141a2.f14107j * c0141a2.f14112o) + c0141a2.f14109l;
            }
        }
        return Double.NaN;
    }

    @Override // j1.b
    public final void c(double d10, double[] dArr) {
        C0141a[] c0141aArr = this.f14096b;
        double d11 = c0141aArr[0].f14100c;
        if (d10 < d11) {
            d10 = d11;
        }
        if (d10 > c0141aArr[c0141aArr.length - 1].f14101d) {
            d10 = c0141aArr[c0141aArr.length - 1].f14101d;
        }
        for (int i10 = 0; i10 < c0141aArr.length; i10++) {
            C0141a c0141a = c0141aArr[i10];
            if (d10 <= c0141a.f14101d) {
                if (c0141a.f14115r) {
                    dArr[0] = c0141a.b(d10);
                    dArr[1] = c0141aArr[i10].c(d10);
                    return;
                } else {
                    c0141a.d(d10);
                    C0141a c0141a2 = c0141aArr[i10];
                    dArr[0] = (c0141a2.f14107j * c0141a2.f14112o) + c0141a2.f14109l;
                    dArr[1] = (c0141a2.f14108k * c0141a2.f14113p) + c0141a2.f14110m;
                    return;
                }
            }
        }
    }

    @Override // j1.b
    public final void d(double d10, float[] fArr) {
        C0141a[] c0141aArr = this.f14096b;
        double d11 = c0141aArr[0].f14100c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > c0141aArr[c0141aArr.length - 1].f14101d) {
            d10 = c0141aArr[c0141aArr.length - 1].f14101d;
        }
        for (int i10 = 0; i10 < c0141aArr.length; i10++) {
            C0141a c0141a = c0141aArr[i10];
            if (d10 <= c0141a.f14101d) {
                if (c0141a.f14115r) {
                    fArr[0] = (float) c0141a.b(d10);
                    fArr[1] = (float) c0141aArr[i10].c(d10);
                    return;
                } else {
                    c0141a.d(d10);
                    C0141a c0141a2 = c0141aArr[i10];
                    fArr[0] = (float) ((c0141a2.f14107j * c0141a2.f14112o) + c0141a2.f14109l);
                    fArr[1] = (float) ((c0141a2.f14108k * c0141a2.f14113p) + c0141a2.f14110m);
                    return;
                }
            }
        }
    }

    @Override // j1.b
    public final double e(double d10) {
        C0141a[] c0141aArr = this.f14096b;
        double d11 = c0141aArr[0].f14100c;
        if (d10 < d11) {
            d10 = d11;
        }
        if (d10 > c0141aArr[c0141aArr.length - 1].f14101d) {
            d10 = c0141aArr[c0141aArr.length - 1].f14101d;
        }
        for (int i10 = 0; i10 < c0141aArr.length; i10++) {
            C0141a c0141a = c0141aArr[i10];
            if (d10 <= c0141a.f14101d) {
                if (c0141a.f14115r) {
                    return c0141a.f14109l;
                }
                c0141a.d(d10);
                return c0141aArr[i10].a();
            }
        }
        return Double.NaN;
    }

    @Override // j1.b
    public final void f(double d10, double[] dArr) {
        C0141a[] c0141aArr = this.f14096b;
        double d11 = c0141aArr[0].f14100c;
        if (d10 < d11) {
            d10 = d11;
        } else if (d10 > c0141aArr[c0141aArr.length - 1].f14101d) {
            d10 = c0141aArr[c0141aArr.length - 1].f14101d;
        }
        for (int i10 = 0; i10 < c0141aArr.length; i10++) {
            C0141a c0141a = c0141aArr[i10];
            if (d10 <= c0141a.f14101d) {
                if (c0141a.f14115r) {
                    dArr[0] = c0141a.f14109l;
                    dArr[1] = c0141a.f14110m;
                    return;
                }
                c0141a.d(d10);
                dArr[0] = c0141aArr[i10].a();
                C0141a c0141a2 = c0141aArr[i10];
                double d12 = c0141a2.f14107j * c0141a2.f14113p;
                double d13 = (-c0141a2.f14108k) * c0141a2.f14112o;
                double dHypot = c0141a2.f14111n / Math.hypot(d12, d13);
                dArr[1] = c0141a2.f14114q ? (-d13) * dHypot : d13 * dHypot;
                return;
            }
        }
    }

    @Override // j1.b
    public final double[] g() {
        return this.f14095a;
    }
}
