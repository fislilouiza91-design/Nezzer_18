package kl1;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f57820d;

    public b(String str, int i12, int i13) {
        this.f57817a = str;
        this.f57819c = i12;
        this.f57818b = i13;
        byte[] bArr = new byte[i12 * i13];
        this.f57820d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    public final void a(int i12, int i13, int i14, int i15) {
        if (i12 < 0) {
            int i16 = this.f57818b;
            i12 += i16;
            i13 += 4 - ((i16 + 4) % 8);
        }
        int i17 = this.f57819c;
        if (i13 < 0) {
            i13 += i17;
            i12 += 4 - ((i17 + 4) % 8);
        }
        this.f57820d[(i12 * i17) + i13] = (byte) ((this.f57817a.charAt(i14) & (1 << (8 - i15))) == 0 ? 0 : 1);
    }

    public final void b(int i12, int i13, int i14) {
        int i15 = i12 - 2;
        int i16 = i13 - 2;
        a(i15, i16, i14, 1);
        int i17 = i13 - 1;
        a(i15, i17, i14, 2);
        int i18 = i12 - 1;
        a(i18, i16, i14, 3);
        a(i18, i17, i14, 4);
        a(i18, i13, i14, 5);
        a(i12, i16, i14, 6);
        a(i12, i17, i14, 7);
        a(i12, i13, i14, 8);
    }
}
