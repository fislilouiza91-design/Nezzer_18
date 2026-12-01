package j1;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f56846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f56847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f56848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f56849d;

    public final void a(double d12, float f12) {
        int length = this.f56846a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f56847b, d12);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f56847b = Arrays.copyOf(this.f56847b, length);
        this.f56846a = Arrays.copyOf(this.f56846a, length);
        this.f56848c = new double[length];
        double[] dArr = this.f56847b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f56847b[iBinarySearch] = d12;
        this.f56846a[iBinarySearch] = f12;
    }

    public final double b(double d12) {
        if (d12 <= 0.0d) {
            d12 = 1.0E-5d;
        } else if (d12 >= 1.0d) {
            d12 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f56847b, d12);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return 0.0d;
        }
        int i12 = -iBinarySearch;
        int i13 = i12 - 1;
        float[] fArr = this.f56846a;
        float f12 = fArr[i13];
        int i14 = i12 - 2;
        float f13 = fArr[i14];
        double[] dArr = this.f56847b;
        double d13 = dArr[i13];
        double d14 = dArr[i14];
        double d15 = ((double) (f12 - f13)) / (d13 - d14);
        return (((double) f13) - (d15 * d14)) + (d12 * d15);
    }

    public final double c(double d12) {
        if (d12 < 0.0d) {
            d12 = 0.0d;
        } else if (d12 > 1.0d) {
            d12 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f56847b, d12);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i12 = -iBinarySearch;
        int i13 = i12 - 1;
        float[] fArr = this.f56846a;
        float f12 = fArr[i13];
        int i14 = i12 - 2;
        float f13 = fArr[i14];
        double[] dArr = this.f56847b;
        double d13 = dArr[i13];
        double d14 = dArr[i14];
        double d15 = ((double) (f12 - f13)) / (d13 - d14);
        return ((((d12 * d12) - (d14 * d14)) * d15) / 2.0d) + ((d12 - d14) * (((double) f13) - (d15 * d14))) + this.f56848c[i14];
    }

    public final double d(double d12) {
        double dAbs;
        switch (this.f56849d) {
            case 1:
                return Math.signum(0.5d - (c(d12) % 1.0d));
            case 2:
                dAbs = Math.abs((((c(d12) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((c(d12) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((c(d12) * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(c(d12) * 6.283185307179586d);
            case 6:
                double dAbs2 = 1.0d - Math.abs(((c(d12) * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            default:
                return Math.sin(c(d12) * 6.283185307179586d);
        }
        return 1.0d - dAbs;
    }

    public final String toString() {
        return "pos =" + Arrays.toString(this.f56847b) + " period=" + Arrays.toString(this.f56846a);
    }
}
