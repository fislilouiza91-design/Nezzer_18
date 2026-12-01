package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.math.RoundingMode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f43783a;

    static {
        new y("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new y("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new z("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new z("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        f43783a = new x(new w("base16()", "0123456789ABCDEF".toCharArray()));
    }

    public abstract void a(StringBuilder sb2, byte[] bArr, int i12) throws IOException;

    public final String b(int i12, byte[] bArr) {
        j.b(0, i12, bArr.length);
        w wVar = ((z) this).f43833b;
        int i13 = wVar.f43825e;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb2 = new StringBuilder(c0.a(i12, wVar.f43826f) * i13);
        try {
            a(sb2, bArr, i12);
            return sb2.toString();
        } catch (IOException e12) {
            throw new AssertionError(e12);
        }
    }
}
