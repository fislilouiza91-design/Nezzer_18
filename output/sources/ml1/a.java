package ml1;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b[] f61982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f61983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61985d;

    public a(int i12, int i13) {
        this.f61982a = new b[i12];
        for (int i14 = 0; i14 < i12; i14++) {
            this.f61982a[i14] = new b(((i13 + 4) * 17) + 1);
        }
        this.f61985d = i13 * 17;
        this.f61984c = i12;
        this.f61983b = -1;
    }

    public final b a() {
        return this.f61982a[this.f61983b];
    }

    public final byte[][] b(int i12, int i13) {
        int i14 = this.f61984c;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i14 * i13, this.f61985d * i12);
        int i15 = i14 * i13;
        for (int i16 = 0; i16 < i15; i16++) {
            int i17 = (i15 - i16) - 1;
            byte[] bArr2 = this.f61982a[i16 / i13].f61986a;
            int length = bArr2.length * i12;
            byte[] bArr3 = new byte[length];
            for (int i18 = 0; i18 < length; i18++) {
                bArr3[i18] = bArr2[i18 / i12];
            }
            bArr[i17] = bArr3;
        }
        return bArr;
    }
}
