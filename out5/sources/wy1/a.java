package wy1;

import androidx.room.j;
import gz1.g;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {
    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ad A[LOOP:1: B:54:0x00a0->B:58:0x00ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x00b3 A[EDGE_INSN: B:80:0x00b3->B:59:0x00b3 BREAK  A[LOOP:1: B:54:0x00a0->B:58:0x00ad], SYNTHETIC] */
    public static final InetAddress a(int i, int i2, String str) {
        int i3;
        int i4;
        int iP;
        byte[] bArr = new byte[16];
        int i5 = 0;
        int i6 = -1;
        int i7 = -1;
        int i8 = i;
        while (i8 < i2) {
            if (i5 == 16) {
                return null;
            }
            int i9 = i8 + 2;
            if (i9 <= i2 && t.s(str, i8, "::", false)) {
                if (i6 != -1) {
                    return null;
                }
                i5 += 2;
                i6 = i5;
                if (i9 == i2) {
                    break;
                }
                i7 = i9;
                i8 = i7;
                i3 = 0;
                while (i8 < i2) {
                    iP = d.p(str.charAt(i8));
                    if (iP == -1) {
                        break;
                        break;
                    }
                    i3 = (i3 << 4) + iP;
                    i8++;
                }
                i4 = i8 - i7;
                return i4 == 0 ? null : null;
            }
            if (i5 != 0) {
                if (!t.s(str, i8, ":", false)) {
                    if (!t.s(str, i8, ".", false)) {
                        return null;
                    }
                    int i10 = i5 - 2;
                    int i11 = i10;
                    while (i7 < i2) {
                        if (i11 == 16) {
                            return null;
                        }
                        if (i11 != i10) {
                            if (str.charAt(i7) != '.') {
                                return null;
                            }
                            i7++;
                        }
                        int i12 = i7;
                        int i13 = 0;
                        while (i12 < i2) {
                            char cCharAt = str.charAt(i12);
                            if (i.h(cCharAt, 48) < 0 || i.h(cCharAt, 57) > 0) {
                                break;
                            }
                            if ((i13 == 0 && i7 != i12) || (i13 = ((i13 * 10) + cCharAt) - 48) > 255) {
                                return null;
                            }
                            i12++;
                        }
                        if (i12 - i7 == 0) {
                            return null;
                        }
                        bArr[i11] = (byte) i13;
                        i11++;
                        i7 = i12;
                    }
                    if (i11 != i5 + 2) {
                        return null;
                    }
                    i5 += 2;
                    break;
                }
                i8++;
            }
            i7 = i8;
            i8 = i7;
            i3 = 0;
            while (i8 < i2) {
                iP = d.p(str.charAt(i8));
                if (iP == -1) {
                    break;
                }
                i3 = (i3 << 4) + iP;
                i8++;
            }
            i4 = i8 - i7;
            if (i4 == 0 && i4 <= 4) {
                int i14 = i5 + 1;
                bArr[i5] = (byte) (255 & (i3 >>> 8));
                i5 += 2;
                bArr[i14] = (byte) (i3 & 255);
            }
        }
        if (i5 != 16) {
            if (i6 == -1) {
                return null;
            }
            int i15 = i5 - i6;
            System.arraycopy(bArr, i6, bArr, 16 - i15, i15);
            Arrays.fill(bArr, i6, (16 - i5) + i6, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    @Nullable
    public static final String b(@NotNull String toCanonicalHost) {
        i.f(toCanonicalHost, "$this$toCanonicalHost");
        int i = 0;
        int i2 = -1;
        if (!w.u(toCanonicalHost, ":", false)) {
            try {
                String ascii = IDN.toASCII(toCanonicalHost);
                i.e(ascii, "IDN.toASCII(host)");
                Locale locale = Locale.US;
                i.e(locale, "Locale.US");
                String lowerCase = ascii.toLowerCase(locale);
                i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = lowerCase.charAt(i3);
                    if (i.h(cCharAt, 31) <= 0 || i.h(cCharAt, 127) >= 0 || w.B(" #%/:?@[\\]", cCharAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressA = (t.t(toCanonicalHost, "[", false) && t.l(toCanonicalHost, "]", false)) ? a(1, toCanonicalHost.length() - 1, toCanonicalHost) : a(0, toCanonicalHost.length(), toCanonicalHost);
        if (inetAddressA == null) {
            return null;
        }
        byte[] address = inetAddressA.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressA.getHostAddress();
            }
            throw new AssertionError(j.c('\'', "Invalid IPv6 address: '", toCanonicalHost));
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < address.length) {
            int i6 = i4;
            while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i2 = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        g gVar = new g();
        while (i < address.length) {
            if (i == i2) {
                gVar.q0(58);
                i += i5;
                if (i == 16) {
                    gVar.q0(58);
                }
            } else {
                if (i > 0) {
                    gVar.q0(58);
                }
                byte b = address[i];
                byte[] bArr = d.a;
                gVar.s0(((b & 255) << 8) | (address[i + 1] & 255));
                i += 2;
            }
        }
        return gVar.j0();
    }
}
