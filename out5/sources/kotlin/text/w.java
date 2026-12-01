package kotlin.text;

import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.SinceKotlin;
import kotlin.collections.y;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\n_StringsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _StringsJvm.kt\nkotlin/text/StringsKt___StringsJvmKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,108:1\n1260#2,14:109\n1584#2,14:123\n*S KotlinDebug\n*F\n+ 1 _StringsJvm.kt\nkotlin/text/StringsKt___StringsJvmKt\n*L\n45#1:109,14\n66#1:123,14\n*E\n"})
public class w extends t {
    public static final int A(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        kotlin.ranges.c cVar;
        if (z2) {
            int iY = y(charSequence);
            if (i > iY) {
                i = iY;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            kotlin.ranges.c.INSTANCE.getClass();
            cVar = new kotlin.ranges.c(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            cVar = new IntRange(i, i2);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int first = cVar.getFirst();
            int last = cVar.getLast();
            int step = cVar.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                int i3 = first;
                while (true) {
                    String str = (String) charSequence2;
                    boolean z3 = z;
                    if (t.n(0, i3, str.length(), str, (String) charSequence, z3)) {
                        return i3;
                    }
                    if (i3 != last) {
                        i3 += step;
                        z = z3;
                    }
                }
            }
        } else {
            boolean z4 = z;
            int first2 = cVar.getFirst();
            int last2 = cVar.getLast();
            int step2 = cVar.getStep();
            if ((step2 > 0 && first2 <= last2) || (step2 < 0 && last2 <= first2)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z5 = z4;
                    z4 = z5;
                    if (H(charSequence4, 0, charSequence3, first2, charSequence2.length(), z5)) {
                        return first2;
                    }
                    if (first2 != last2) {
                        first2 += step2;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    }
                }
            }
        }
        return -1;
    }

    public static int B(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        return !(charSequence instanceof String) ? D(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int C(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return z(i, charSequence, str, z);
    }

    public static final int D(@NotNull CharSequence charSequence, @NotNull char[] cArr, int i, boolean z) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i);
        }
        if (i < 0) {
            i = 0;
        }
        int iY = y(charSequence);
        if (i > iY) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (b.c(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == iY) {
                return -1;
            }
            i++;
        }
    }

    public static boolean E(@NotNull CharSequence charSequence) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!c.b(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int F(CharSequence charSequence, String string, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = y(charSequence);
        }
        int i3 = i;
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        kotlin.jvm.internal.i.f(string, "string");
        return !(charSequence instanceof String) ? A(charSequence, string, i3, 0, false, true) : ((String) charSequence).lastIndexOf(string, i3);
    }

    public static int G(String str, int i, char c, int i2) {
        if ((i2 & 2) != 0) {
            i = y(str);
        }
        kotlin.jvm.internal.i.f(str, "<this>");
        return str.lastIndexOf(c, i);
    }

    public static final boolean H(@NotNull CharSequence charSequence, int i, @NotNull CharSequence other, int i2, int i3, boolean z) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        kotlin.jvm.internal.i.f(other, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > other.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!b.c(charSequence.charAt(i + i4), other.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static String I(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.i.f(str, "<this>");
        if (!t.t(str, str2, false)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public static String J(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.i.f(str, "<this>");
        if (!w(str, str2)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - str2.length());
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void K(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List L(int i, CharSequence charSequence, String str, boolean z) {
        K(i);
        int length = 0;
        int iZ = z(0, charSequence, str, z);
        if (iZ == -1 || i == 1) {
            return kotlin.collections.q.b(charSequence.toString());
        }
        boolean z2 = i > 0;
        int i2 = 10;
        if (z2 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        do {
            arrayList.add(charSequence.subSequence(length, iZ).toString());
            length = str.length() + iZ;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iZ = z(length, charSequence, str, z);
        } while (iZ != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List M(CharSequence charSequence, String[] strArr, int i, int i2) {
        final boolean z = (i2 & 2) == 0;
        if ((i2 & 4) != 0) {
            i = 0;
        }
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return L(i, charSequence, str, z);
            }
        }
        K(i);
        final List listA = kotlin.collections.l.a(strArr);
        e eVar = new e(charSequence, i, new kv1.p() { // from class: kotlin.text.v
            /* JADX WARN: Code duplicated, block: B:8:0x002e A[EDGE_INSN: B:56:0x002e->B:8:0x002e BREAK  A[LOOP:0: B:21:0x0061->B:33:0x0099]] */
            @Override // kv1.p
            public final Object invoke(Object obj, Object obj2) {
                Object next;
                Pair pair;
                String str2;
                boolean z2;
                Object next2;
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.i.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                List list = listA;
                boolean z3 = z;
                if (z3 || list.size() != 1) {
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    IntRange intRange = new IntRange(iIntValue, DelimitedRangesSequence.length());
                    if (DelimitedRangesSequence instanceof String) {
                        int first = intRange.getFirst();
                        int last = intRange.getLast();
                        int step = intRange.getStep();
                        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                            pair = null;
                        } else {
                            int i3 = first;
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z2 = z3;
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it.next();
                                    String str3 = (String) next2;
                                    z2 = z3;
                                    if (t.n(0, i3, str3.length(), str3, (String) DelimitedRangesSequence, z2)) {
                                        break;
                                    }
                                    z3 = z2;
                                }
                                String str4 = (String) next2;
                                if (str4 == null) {
                                    if (i3 == last) {
                                        break;
                                    }
                                    i3 += step;
                                    z3 = z2;
                                } else {
                                    pair = new Pair(Integer.valueOf(i3), str4);
                                }
                            }
                            pair = null;
                        }
                    } else {
                        int first2 = intRange.getFirst();
                        int last2 = intRange.getLast();
                        int step2 = intRange.getStep();
                        if ((step2 <= 0 || first2 > last2) && (step2 >= 0 || last2 > first2)) {
                            pair = null;
                        } else {
                            int i4 = first2;
                            while (true) {
                                Iterator it2 = list.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                    str2 = (String) next;
                                } while (!w.H(str2, 0, DelimitedRangesSequence, i4, str2.length(), z3));
                                String str5 = (String) next;
                                if (str5 != null) {
                                    pair = new Pair(Integer.valueOf(i4), str5);
                                    break;
                                }
                                if (i4 != last2) {
                                    i4 += step2;
                                } else {
                                    pair = null;
                                }
                            }
                        }
                    }
                } else {
                    String str6 = (String) y.Y(list);
                    int iC = w.C(DelimitedRangesSequence, str6, iIntValue, false, 4);
                    if (iC < 0) {
                        pair = null;
                    } else {
                        pair = new Pair(Integer.valueOf(iC), str6);
                    }
                }
                if (pair != null) {
                    return new Pair(pair.getFirst(), Integer.valueOf(((String) pair.getSecond()).length()));
                }
                return null;
            }
        });
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(new kotlin.sequences.u(eVar)));
        Iterator<IntRange> it = eVar.iterator();
        while (it.hasNext()) {
            arrayList.add(O(charSequence, it.next()));
        }
        return arrayList;
    }

    public static List N(String str, final char[] cArr) {
        kotlin.jvm.internal.i.f(str, "<this>");
        if (cArr.length == 1) {
            return L(0, str, String.valueOf(cArr[0]), false);
        }
        K(0);
        e eVar = new e(str, 0, new kv1.p() { // from class: kotlin.text.u
            @Override // kv1.p
            public final Object invoke(Object obj, Object obj2) {
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.i.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                int iD = w.D(DelimitedRangesSequence, cArr, iIntValue, false);
                if (iD < 0) {
                    return null;
                }
                return new Pair(Integer.valueOf(iD), 1);
            }
        });
        ArrayList arrayList = new ArrayList(kotlin.collections.s.m(new kotlin.sequences.u(eVar)));
        Iterator<IntRange> it = eVar.iterator();
        while (it.hasNext()) {
            arrayList.add(O(str, it.next()));
        }
        return arrayList;
    }

    @NotNull
    public static final String O(@NotNull CharSequence charSequence, @NotNull IntRange range) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        kotlin.jvm.internal.i.f(range, "range");
        return charSequence.subSequence(range.getStart().intValue(), range.getEndInclusive().intValue() + 1).toString();
    }

    public static String P(String str) {
        int iB = B(str, '$', 0, 6);
        if (iB == -1) {
            return str;
        }
        String strSubstring = str.substring(iB + 1, str.length());
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String Q(String str, String delimiter) {
        kotlin.jvm.internal.i.f(delimiter, "delimiter");
        int iC = C(str, delimiter, 0, false, 6);
        if (iC == -1) {
            return str;
        }
        String strSubstring = str.substring(delimiter.length() + iC, str.length());
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String R(String missingDelimiterValue) {
        kotlin.jvm.internal.i.f(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.i.f(missingDelimiterValue, "missingDelimiterValue");
        int iF = F(missingDelimiterValue, ".", 0, 6);
        if (iF == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(1 + iF, missingDelimiterValue.length());
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String S(String missingDelimiterValue, char c) {
        kotlin.jvm.internal.i.f(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.i.f(missingDelimiterValue, "missingDelimiterValue");
        int iG = G(missingDelimiterValue, 0, c, 6);
        if (iG == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(iG + 1, missingDelimiterValue.length());
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public static String T(char c, @NotNull String str, @NotNull String missingDelimiterValue) {
        kotlin.jvm.internal.i.f(str, "<this>");
        kotlin.jvm.internal.i.f(missingDelimiterValue, "missingDelimiterValue");
        int iB = B(str, c, 0, 6);
        if (iB == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iB);
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String U(String missingDelimiterValue, String str) {
        kotlin.jvm.internal.i.f(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.i.f(missingDelimiterValue, "missingDelimiterValue");
        int iC = C(missingDelimiterValue, str, 0, false, 6);
        if (iC == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(0, iC);
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public static String V(@NotNull String str, @NotNull String str2, @NotNull String missingDelimiterValue) {
        kotlin.jvm.internal.i.f(str, "<this>");
        kotlin.jvm.internal.i.f(missingDelimiterValue, "missingDelimiterValue");
        int iF = F(str, str2, 0, 6);
        if (iF == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iF);
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    @SinceKotlin(version = "1.5")
    @Nullable
    public static Boolean W(@NotNull String str) {
        kotlin.jvm.internal.i.f(str, "<this>");
        if (str.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            return Boolean.TRUE;
        }
        if (str.equals("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    @NotNull
    public static CharSequence X(@NotNull CharSequence charSequence) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zB = c.b(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zB) {
                    break;
                }
                length--;
            } else if (zB) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    @NotNull
    public static CharSequence Y(@NotNull String str) {
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!c.b(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }

    @NotNull
    public static String Z(@NotNull String str, @NotNull char... cArr) {
        CharSequence charSequenceSubSequence;
        kotlin.jvm.internal.i.f(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            char cCharAt = str.charAt(length);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (cCharAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            if (i2 < 0) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    @NotNull
    public static CharSequence a0(@NotNull String str) {
        kotlin.jvm.internal.i.f(str, "<this>");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!c.b(str.charAt(i))) {
                return str.subSequence(i, str.length());
            }
        }
        return "";
    }

    public static boolean u(@NotNull CharSequence charSequence, @NotNull CharSequence other, boolean z) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        kotlin.jvm.internal.i.f(other, "other");
        if (other instanceof String) {
            if (C(charSequence, (String) other, 0, z, 2) >= 0) {
                return true;
            }
        } else if (A(charSequence, other, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean v(CharSequence charSequence, char c) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        return B(charSequence, c, 0, 2) >= 0;
    }

    public static boolean w(CharSequence charSequence, String str) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        return charSequence instanceof String ? t.l((String) charSequence, str, false) : H(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean x(String str, char c) {
        kotlin.jvm.internal.i.f(str, "<this>");
        return str.length() > 0 && b.c(str.charAt(y(str)), c, false);
    }

    public static int y(@NotNull CharSequence charSequence) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static int z(int i, @NotNull CharSequence charSequence, @NotNull String string, boolean z) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        kotlin.jvm.internal.i.f(string, "string");
        return (z || !(charSequence instanceof String)) ? A(charSequence, string, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(string, i);
    }
}
