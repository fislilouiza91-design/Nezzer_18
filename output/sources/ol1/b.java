package ol1;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[][] f64913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f64915c;

    public b(int i12, int i13) {
        this.f64913a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i13, i12);
        this.f64914b = i12;
        this.f64915c = i13;
    }

    public final byte a(int i12, int i13) {
        return this.f64913a[i13][i12];
    }

    public final void b(int i12, int i13, int i14) {
        this.f64913a[i13][i12] = (byte) i14;
    }

    public final void c(int i12, int i13, boolean z12) {
        this.f64913a[i13][i12] = z12 ? (byte) 1 : (byte) 0;
    }

    public final String toString() {
        int i12 = this.f64914b;
        int i13 = this.f64915c;
        StringBuilder sb2 = new StringBuilder((i12 * 2 * i13) + 2);
        for (int i14 = 0; i14 < i13; i14++) {
            byte[] bArr = this.f64913a[i14];
            for (int i15 = 0; i15 < i12; i15++) {
                byte b12 = bArr[i15];
                if (b12 == 0) {
                    sb2.append(" 0");
                } else if (b12 != 1) {
                    sb2.append("  ");
                } else {
                    sb2.append(" 1");
                }
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
