package com.google.android.gms.internal.fido;

import java.io.IOException;
import java.math.RoundingMode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class a0 {
    public static final x a;

    static {
        new y("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new y("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new z("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new z("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        a = new x(new w("base16()", "0123456789ABCDEF".toCharArray()));
    }

    public abstract void a(StringBuilder sb, byte[] bArr, int i) throws IOException;

    public final String b(int i, byte[] bArr) {
        j.b(0, i, bArr.length);
        w wVar = ((z) this).b;
        int i2 = wVar.e;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(c0.a(i, wVar.f) * i2);
        try {
            a(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
