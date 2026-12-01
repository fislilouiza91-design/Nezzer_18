package py1;

import java.util.EmptyStackException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    public double[] a;
    public int b;

    public final double a() {
        int i = this.b;
        if (i == -1) {
            throw new EmptyStackException();
        }
        double[] dArr = this.a;
        this.b = i - 1;
        return dArr[i];
    }

    public final void b(double d) {
        int i = this.b + 1;
        double[] dArr = this.a;
        if (i == dArr.length) {
            double[] dArr2 = new double[((int) (((double) dArr.length) * 1.2d)) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, dArr.length);
            this.a = dArr2;
        }
        double[] dArr3 = this.a;
        int i2 = this.b + 1;
        this.b = i2;
        dArr3[i2] = d;
    }
}
