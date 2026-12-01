package ol1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {
    public static int a(b bVar, boolean z12) {
        int i12 = bVar.f64914b;
        int i13 = bVar.f64915c;
        int i14 = z12 ? i13 : i12;
        if (!z12) {
            i12 = i13;
        }
        int i15 = 0;
        for (int i16 = 0; i16 < i14; i16++) {
            byte b12 = -1;
            int i17 = 0;
            for (int i18 = 0; i18 < i12; i18++) {
                byte[][] bArr = bVar.f64913a;
                byte b13 = z12 ? bArr[i16][i18] : bArr[i18][i16];
                if (b13 == b12) {
                    i17++;
                } else {
                    if (i17 >= 5) {
                        i15 += i17 - 2;
                    }
                    b12 = b13;
                    i17 = 1;
                }
            }
            if (i17 >= 5) {
                i15 = (i17 - 2) + i15;
            }
        }
        return i15;
    }
}
