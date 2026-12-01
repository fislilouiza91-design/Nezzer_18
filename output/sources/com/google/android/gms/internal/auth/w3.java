package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v3 f43748a;

    static {
        if (s3.f43712e && s3.f43711d) {
            int i12 = z0.f43765a;
        }
        f43748a = new v3();
    }

    public static /* bridge */ /* synthetic */ int a(byte[] bArr, int i12, int i13) {
        int i14 = i13 - i12;
        byte b12 = bArr[i12 - 1];
        if (i14 == 0) {
            if (b12 > -12) {
                return -1;
            }
            return b12;
        }
        if (i14 == 1) {
            byte b13 = bArr[i12];
            if (b12 > -12 || b13 > -65) {
                return -1;
            }
            return (b13 << 8) ^ b12;
        }
        if (i14 != 2) {
            throw new AssertionError();
        }
        byte b14 = bArr[i12];
        byte b15 = bArr[i12 + 1];
        if (b12 > -12 || b14 > -65 || b15 > -65) {
            return -1;
        }
        return (b15 << 16) ^ ((b14 << 8) ^ b12);
    }
}
