package okhttp3;

import androidx.credentials.d1;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l {

    @NotNull
    public final String a;

    @NotNull
    public final String b;
    public final long c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public static final a n = new a();
    public static final Pattern j = Pattern.compile("(\\d{2,4})[^\\d]*");
    public static final Pattern k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
    public static final Pattern l = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    public static final class a {
        public static int a(int i, int i2, boolean z, String str) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && '9' >= cCharAt) || (('a' <= cCharAt && 'z' >= cCharAt) || (('A' <= cCharAt && 'Z' >= cCharAt) || cCharAt == ':'))) == (!z)) {
                    return i;
                }
                i++;
            }
            return i2;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x00a6  */
        public static long b(int i, String str) {
            int iA = a(0, i, false, str);
            Matcher matcher = l.m.matcher(str);
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int iC = -1;
            int i5 = -1;
            int i6 = -1;
            while (iA < i) {
                int iA2 = a(iA + 1, i, true, str);
                matcher.region(iA, iA2);
                if (i3 == -1 && matcher.usePattern(l.m).matches()) {
                    String strGroup = matcher.group(1);
                    kotlin.jvm.internal.i.e(strGroup, "matcher.group(1)");
                    i3 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    kotlin.jvm.internal.i.e(strGroup2, "matcher.group(2)");
                    i5 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    kotlin.jvm.internal.i.e(strGroup3, "matcher.group(3)");
                    i6 = Integer.parseInt(strGroup3);
                } else if (i4 == -1 && matcher.usePattern(l.l).matches()) {
                    String strGroup4 = matcher.group(1);
                    kotlin.jvm.internal.i.e(strGroup4, "matcher.group(1)");
                    i4 = Integer.parseInt(strGroup4);
                } else if (iC == -1) {
                    Pattern pattern = l.k;
                    if (matcher.usePattern(pattern).matches()) {
                        String strGroup5 = matcher.group(1);
                        kotlin.jvm.internal.i.e(strGroup5, "matcher.group(1)");
                        Locale locale = Locale.US;
                        kotlin.jvm.internal.i.e(locale, "Locale.US");
                        String lowerCase = strGroup5.toLowerCase(locale);
                        kotlin.jvm.internal.i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                        String strPattern = pattern.pattern();
                        kotlin.jvm.internal.i.e(strPattern, "MONTH_PATTERN.pattern()");
                        iC = kotlin.text.w.C(strPattern, lowerCase, 0, false, 6) / 4;
                    } else if (i2 != -1 && matcher.usePattern(l.j).matches()) {
                        String strGroup6 = matcher.group(1);
                        kotlin.jvm.internal.i.e(strGroup6, "matcher.group(1)");
                        i2 = Integer.parseInt(strGroup6);
                    }
                } else if (i2 != -1) {
                }
                iA = a(iA2 + 1, i, false, str);
            }
            if (70 <= i2 && 99 >= i2) {
                i2 += 1900;
            }
            if (i2 >= 0 && 69 >= i2) {
                i2 += 2000;
            }
            if (!(i2 >= 1601)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iC == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i4 || 31 < i4) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i3 < 0 || 23 < i3) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i5 < 0 || 59 < i5) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i6 < 0 || 59 < i6) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(wy1.d.e);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i2);
            gregorianCalendar.set(2, iC - 1);
            gregorianCalendar.set(5, i4);
            gregorianCalendar.set(11, i3);
            gregorianCalendar.set(12, i5);
            gregorianCalendar.set(13, i6);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
    }

    public l(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = str2;
        this.c = j2;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.i.a(lVar.a, this.a) && kotlin.jvm.internal.i.a(lVar.b, this.b) && lVar.c == this.c && kotlin.jvm.internal.i.a(lVar.d, this.d) && kotlin.jvm.internal.i.a(lVar.e, this.e) && lVar.f == this.f && lVar.g == this.g && lVar.h == this.h && lVar.i == this.i;
    }

    @IgnoreJRERequirement
    public final int hashCode() {
        int iA = d1.a(d1.a(527, 31, this.a), 31, this.b);
        long j2 = this.c;
        return ((((((d1.a(d1.a((iA + ((int) (j2 ^ (j2 >>> 32)))) * 31, 31, this.d), 31, this.e) + (this.f ? 1231 : 1237)) * 31) + (this.g ? 1231 : 1237)) * 31) + (this.h ? 1231 : 1237)) * 31) + (this.i ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('=');
        sb.append(this.b);
        if (this.h) {
            long j2 = this.c;
            if (j2 == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                String str = yy1.c.a.get().format(new Date(j2));
                kotlin.jvm.internal.i.e(str, "STANDARD_DATE_FORMAT.get().format(this)");
                sb.append(str);
            }
        }
        if (!this.i) {
            sb.append("; domain=");
            sb.append(this.d);
        }
        sb.append("; path=");
        sb.append(this.e);
        if (this.f) {
            sb.append("; secure");
        }
        if (this.g) {
            sb.append("; httponly");
        }
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "toString()");
        return string;
    }
}
