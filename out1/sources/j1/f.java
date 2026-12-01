package j1;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f14130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double[] f14131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double[] f14132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14133d;

    public final void a(double d10, float f10) {
        int length = this.f14130a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f14131b, d10);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f14131b = Arrays.copyOf(this.f14131b, length);
        this.f14130a = Arrays.copyOf(this.f14130a, length);
        this.f14132c = new double[length];
        double[] dArr = this.f14131b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f14131b[iBinarySearch] = d10;
        this.f14130a[iBinarySearch] = f10;
    }

    public final double b(double d10) {
        if (d10 <= 0.0d) {
            d10 = 1.0E-5d;
        } else if (d10 >= 1.0d) {
            d10 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f14131b, d10);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return 0.0d;
        }
        int i10 = -iBinarySearch;
        int i11 = i10 - 1;
        float[] fArr = this.f14130a;
        float f10 = fArr[i11];
        int i12 = i10 - 2;
        float f11 = fArr[i12];
        double[] dArr = this.f14131b;
        double d11 = dArr[i11];
        double d12 = dArr[i12];
        double d13 = ((double) (f10 - f11)) / (d11 - d12);
        return (((double) f11) - (d13 * d12)) + (d10 * d13);
    }

    public final double c(double d10) {
        if (d10 < 0.0d) {
            d10 = 0.0d;
        } else if (d10 > 1.0d) {
            d10 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f14131b, d10);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i10 = -iBinarySearch;
        int i11 = i10 - 1;
        float[] fArr = this.f14130a;
        float f10 = fArr[i11];
        int i12 = i10 - 2;
        float f11 = fArr[i12];
        double[] dArr = this.f14131b;
        double d11 = dArr[i11];
        double d12 = dArr[i12];
        double d13 = ((double) (f10 - f11)) / (d11 - d12);
        return ((((d10 * d10) - (d12 * d12)) * d13) / 2.0d) + ((d10 - d12) * (((double) f11) - (d13 * d12))) + this.f14132c[i12];
    }

    public final double d(double d10) {
        double dAbs;
        switch (this.f14133d) {
            case 1:
                return Math.signum(0.5d - (c(d10) % 1.0d));
            case 2:
                dAbs = Math.abs((((c(d10) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((c(d10) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((c(d10) * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(c(d10) * 6.283185307179586d);
            case 6:
                double dAbs2 = 1.0d - Math.abs(((c(d10) * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            default:
                return Math.sin(c(d10) * 6.283185307179586d);
        }
        return 1.0d - dAbs;
    }

    public final String toString() {
        return "pos =" + Arrays.toString(this.f14131b) + " period=" + Arrays.toString(this.f14130a);
    }
}
