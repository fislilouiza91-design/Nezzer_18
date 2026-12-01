package kotlin.text;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nStringsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringsJVM.kt\nkotlin/text/StringsKt__StringsJVMKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,817:1\n1179#2,2:818\n1#3:820\n*S KotlinDebug\n*F\n+ 1 StringsJVM.kt\nkotlin/text/StringsKt__StringsJVMKt\n*L\n73#1:818,2\n*E\n"})
public class t extends s {
    @SinceKotlin(version = "1.5")
    public static boolean j(@Nullable CharSequence charSequence) {
        if (charSequence instanceof String) {
            return m((String) charSequence, "SORT", true);
        }
        if (charSequence != "SORT") {
            if (charSequence != null && charSequence.length() == 4) {
                int length = charSequence.length();
                for (int i = 0; i < length; i++) {
                    if (b.c(charSequence.charAt(i), "SORT".charAt(i), true)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @SinceKotlin(version = "1.4")
    @NotNull
    public static String k(@NotNull byte[] bArr) {
        return new String(bArr, d.b);
    }

    public static boolean l(@NotNull String str, @NotNull String suffix, boolean z) {
        kotlin.jvm.internal.i.f(str, "<this>");
        kotlin.jvm.internal.i.f(suffix, "suffix");
        return !z ? str.endsWith(suffix) : n(str.length() - suffix.length(), 0, suffix.length(), str, suffix, true);
    }

    public static boolean m(@Nullable String str, @Nullable String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static final boolean n(int i, int i2, int i3, @NotNull String str, @NotNull String other, boolean z) {
        kotlin.jvm.internal.i.f(str, "<this>");
        kotlin.jvm.internal.i.f(other, "other");
        return !z ? str.regionMatches(i, other, i2, i3) : str.regionMatches(z, i, other, i2, i3);
    }

    @NotNull
    public static String o(int i, @NotNull String str) {
        kotlin.jvm.internal.i.f(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(str.length() * i);
        if (1 <= i) {
            while (true) {
                sb.append((CharSequence) str);
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.i.c(string);
        return string;
    }

    @NotNull
    public static String p(@NotNull String str, @NotNull String oldValue, @NotNull String newValue) {
        kotlin.jvm.internal.i.f(str, "<this>");
        kotlin.jvm.internal.i.f(oldValue, "oldValue");
        kotlin.jvm.internal.i.f(newValue, "newValue");
        int iZ = w.z(0, str, oldValue, false);
        if (iZ < 0) {
            return str;
        }
        int length = oldValue.length();
        int i = length >= 1 ? length : 1;
        int length2 = newValue.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, iZ);
            sb.append(newValue);
            i2 = iZ + length;
            if (iZ >= str.length()) {
                break;
            }
            iZ = w.z(iZ + i, str, oldValue, false);
        } while (iZ > 0);
        sb.append((CharSequence) str, i2, str.length());
        String string = sb.toString();
        kotlin.jvm.internal.i.e(string, "toString(...)");
        return string;
    }

    public static String q(String str, char c, char c2) {
        kotlin.jvm.internal.i.f(str, "<this>");
        String strReplace = str.replace(c, c2);
        kotlin.jvm.internal.i.e(strReplace, "replace(...)");
        return strReplace;
    }

    public static String r(String str, String str2, String newValue) {
        kotlin.jvm.internal.i.f(str, "<this>");
        kotlin.jvm.internal.i.f(newValue, "newValue");
        int iC = w.C(str, str2, 0, false, 2);
        if (iC < 0) {
            return str;
        }
        int length = str2.length() + iC;
        if (length < iC) {
            throw new IndexOutOfBoundsException(androidx.room.j.d(length, "End index (", iC, ") is less than start index (", ")."));
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str, 0, iC);
        sb.append((CharSequence) newValue);
        sb.append((CharSequence) str, length, str.length());
        return sb.toString();
    }

    public static boolean s(@NotNull String str, int i, @NotNull String str2, boolean z) {
        kotlin.jvm.internal.i.f(str, "<this>");
        return !z ? str.startsWith(str2, i) : n(i, 0, str2.length(), str, str2, z);
    }

    public static boolean t(@NotNull String str, @NotNull String prefix, boolean z) {
        kotlin.jvm.internal.i.f(str, "<this>");
        kotlin.jvm.internal.i.f(prefix, "prefix");
        return !z ? str.startsWith(prefix) : n(0, 0, prefix.length(), str, prefix, z);
    }
}
