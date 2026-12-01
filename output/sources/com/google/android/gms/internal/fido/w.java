package com.google.android.gms.internal.fido;

import java.math.RoundingMode;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f43822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f43825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f43826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f43827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f43828h;

    /* JADX WARN: Illegal instructions before constructor call */
    public w(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i12 = 0; i12 < cArr.length; i12++) {
            char c12 = cArr[i12];
            if (!(c12 < 128)) {
                throw new IllegalArgumentException(k.a("Non-ASCII character: %s", Character.valueOf(c12)));
            }
            if (!(bArr[c12] == -1)) {
                throw new IllegalArgumentException(k.a("Duplicate character: %s", Character.valueOf(c12)));
            }
            bArr[c12] = (byte) i12;
        }
        this(str, cArr, bArr, false);
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f43828h == wVar.f43828h && Arrays.equals(this.f43822b, wVar.f43822b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f43822b) + (true != this.f43828h ? 1237 : 1231);
    }

    public final String toString() {
        return this.f43821a;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0061 A[LOOP:0: B:16:0x005d->B:18:0x0061, LOOP_END] */
    public w(String str, char[] cArr, byte[] bArr, boolean z12) {
        int iNumberOfLeadingZeros;
        boolean[] zArr;
        int i12;
        this.f43821a = str;
        cArr.getClass();
        this.f43822b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            if (length > 0) {
                switch (b0.f43784a[roundingMode.ordinal()]) {
                    case 1:
                        if (((length - 1) & length) != 0) {
                            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                        }
                    case 2:
                    case 3:
                        iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(length);
                        this.f43824d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i13 = 1 << (3 - iNumberOfTrailingZeros);
                        this.f43825e = i13;
                        this.f43826f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros;
                        this.f43823c = length - 1;
                        this.f43827g = bArr;
                        zArr = new boolean[i13];
                        for (i12 = 0; i12 < this.f43826f; i12++) {
                            int i14 = this.f43824d;
                            RoundingMode roundingMode2 = RoundingMode.CEILING;
                            zArr[c0.a(i12 * 8, i14)] = true;
                        }
                        this.f43828h = z12;
                        return;
                    case 4:
                    case 5:
                        iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(length - 1);
                        this.f43824d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros2 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i15 = 1 << (3 - iNumberOfTrailingZeros2);
                        this.f43825e = i15;
                        this.f43826f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros2;
                        this.f43823c = length - 1;
                        this.f43827g = bArr;
                        zArr = new boolean[i15];
                        while (i12 < this.f43826f) {
                            int i16 = this.f43824d;
                            RoundingMode roundingMode3 = RoundingMode.CEILING;
                            zArr[c0.a(i12 * 8, i16)] = true;
                        }
                        this.f43828h = z12;
                        return;
                    case 6:
                    case 7:
                    case 8:
                        int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(length);
                        iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((((-1257966797) >>> iNumberOfLeadingZeros2) - length) >>> 31);
                        this.f43824d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros3 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i17 = 1 << (3 - iNumberOfTrailingZeros3);
                        this.f43825e = i17;
                        this.f43826f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros3;
                        this.f43823c = length - 1;
                        this.f43827g = bArr;
                        zArr = new boolean[i17];
                        while (i12 < this.f43826f) {
                            int i18 = this.f43824d;
                            RoundingMode roundingMode4 = RoundingMode.CEILING;
                            zArr[c0.a(i12 * 8, i18)] = true;
                        }
                        this.f43828h = z12;
                        return;
                    default:
                        throw new AssertionError();
                }
            } else {
                throw new IllegalArgumentException("x (0) must be > 0");
            }
        } catch (ArithmeticException e12) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(cArr.length, "Illegal alphabet length "), e12);
        }
    }
}
