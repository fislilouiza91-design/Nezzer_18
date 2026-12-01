package gl;

import hl.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f13626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f13627b;

    public final byte[] a() {
        if (this.f13627b == null) {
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
            eVar.f13838a = new int[256];
            for (int i10 = 0; i10 < 256; i10++) {
                eVar.f13838a[i10] = i10;
            }
            eVar.f13839b = 0;
            eVar.f13840c = 0;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < 256; i13++) {
                try {
                    char cCharAt = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK".charAt(i11);
                    int[] iArr = eVar.f13838a;
                    int i14 = iArr[i13];
                    i12 = ((cCharAt + i14) + i12) % 256;
                    iArr[i13] = iArr[i12];
                    iArr[i12] = i14;
                    i11 = (i11 + 1) % 256;
                } catch (Exception unused) {
                    eVar = null;
                }
            }
            if (eVar != null) {
                int i15 = eVar.f13839b;
                int i16 = eVar.f13840c;
                for (int i17 = 0; i17 < 32; i17++) {
                    i15 = (i15 + 1) % 256;
                    int[] iArr2 = eVar.f13838a;
                    int i18 = iArr2[i15];
                    i16 = (i16 + i18) % 256;
                    iArr2[i15] = iArr2[i16];
                    iArr2[i16] = i18;
                    bArr[i17] = (byte) (iArr2[(iArr2[i15] + i18) % 256] ^ bArr[i17]);
                }
                eVar.f13839b = i15;
                eVar.f13840c = i16;
            } else {
                bArr = null;
            }
            this.f13627b = bArr;
        }
        return this.f13627b;
    }
}
