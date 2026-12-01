package kotlin.text;

import com.taobao.ju.track.impl.TrackImpl;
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
    public static final int A(CharSequence charSequence, CharSequence charSequence2, int i12, int i13, boolean z12, boolean z13) {
        kotlin.ranges.c cVar;
        if (z13) {
            int iY = y(charSequence);
            if (i12 > iY) {
                i12 = iY;
            }
            if (i13 < 0) {
                i13 = 0;
            }
            kotlin.ranges.c.INSTANCE.getClass();
            cVar = new kotlin.ranges.c(i12, i13, -1);
        } else {
            if (i12 < 0) {
                i12 = 0;
            }
            int length = charSequence.length();
            if (i13 > length) {
                i13 = length;
            }
            cVar = new IntRange(i12, i13);
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int first = cVar.getFirst();
            int last = cVar.getLast();
            int step = cVar.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                int i14 = first;
                while (true) {
                    String str = (String) charSequence2;
                    boolean z14 = z12;
                    if (t.n(0, i14, str.length(), str, (String) charSequence, z14)) {
                        return i14;
                    }
                    if (i14 != last) {
                        i14 += step;
                        z12 = z14;
                    }
                }
            }
        } else {
            boolean z15 = z12;
            int first2 = cVar.getFirst();
            int last2 = cVar.getLast();
            int step2 = cVar.getStep();
            if ((step2 > 0 && first2 <= last2) || (step2 < 0 && last2 <= first2)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z16 = z15;
                    z15 = z16;
                    if (H(charSequence4, 0, charSequence3, first2, charSequence2.length(), z16)) {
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

    public static int B(CharSequence charSequence, char c12, int i12, int i13) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        return !(charSequence instanceof String) ? D(charSequence, new char[]{c12}, i12, false) : ((String) charSequence).indexOf(c12, i12);
    }

    public static /* synthetic */ int C(CharSequence charSequence, String str, int i12, boolean z12, int i13) {
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        if ((i13 & 4) != 0) {
            z12 = false;
        }
        return z(i12, charSequence, str, z12);
    }

    public static final int D(@NotNull CharSequence charSequence, @NotNull char[] cArr, int i12, boolean z12) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        if (!z12 && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i12);
        }
        if (i12 < 0) {
            i12 = 0;
        }
        int iY = y(charSequence);
        if (i12 > iY) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i12);
            for (char c12 : cArr) {
                if (b.c(c12, cCharAt, z12)) {
                    return i12;
                }
            }
            if (i12 == iY) {
                return -1;
            }
            i12++;
        }
    }

    public static boolean E(@NotNull CharSequence charSequence) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        for (int i12 = 0; i12 < charSequence.length(); i12++) {
            if (!c.b(charSequence.charAt(i12))) {
                return false;
            }
        }
        return true;
    }

    public static int F(CharSequence charSequence, String string, int i12, int i13) {
        if ((i13 & 2) != 0) {
            i12 = y(charSequence);
        }
        int i14 = i12;
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        kotlin.jvm.internal.i.f(string, "string");
        return !(charSequence instanceof String) ? A(charSequence, string, i14, 0, false, true) : ((String) charSequence).lastIndexOf(string, i14);
    }

    public static int G(String str, int i12, char c12, int i13) {
        if ((i13 & 2) != 0) {
            i12 = y(str);
        }
        kotlin.jvm.internal.i.f(str, "<this>");
        return str.lastIndexOf(c12, i12);
    }

    public static final boolean H(@NotNull CharSequence charSequence, int i12, @NotNull CharSequence other, int i13, int i14, boolean z12) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        kotlin.jvm.internal.i.f(other, "other");
        if (i13 < 0 || i12 < 0 || i12 > charSequence.length() - i14 || i13 > other.length() - i14) {
            return false;
        }
        for (int i15 = 0; i15 < i14; i15++) {
            if (!b.c(charSequence.charAt(i12 + i15), other.charAt(i13 + i15), z12)) {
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

    public static final void K(int i12) {
        if (i12 < 0) {
            throw new IllegalArgumentException(androidx.appcompat.view.menu.c.a(i12, "Limit must be non-negative, but was ").toString());
        }
    }

    public static final List L(int i12, CharSequence charSequence, String str, boolean z12) {
        K(i12);
        int length = 0;
        int iZ = z(0, charSequence, str, z12);
        if (iZ == -1 || i12 == 1) {
            return kotlin.collections.q.b(charSequence.toString());
        }
        boolean z13 = i12 > 0;
        int i13 = 10;
        if (z13 && i12 <= 10) {
            i13 = i12;
        }
        ArrayList arrayList = new ArrayList(i13);
        do {
            arrayList.add(charSequence.subSequence(length, iZ).toString());
            length = str.length() + iZ;
            if (z13 && arrayList.size() == i12 - 1) {
                break;
            }
            iZ = z(length, charSequence, str, z12);
        } while (iZ != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List M(CharSequence charSequence, String[] strArr, int i12, int i13) {
        final boolean z12 = (i13 & 2) == 0;
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return L(i12, charSequence, str, z12);
            }
        }
        K(i12);
        final List listA = kotlin.collections.l.a(strArr);
        e eVar = new e(charSequence, i12, new kv1.p() { // from class: kotlin.text.v
            /* JADX WARN: Code duplicated, block: B:8:0x002e A[EDGE_INSN: B:56:0x002e->B:8:0x002e BREAK  A[LOOP:0: B:21:0x0061->B:33:0x0099]] */
            @Override // kv1.p
            /* JADX INFO: renamed from: invoke */
            public final Object mo0invoke(Object obj, Object obj2) {
                Object next;
                Pair pair;
                String str2;
                boolean z13;
                Object next2;
                CharSequence DelimitedRangesSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                kotlin.jvm.internal.i.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
                List list = listA;
                boolean z14 = z12;
                if (z14 || list.size() != 1) {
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
                            int i14 = first;
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z13 = z14;
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it.next();
                                    String str3 = (String) next2;
                                    z13 = z14;
                                    if (t.n(0, i14, str3.length(), str3, (String) DelimitedRangesSequence, z13)) {
                                        break;
                                    }
                                    z14 = z13;
                                }
                                String str4 = (String) next2;
                                if (str4 == null) {
                                    if (i14 == last) {
                                        break;
                                    }
                                    i14 += step;
                                    z14 = z13;
                                } else {
                                    pair = new Pair(Integer.valueOf(i14), str4);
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
                            int i15 = first2;
                            while (true) {
                                Iterator it2 = list.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                    str2 = (String) next;
                                } while (!w.H(str2, 0, DelimitedRangesSequence, i15, str2.length(), z14));
                                String str5 = (String) next;
                                if (str5 != null) {
                                    pair = new Pair(Integer.valueOf(i15), str5);
                                    break;
                                }
                                if (i15 != last2) {
                                    i15 += step2;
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
            /* JADX INFO: renamed from: invoke */
            public final Object mo0invoke(Object obj, Object obj2) {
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
        int iF = F(missingDelimiterValue, TrackImpl.PARAM_INTERNAL_SPM_SPLIT, 0, 6);
        if (iF == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(1 + iF, missingDelimiterValue.length());
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String S(String missingDelimiterValue, char c12) {
        kotlin.jvm.internal.i.f(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.i.f(missingDelimiterValue, "missingDelimiterValue");
        int iG = G(missingDelimiterValue, 0, c12, 6);
        if (iG == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(iG + 1, missingDelimiterValue.length());
        kotlin.jvm.internal.i.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public static String T(char c12, @NotNull String str, @NotNull String missingDelimiterValue) {
        kotlin.jvm.internal.i.f(str, "<this>");
        kotlin.jvm.internal.i.f(missingDelimiterValue, "missingDelimiterValue");
        int iB = B(str, c12, 0, 6);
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
        int i12 = 0;
        boolean z12 = false;
        while (i12 <= length) {
            boolean zB = c.b(charSequence.charAt(!z12 ? i12 : length));
            if (z12) {
                if (!zB) {
                    break;
                }
                length--;
            } else if (zB) {
                i12++;
            } else {
                z12 = true;
            }
        }
        return charSequence.subSequence(i12, length + 1);
    }

    @NotNull
    public static CharSequence Y(@NotNull String str) {
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i12 = length - 1;
            if (!c.b(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i12 < 0) {
                return "";
            }
            length = i12;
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
            int i12 = length - 1;
            char cCharAt = str.charAt(length);
            int length2 = cArr.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length2) {
                    i13 = -1;
                    break;
                }
                if (cCharAt == cArr[i13]) {
                    break;
                }
                i13++;
            }
            if (i13 < 0) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i12 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i12;
        }
        return charSequenceSubSequence.toString();
    }

    @NotNull
    public static CharSequence a0(@NotNull String str) {
        kotlin.jvm.internal.i.f(str, "<this>");
        int length = str.length();
        for (int i12 = 0; i12 < length; i12++) {
            if (!c.b(str.charAt(i12))) {
                return str.subSequence(i12, str.length());
            }
        }
        return "";
    }

    public static boolean u(@NotNull CharSequence charSequence, @NotNull CharSequence other, boolean z12) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        kotlin.jvm.internal.i.f(other, "other");
        if (other instanceof String) {
            if (C(charSequence, (String) other, 0, z12, 2) >= 0) {
                return true;
            }
        } else if (A(charSequence, other, 0, charSequence.length(), z12, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean v(CharSequence charSequence, char c12) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        return B(charSequence, c12, 0, 2) >= 0;
    }

    public static boolean w(CharSequence charSequence, String str) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        return charSequence instanceof String ? t.l((String) charSequence, str, false) : H(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean x(String str, char c12) {
        kotlin.jvm.internal.i.f(str, "<this>");
        return str.length() > 0 && b.c(str.charAt(y(str)), c12, false);
    }

    public static int y(@NotNull CharSequence charSequence) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static int z(int i12, @NotNull CharSequence charSequence, @NotNull String string, boolean z12) {
        kotlin.jvm.internal.i.f(charSequence, "<this>");
        kotlin.jvm.internal.i.f(string, "string");
        return (z12 || !(charSequence instanceof String)) ? A(charSequence, string, i12, charSequence.length(), z12, false) : ((String) charSequence).indexOf(string, i12);
    }
}
