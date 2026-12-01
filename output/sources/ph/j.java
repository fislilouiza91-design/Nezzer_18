package ph;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f65694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f65695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f65696c;
    }

    public static byte[] a(byte[] bArr) {
        if (bArr != null) {
            a aVar = new a();
            aVar.f65694a = new int[256];
            for (int i12 = 0; i12 < 256; i12++) {
                aVar.f65694a[i12] = i12;
            }
            aVar.f65695b = 0;
            aVar.f65696c = 0;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < 256; i15++) {
                try {
                    char cCharAt = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK".charAt(i13);
                    int[] iArr = aVar.f65694a;
                    int i16 = iArr[i15];
                    i14 = ((cCharAt + i16) + i14) % 256;
                    iArr[i15] = iArr[i14];
                    iArr[i14] = i16;
                    i13 = (i13 + 1) % 256;
                } catch (Exception unused) {
                    aVar = null;
                }
            }
            if (aVar != null) {
                int i17 = aVar.f65695b;
                int i18 = aVar.f65696c;
                for (int i19 = 0; i19 < bArr.length; i19++) {
                    i17 = (i17 + 1) % 256;
                    int[] iArr2 = aVar.f65694a;
                    int i22 = iArr2[i17];
                    i18 = (i18 + i22) % 256;
                    iArr2[i17] = iArr2[i18];
                    iArr2[i18] = i22;
                    bArr[i19] = (byte) (iArr2[(iArr2[i17] + i22) % 256] ^ bArr[i19]);
                }
                aVar.f65695b = i17;
                aVar.f65696c = i18;
                return bArr;
            }
        }
        return null;
    }
}
