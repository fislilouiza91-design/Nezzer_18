package kotlin.time;

import androidx.core.os.l;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SinceKotlin(version = "1.6")
@JvmInline
@WasExperimental(markerClass = {ExperimentalTime.class})
@SourceDebugExtension({"SMAP\nDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1068:1\n38#1:1069\n38#1:1070\n38#1:1071\n38#1:1072\n38#1:1073\n501#1:1074\n518#1:1082\n170#2,6:1075\n1#3:1081\n*S KotlinDebug\n*F\n+ 1 Duration.kt\nkotlin/time/Duration\n*L\n39#1:1069\n40#1:1070\n275#1:1071\n295#1:1072\n479#1:1073\n728#1:1074\n819#1:1082\n770#1:1075,6\n*E\n"})
public final class b implements Comparable<b> {
    public static final long a;
    public static final long b;
    public static final /* synthetic */ int c = 0;

    static {
        int i = c.a;
        a = d.a(4611686018427387903L);
        b = d.a(-4611686018427387903L);
    }

    public static final long a(long j, long j2) {
        long j3 = 1000000;
        long j4 = j2 / j3;
        long j5 = j + j4;
        if (-4611686018426L > j5 || j5 >= 4611686018427L) {
            return d.a(kotlin.ranges.h.c(j5));
        }
        long j6 = ((j5 * j3) + (j2 - (j4 * j3))) << 1;
        int i = c.a;
        return j6;
    }

    public static final void b(int i, int i2, int i3, String str, StringBuilder sb) {
        CharSequence charSequenceSubSequence;
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strValueOf = String.valueOf(i2);
            i.f(strValueOf, "<this>");
            if (i3 < 0) {
                throw new IllegalArgumentException(l.c(i3, "Desired length ", " is less than zero."));
            }
            if (i3 <= strValueOf.length()) {
                charSequenceSubSequence = strValueOf.subSequence(0, strValueOf.length());
            } else {
                StringBuilder sb2 = new StringBuilder(i3);
                int length = i3 - strValueOf.length();
                int i4 = 1;
                if (1 <= length) {
                    while (true) {
                        sb2.append('0');
                        if (i4 == length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
                sb2.append((CharSequence) strValueOf);
                charSequenceSubSequence = sb2;
            }
            String string = charSequenceSubSequence.toString();
            int i5 = -1;
            int length2 = string.length() - 1;
            if (length2 >= 0) {
                while (true) {
                    int i6 = length2 - 1;
                    if (string.charAt(length2) != '0') {
                        i5 = length2;
                        break;
                    } else if (i6 < 0) {
                        break;
                    } else {
                        length2 = i6;
                    }
                }
            }
            int i7 = i5 + 1;
            if (i7 < 3) {
                sb.append((CharSequence) string, 0, i7);
            } else {
                sb.append((CharSequence) string, 0, ((i5 + 3) / 3) * 3);
            }
        }
        sb.append(str);
    }

    public static int d(long j) {
        if (j < 0 || (((int) j) & 1) == 0) {
            return i.i(j, 0L);
        }
        int i = (((int) j) & 1) - (((int) 0) & 1);
        return j < 0 ? -i : i;
    }

    public static final int h(long j) {
        if (i(j)) {
            return 0;
        }
        return (((int) j) & 1) == 1 ? (int) (((j >> 1) % ((long) 1000)) * ((long) 1000000)) : (int) ((j >> 1) % ((long) 1000000000));
    }

    public static final boolean i(long j) {
        return j == a || j == b;
    }

    public static final long j(long j, @NotNull DurationUnit unit) {
        i.f(unit, "unit");
        if (j == a) {
            return Long.MAX_VALUE;
        }
        if (j == b) {
            return Long.MIN_VALUE;
        }
        long j2 = j >> 1;
        DurationUnit sourceUnit = (((int) j) & 1) == 0 ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
        i.f(sourceUnit, "sourceUnit");
        return unit.getTimeUnit().convert(j2, sourceUnit.getTimeUnit());
    }

    @NotNull
    public static String k(long j) {
        long j2 = j;
        if (j2 == 0) {
            return "0s";
        }
        if (j2 == a) {
            return "Infinity";
        }
        if (j2 == b) {
            return "-Infinity";
        }
        int i = 0;
        boolean z = j2 < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j2 < 0) {
            j2 = ((long) (((int) j2) & 1)) + ((-(j2 >> 1)) << 1);
            int i2 = c.a;
        }
        long j3 = j(j2, DurationUnit.DAYS);
        int iJ = i(j2) ? 0 : (int) (j(j2, DurationUnit.HOURS) % ((long) 24));
        int iJ2 = i(j2) ? 0 : (int) (j(j2, DurationUnit.MINUTES) % ((long) 60));
        int iJ3 = i(j2) ? 0 : (int) (j(j2, DurationUnit.SECONDS) % ((long) 60));
        int iH = h(j2);
        boolean z2 = j3 != 0;
        boolean z3 = iJ != 0;
        boolean z4 = iJ2 != 0;
        boolean z5 = (iJ3 == 0 && iH == 0) ? false : true;
        if (z2) {
            sb.append(j3);
            sb.append('d');
            i = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iJ);
            sb.append('h');
            i = i3;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iJ2);
            sb.append('m');
            i = i4;
        }
        if (z5) {
            int i5 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iJ3 != 0 || z2 || z3 || z4) {
                b(iJ3, iH, 9, "s", sb);
            } else if (iH >= 1000000) {
                b(iH / 1000000, iH % 1000000, 6, "ms", sb);
            } else if (iH >= 1000) {
                b(iH / 1000, iH % 1000, 3, "us", sb);
            } else {
                sb.append(iH);
                sb.append("ns");
            }
            i = i5;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    @Override // java.lang.Comparable
    public final int compareTo(b bVar) {
        bVar.getClass();
        return d(0L);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        ((b) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return (int) 0;
    }

    @NotNull
    public final String toString() {
        return k(0L);
    }
}
