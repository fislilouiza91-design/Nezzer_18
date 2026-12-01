package py1;

import java.util.EmptyStackException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f66063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f66064b;

    public final double a() {
        int i12 = this.f66064b;
        if (i12 == -1) {
            throw new EmptyStackException();
        }
        double[] dArr = this.f66063a;
        this.f66064b = i12 - 1;
        return dArr[i12];
    }

    public final void b(double d12) {
        int i12 = this.f66064b + 1;
        double[] dArr = this.f66063a;
        if (i12 == dArr.length) {
            double[] dArr2 = new double[((int) (((double) dArr.length) * 1.2d)) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, dArr.length);
            this.f66063a = dArr2;
        }
        double[] dArr3 = this.f66063a;
        int i13 = this.f66064b + 1;
        this.f66064b = i13;
        dArr3[i13] = d12;
    }
}
