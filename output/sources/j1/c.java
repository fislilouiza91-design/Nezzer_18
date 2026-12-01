package j1;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f56834b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f56835c = {"standard", "accelerate", "decelerate", "linear"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f56836a = "identity";

    public static class a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final double f56837d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final double f56838e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final double f56839f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final double f56840g;

        public a(String str) {
            this.f56836a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f56837d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i12 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i12);
            this.f56838e = Double.parseDouble(str.substring(i12, iIndexOf3).trim());
            int i13 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i13);
            this.f56839f = Double.parseDouble(str.substring(i13, iIndexOf4).trim());
            int i14 = iIndexOf4 + 1;
            this.f56840g = Double.parseDouble(str.substring(i14, str.indexOf(41, i14)).trim());
        }

        @Override // j1.c
        public final double a(double d12) {
            if (d12 <= 0.0d) {
                return 0.0d;
            }
            if (d12 >= 1.0d) {
                return 1.0d;
            }
            double d13 = 0.5d;
            double d14 = 0.5d;
            while (d13 > 0.01d) {
                d13 *= 0.5d;
                d14 = d(d14) < d12 ? d14 + d13 : d14 - d13;
            }
            double d15 = d14 - d13;
            double d16 = d(d15);
            double d17 = d14 + d13;
            double d18 = d(d17);
            double dE = e(d15);
            return (((d12 - d16) * (e(d17) - dE)) / (d18 - d16)) + dE;
        }

        @Override // j1.c
        public final double b(double d12) {
            double d13 = 0.5d;
            double d14 = 0.5d;
            while (d13 > 1.0E-4d) {
                d13 *= 0.5d;
                d14 = d(d14) < d12 ? d14 + d13 : d14 - d13;
            }
            double d15 = d14 - d13;
            double d16 = d14 + d13;
            return (e(d16) - e(d15)) / (d(d16) - d(d15));
        }

        public final double d(double d12) {
            double d13 = 1.0d - d12;
            double d14 = 3.0d * d13;
            double d15 = d13 * d14 * d12;
            double d16 = d14 * d12 * d12;
            return (this.f56839f * d16) + (this.f56837d * d15) + (d12 * d12 * d12);
        }

        public final double e(double d12) {
            double d13 = 1.0d - d12;
            double d14 = 3.0d * d13;
            double d15 = d13 * d14 * d12;
            double d16 = d14 * d12 * d12;
            return (this.f56840g * d16) + (this.f56838e * d15) + (d12 * d12 * d12);
        }
    }

    public static c c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        switch (str) {
            case "accelerate":
                return new a("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new a("cubic(0.0, 0.0, 0.2, 0.95)");
            case "linear":
                return new a("cubic(1, 1, 0, 0)");
            case "standard":
                return new a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                Arrays.toString(f56835c);
                return f56834b;
        }
    }

    public double b(double d12) {
        return 1.0d;
    }

    public final String toString() {
        return this.f56836a;
    }

    public double a(double d12) {
        return d12;
    }
}
