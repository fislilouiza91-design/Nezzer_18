package kotlin.text;

import kotlin.SinceKotlin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class s extends r {
    @NotNull
    public static void d(@NotNull StringBuilder sb2, @NotNull String... strArr) {
        for (String str : strArr) {
            sb2.append(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x011c  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    public static final boolean e(String str) {
        boolean z12;
        boolean z13;
        int i12;
        String str2;
        boolean z14;
        int length = str.length() - 1;
        int i13 = 0;
        while (i13 <= length && str.charAt(i13) <= ' ') {
            i13++;
        }
        if (i13 > length) {
            return false;
        }
        while (length > i13 && str.charAt(length) <= ' ') {
            length--;
        }
        if (str.charAt(i13) == '+' || str.charAt(i13) == '-') {
            i13++;
        }
        if (i13 > length) {
            return false;
        }
        if (str.charAt(i13) != '0') {
            z12 = true;
            z13 = false;
        } else {
            int i14 = i13 + 1;
            if (i14 > length) {
                return true;
            }
            if ((str.charAt(i14) | ' ') == 120) {
                int i15 = i13 + 2;
                int i16 = i15;
                while (true) {
                    if (i16 > length) {
                        z12 = true;
                        break;
                    }
                    char cCharAt = str.charAt(i16);
                    z12 = true;
                    if (((cCharAt - '0') & 65535) >= 10 && (((cCharAt | ' ') - 97) & 65535) >= 6) {
                        break;
                    }
                    i16++;
                }
                boolean z15 = i15 != i16;
                if (i16 > length) {
                    i13 = -1;
                } else {
                    if (str.charAt(i16) == '.') {
                        int i17 = i16 + 1;
                        int i18 = i17;
                        while (i18 <= length) {
                            char cCharAt2 = str.charAt(i18);
                            if (((cCharAt2 - '0') & 65535) >= 10 && (((cCharAt2 | ' ') - 97) & 65535) >= 6) {
                                break;
                            }
                            i18++;
                        }
                        z14 = i17 != i18;
                        i16 = i18;
                    } else {
                        z14 = false;
                    }
                    i13 = (z15 || z14) ? i16 : -1;
                }
                if (i13 == -1 || i13 > length) {
                    return false;
                }
                z13 = true;
            } else {
                z12 = true;
                z13 = false;
            }
        }
        if (!z13) {
            int i19 = i13;
            while (i19 <= length && ((str.charAt(i19) - '0') & 65535) < 10) {
                i19++;
            }
            boolean z16 = i13 != i19;
            if (i19 > length) {
                i13 = i19;
            } else {
                if (str.charAt(i19) == '.') {
                    int i22 = i19 + 1;
                    i12 = i22;
                    while (i12 <= length && ((str.charAt(i12) - '0') & 65535) < 10) {
                        i12++;
                    }
                    boolean z17 = i22 != i12;
                    if (!z16 || z17) {
                        i13 = i12;
                    } else {
                        if (length == i12 + 2) {
                            str2 = "NaN";
                        } else {
                            str2 = length == i12 + 7 ? "Infinity" : null;
                        }
                        i13 = (str2 != null && w.z(i12, str, str2, false) == i12) ? length + 1 : -1;
                    }
                } else {
                    i12 = i19;
                }
                if (z16) {
                    i13 = i12;
                } else {
                    i13 = i12;
                }
            }
            if (i13 == -1) {
                return false;
            }
            if (i13 > length) {
                return z12;
            }
        }
        int i23 = i13 + 1;
        int iCharAt = str.charAt(i13) | ' ';
        if (iCharAt != (z13 ? 112 : 101)) {
            if (z13 || (!(iCharAt == 102 || iCharAt == 100) || i23 <= length)) {
                return false;
            }
            return z12;
        }
        if (i23 > length) {
            return false;
        }
        if ((str.charAt(i23) == '+' || str.charAt(i23) == '-') && (i23 = i13 + 2) > length) {
            return false;
        }
        while (i23 <= length && ((str.charAt(i23) - '0') & 65535) < 10) {
            i23++;
        }
        if (i23 > length) {
            return z12;
        }
        if (i23 != length) {
            return false;
        }
        int iCharAt2 = str.charAt(i23) | ' ';
        if (iCharAt2 == 102 || iCharAt2 == 100) {
            return z12;
        }
        return false;
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static Double f(@NotNull String str) {
        try {
            if (e(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static Float g(@NotNull String str) {
        kotlin.jvm.internal.i.f(str, "<this>");
        try {
            if (e(str)) {
                return Float.valueOf(Float.parseFloat(str));
            }
        } catch (NumberFormatException unused) {
        }
        return null;
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static Integer h(@NotNull String str) {
        boolean z12;
        int i12;
        int i13;
        kotlin.jvm.internal.i.f(str, "<this>");
        c.a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i14 = 0;
        char cCharAt = str.charAt(0);
        int i15 = -2147483647;
        if (kotlin.jvm.internal.i.h(cCharAt, 48) < 0) {
            i12 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z12 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i15 = Integer.MIN_VALUE;
                z12 = true;
            }
        } else {
            z12 = false;
            i12 = 0;
        }
        int i16 = -59652323;
        while (i12 < length) {
            int iDigit = Character.digit((int) str.charAt(i12), 10);
            if (iDigit < 0) {
                return null;
            }
            if ((i14 < i16 && (i16 != -59652323 || i14 < (i16 = i15 / 10))) || (i13 = i14 * 10) < i15 + iDigit) {
                return null;
            }
            i14 = i13 - iDigit;
            i12++;
        }
        return z12 ? Integer.valueOf(i14) : Integer.valueOf(-i14);
    }

    @SinceKotlin(version = "1.1")
    @Nullable
    public static Long i(@NotNull String str) {
        boolean z12;
        kotlin.jvm.internal.i.f(str, "<this>");
        c.a(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        long j12 = -9223372036854775807L;
        if (kotlin.jvm.internal.i.h(cCharAt, 48) < 0) {
            z12 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                i12 = 1;
                z12 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j12 = Long.MIN_VALUE;
                i12 = 1;
            }
        } else {
            z12 = false;
        }
        long j13 = 0;
        long j14 = -256204778801521550L;
        while (i12 < length) {
            int iDigit = Character.digit((int) str.charAt(i12), 10);
            if (iDigit < 0) {
                return null;
            }
            if (j13 < j14) {
                if (j14 != -256204778801521550L) {
                    return null;
                }
                j14 = j12 / ((long) 10);
                if (j13 < j14) {
                    return null;
                }
            }
            long j15 = j13 * ((long) 10);
            long j16 = iDigit;
            if (j15 < j12 + j16) {
                return null;
            }
            j13 = j15 - j16;
            i12++;
        }
        return z12 ? Long.valueOf(j13) : Long.valueOf(-j13);
    }
}
