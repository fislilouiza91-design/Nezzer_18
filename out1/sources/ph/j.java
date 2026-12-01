package ph;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f15331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15332b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15333c;
    }

    public static byte[] a(byte[] bArr) {
        if (bArr != null) {
            a aVar = new a();
            aVar.f15331a = new int[256];
            for (int i10 = 0; i10 < 256; i10++) {
                aVar.f15331a[i10] = i10;
            }
            aVar.f15332b = 0;
            aVar.f15333c = 0;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < 256; i13++) {
                try {
                    char cCharAt = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK".charAt(i11);
                    int[] iArr = aVar.f15331a;
                    int i14 = iArr[i13];
                    i12 = ((cCharAt + i14) + i12) % 256;
                    iArr[i13] = iArr[i12];
                    iArr[i12] = i14;
                    i11 = (i11 + 1) % 256;
                } catch (Exception unused) {
                    aVar = null;
                }
            }
            if (aVar != null) {
                int i15 = aVar.f15332b;
                int i16 = aVar.f15333c;
                for (int i17 = 0; i17 < bArr.length; i17++) {
                    i15 = (i15 + 1) % 256;
                    int[] iArr2 = aVar.f15331a;
                    int i18 = iArr2[i15];
                    i16 = (i16 + i18) % 256;
                    iArr2[i15] = iArr2[i16];
                    iArr2[i16] = i18;
                    bArr[i17] = (byte) (iArr2[(iArr2[i15] + i18) % 256] ^ bArr[i17]);
                }
                aVar.f15332b = i15;
                aVar.f15333c = i16;
                return bArr;
            }
        }
        return null;
    }
}
