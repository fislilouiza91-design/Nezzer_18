package gl;

import hl.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f53749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f53750b;

    public final byte[] a() {
        if (this.f53750b == null) {
            byte[] bArr = new byte[32];
            bArr[0] = 66;
            bArr[1] = 37;
            bArr[2] = 42;
            bArr[3] = -119;
            bArr[4] = 118;
            bArr[5] = -104;
            bArr[6] = -30;
            bArr[7] = 4;
            bArr[8] = -95;
            bArr[9] = 15;
            bArr[10] = -26;
            bArr[11] = -12;
            bArr[12] = -75;
            bArr[13] = -102;
            bArr[14] = 71;
            bArr[15] = 23;
            bArr[16] = -3;
            bArr[17] = -120;
            bArr[18] = -1;
            bArr[19] = -57;
            bArr[20] = 42;
            bArr[21] = 99;
            bArr[22] = -16;
            bArr[23] = -101;
            bArr[24] = 103;
            bArr[25] = -74;
            bArr[26] = 93;
            bArr[27] = -114;
            bArr[28] = 112;
            bArr[29] = -26;
            bArr[30] = -24;
            bArr[31] = -24;
            e eVar = new e();
            eVar.f55061a = new int[256];
            for (int i12 = 0; i12 < 256; i12++) {
                eVar.f55061a[i12] = i12;
            }
            eVar.f55062b = 0;
            eVar.f55063c = 0;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < 256; i15++) {
                try {
                    char cCharAt = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK".charAt(i13);
                    int[] iArr = eVar.f55061a;
                    int i16 = iArr[i15];
                    i14 = ((cCharAt + i16) + i14) % 256;
                    iArr[i15] = iArr[i14];
                    iArr[i14] = i16;
                    i13 = (i13 + 1) % 256;
                } catch (Exception unused) {
                    eVar = null;
                }
            }
            if (eVar != null) {
                int i17 = eVar.f55062b;
                int i18 = eVar.f55063c;
                for (int i19 = 0; i19 < 32; i19++) {
                    i17 = (i17 + 1) % 256;
                    int[] iArr2 = eVar.f55061a;
                    int i22 = iArr2[i17];
                    i18 = (i18 + i22) % 256;
                    iArr2[i17] = iArr2[i18];
                    iArr2[i18] = i22;
                    bArr[i19] = (byte) (iArr2[(iArr2[i17] + i22) % 256] ^ bArr[i19]);
                }
                eVar.f55062b = i17;
                eVar.f55063c = i18;
            } else {
                bArr = null;
            }
            this.f53750b = bArr;
        }
        return this.f53750b;
    }
}
