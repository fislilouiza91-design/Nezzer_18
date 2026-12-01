package com.ta.audid.utils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RC4 {
    private static final String RC4_PK = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f48868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f48869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48870c;
    }

    private static a prepareKey(String str) {
        if (str == null) {
            return null;
        }
        a aVar = new a();
        aVar.f48868a = new int[256];
        for (int i12 = 0; i12 < 256; i12++) {
            aVar.f48868a[i12] = i12;
        }
        aVar.f48869b = 0;
        aVar.f48870c = 0;
        int length = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < 256; i14++) {
            try {
                char cCharAt = str.charAt(length);
                int[] iArr = aVar.f48868a;
                int i15 = iArr[i14];
                i13 = ((cCharAt + i15) + i13) % 256;
                iArr[i14] = iArr[i13];
                iArr[i13] = i15;
                length = (length + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return aVar;
    }

    public static byte[] rc4(byte[] bArr) {
        a aVarPrepareKey;
        if (bArr == null || (aVarPrepareKey = prepareKey(RC4_PK)) == null) {
            return null;
        }
        return rc4(bArr, aVarPrepareKey);
    }

    private static byte[] rc4(byte[] bArr, a aVar) {
        if (bArr == null || aVar == null) {
            return null;
        }
        int i12 = aVar.f48869b;
        int i13 = aVar.f48870c;
        for (int i14 = 0; i14 < bArr.length; i14++) {
            i12 = (i12 + 1) % 256;
            int[] iArr = aVar.f48868a;
            int i15 = iArr[i12];
            i13 = (i13 + i15) % 256;
            iArr[i12] = iArr[i13];
            iArr[i13] = i15;
            int i16 = (iArr[i12] + i15) % 256;
            bArr[i14] = (byte) (iArr[i16] ^ bArr[i14]);
        }
        aVar.f48869b = i12;
        aVar.f48870c = i13;
        return bArr;
    }
}
