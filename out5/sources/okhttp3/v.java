package okhttp3;

import aa0.z0;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class v {
    public final String a;

    @NotNull
    public final String b;
    public final String[] c;
    public static final a f = new a();
    public static final Pattern d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    public static final Pattern e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    public static final class a {
        @JvmStatic
        @JvmName(name = MtopConnection.REQ_MODE_GET)
        @NotNull
        public static v a(@NotNull String toMediaType) {
            kotlin.jvm.internal.i.f(toMediaType, "$this$toMediaType");
            Matcher matcher = v.d.matcher(toMediaType);
            if (!matcher.lookingAt()) {
                throw new IllegalArgumentException(androidx.room.j.c('\"', "No subtype found for: \"", toMediaType).toString());
            }
            String strGroup = matcher.group(1);
            kotlin.jvm.internal.i.e(strGroup, "typeSubtype.group(1)");
            Locale locale = Locale.US;
            kotlin.jvm.internal.i.e(locale, "Locale.US");
            String lowerCase = strGroup.toLowerCase(locale);
            kotlin.jvm.internal.i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            String strGroup2 = matcher.group(2);
            kotlin.jvm.internal.i.e(strGroup2, "typeSubtype.group(2)");
            kotlin.jvm.internal.i.e(strGroup2.toLowerCase(locale), "(this as java.lang.String).toLowerCase(locale)");
            ArrayList arrayList = new ArrayList();
            Matcher matcher2 = v.e.matcher(toMediaType);
            int iEnd = matcher.end();
            while (iEnd < toMediaType.length()) {
                matcher2.region(iEnd, toMediaType.length());
                if (!matcher2.lookingAt()) {
                    StringBuilder sb = new StringBuilder("Parameter is not formatted correctly: \"");
                    String strSubstring = toMediaType.substring(iEnd);
                    kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    sb.append(strSubstring);
                    sb.append("\" for: \"");
                    throw new IllegalArgumentException(z0.b(sb, toMediaType, '\"').toString());
                }
                String strGroup3 = matcher2.group(1);
                if (strGroup3 == null) {
                    iEnd = matcher2.end();
                } else {
                    String strGroup4 = matcher2.group(2);
                    if (strGroup4 == null) {
                        strGroup4 = matcher2.group(3);
                    } else if (kotlin.text.t.t(strGroup4, "'", false) && kotlin.text.t.l(strGroup4, "'", false) && strGroup4.length() > 2) {
                        strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                        kotlin.jvm.internal.i.e(strGroup4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    }
                    arrayList.add(strGroup3);
                    arrayList.add(strGroup4);
                    iEnd = matcher2.end();
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return new v(toMediaType, lowerCase, (String[]) array);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        @JvmStatic
        @JvmName(name = "parse")
        @Nullable
        public static v b(@NotNull String toMediaTypeOrNull) {
            kotlin.jvm.internal.i.f(toMediaTypeOrNull, "$this$toMediaTypeOrNull");
            try {
                return a(toMediaTypeOrNull);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    public v(String str, String str2, String[] strArr) {
        this.a = str;
        this.b = str2;
        this.c = strArr;
    }

    @JvmOverloads
    @Nullable
    public final Charset a(@Nullable Charset charset) {
        String str;
        String[] strArr = this.c;
        kotlin.jvm.internal.i.f(strArr, "<this>");
        kotlin.ranges.c cVarD = kotlin.ranges.h.d(new IntRange(0, strArr.length - 1), 2);
        int first = cVarD.getFirst();
        int last = cVarD.getLast();
        int step = cVarD.getStep();
        if (step < 0 ? first >= last : first <= last) {
            while (true) {
                if (!kotlin.text.t.m(strArr[first], "charset", true)) {
                    if (first == last) {
                        str = null;
                        break;
                    }
                    first += step;
                } else {
                    str = strArr[first + 1];
                    break;
                }
            }
        } else {
            str = null;
            break;
        }
        if (str == null) {
            return charset;
        }
        try {
            return Charset.forName(str);
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof v) && kotlin.jvm.internal.i.a(((v) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public final String toString() {
        return this.a;
    }
}
