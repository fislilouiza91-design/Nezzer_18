package okhttp3;

import com.taobao.metrickit.event.lifecycle.LifecycleEventSource;
import com.taobao.monitor.impl.common.ThreadSwitcher;
import com.taobao.orange.OConstant;
import com.taobao.tao.image.Logger;
import com.taobao.tao.util.OssImageUrlStrategy;
import java.io.EOFException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class t {
    public final boolean a;

    @NotNull
    public final String b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;
    public final int f;

    @NotNull
    public final ArrayList g;
    public final ArrayList h;

    @Nullable
    public final String i;
    public final String j;
    public static final b l = new b();
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', Logger.LEVEL_D, Logger.LEVEL_E, 'F'};

    public static final class a {

        @Nullable
        public String a;

        @Nullable
        public String d;

        @NotNull
        public final ArrayList f;

        @Nullable
        public ArrayList g;

        @Nullable
        public String h;

        @NotNull
        public String b = "";

        @NotNull
        public String c = "";
        public int e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add("");
        }

        @NotNull
        public final void a(@NotNull String encodedName, @Nullable String str) {
            kotlin.jvm.internal.i.f(encodedName, "encodedName");
            if (this.g == null) {
                this.g = new ArrayList();
            }
            ArrayList arrayList = this.g;
            kotlin.jvm.internal.i.c(arrayList);
            b bVar = t.l;
            arrayList.add(b.a(bVar, encodedName, 0, 0, " \"'<>#&=", 211));
            ArrayList arrayList2 = this.g;
            kotlin.jvm.internal.i.c(arrayList2);
            arrayList2.add(str != null ? b.a(bVar, str, 0, 0, " \"'<>#&=", 211) : null);
        }

        @NotNull
        public final t b() {
            ArrayList arrayList;
            String str = this.a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            b bVar = t.l;
            String strD = b.d(bVar, this.b, 0, 0, 7);
            String strD2 = b.d(bVar, this.c, 0, 0, 7);
            String str2 = this.d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iB = this.e;
            if (iB == -1) {
                String str3 = this.a;
                kotlin.jvm.internal.i.c(str3);
                bVar.getClass();
                iB = b.b(str3);
            }
            ArrayList arrayList2 = this.f;
            ArrayList arrayList3 = new ArrayList(kotlin.collections.s.m(arrayList2));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(b.d(t.l, (String) it.next(), 0, 0, 7));
            }
            ArrayList<String> arrayList4 = this.g;
            if (arrayList4 != null) {
                arrayList = new ArrayList(kotlin.collections.s.m(arrayList4));
                for (String str4 : arrayList4) {
                    arrayList.add(str4 != null ? b.d(t.l, str4, 0, 0, 3) : null);
                }
            } else {
                arrayList = null;
            }
            String str5 = this.h;
            return new t(str, strD, strD2, str2, iB, arrayList3, arrayList, str5 != null ? b.d(t.l, str5, 0, 0, 7) : null, toString());
        }

        /* JADX WARN: Code duplicated, block: B:142:0x026e  */
        /* JADX WARN: Code duplicated, block: B:146:0x027a  */
        /* JADX WARN: Code duplicated, block: B:150:0x0293  */
        /* JADX WARN: Code duplicated, block: B:152:0x029b  */
        /* JADX WARN: Code duplicated, block: B:153:0x029d  */
        /* JADX WARN: Code duplicated, block: B:174:0x02f8  */
        /* JADX WARN: Code duplicated, block: B:182:0x0324  */
        /* JADX WARN: Code duplicated, block: B:213:0x0326 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:0x0081  */
        @NotNull
        public final void c(@Nullable t tVar, @NotNull String str) {
            int i;
            char c;
            int iE;
            int i2;
            int i3;
            int i4;
            int iE2;
            char cCharAt;
            int iE3;
            boolean z;
            String strA;
            char cCharAt2;
            String input = str;
            kotlin.jvm.internal.i.f(input, "input");
            byte[] bArr = wy1.d.a;
            int iM = wy1.d.m(0, input.length(), input);
            int iN = wy1.d.n(iM, input.length(), input);
            if (iN - iM >= 2) {
                char cCharAt3 = input.charAt(iM);
                char c2 = 'a';
                if ((kotlin.jvm.internal.i.h(cCharAt3, 97) >= 0 && kotlin.jvm.internal.i.h(cCharAt3, ThreadSwitcher.WHAT_HITCH_RATE) <= 0) || (kotlin.jvm.internal.i.h(cCharAt3, 65) >= 0 && kotlin.jvm.internal.i.h(cCharAt3, 90) <= 0)) {
                    i = iM + 1;
                    while (true) {
                        if (i < iN) {
                            char cCharAt4 = input.charAt(i);
                            if ((c2 > cCharAt4 || 'z' < cCharAt4) && (('A' > cCharAt4 || 'Z' < cCharAt4) && (('0' > cCharAt4 || '9' < cCharAt4) && cCharAt4 != '+' && cCharAt4 != '-' && cCharAt4 != '.'))) {
                                if (cCharAt4 == ':') {
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                i++;
                                c2 = 'a';
                            }
                        }
                        i = -1;
                        break;
                    }
                } else {
                    i = -1;
                    break;
                }
            } else {
                i = -1;
                break;
            }
            if (i != -1) {
                if (kotlin.text.t.s(input, iM, "https:", true)) {
                    this.a = OConstant.HTTPS;
                    iM += 6;
                } else {
                    if (!kotlin.text.t.s(input, iM, "http:", true)) {
                        StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = input.substring(0, i);
                        kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb.append(strSubstring);
                        sb.append("'");
                        throw new IllegalArgumentException(sb.toString());
                    }
                    this.a = OConstant.HTTP;
                    iM += 5;
                }
            } else {
                if (tVar == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                this.a = tVar.b;
            }
            int i5 = iM;
            int i6 = 0;
            while (true) {
                c = '\\';
                if (i5 >= iN || !((cCharAt2 = input.charAt(i5)) == '\\' || cCharAt2 == '/')) {
                    break;
                }
                i6++;
                i5++;
            }
            ArrayList arrayList = this.f;
            char c3 = '?';
            char c4 = '#';
            if (i6 < 2 && tVar != null) {
                if (kotlin.jvm.internal.i.a(tVar.b, this.a)) {
                    this.b = tVar.e();
                    this.c = tVar.a();
                    this.d = tVar.e;
                    this.e = tVar.f;
                    arrayList.clear();
                    arrayList.addAll(tVar.c());
                    if (iM == iN || input.charAt(iM) == '#') {
                        String strD = tVar.d();
                        this.g = strD != null ? b.e(b.a(t.l, strD, 0, 0, " \"'<>#", 211)) : null;
                    }
                }
                iE2 = wy1.d.e(iM, iN, input, "?#");
                if (iM != iE2) {
                    cCharAt = input.charAt(iM);
                    if (cCharAt != '/' || cCharAt == '\\') {
                        arrayList.clear();
                        arrayList.add("");
                        iM++;
                    } else {
                        arrayList.set(arrayList.size() - 1, "");
                    }
                    while (iM < iE2) {
                        iE3 = wy1.d.e(iM, iE2, input, "/\\");
                        if (iE3 < iE2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        strA = b.a(t.l, input, iM, iE3, " \"<>^`{}|/\\?#", 240);
                        if (strA.equals(".") && !strA.equalsIgnoreCase("%2e")) {
                            if (!strA.equals("..") && !strA.equalsIgnoreCase("%2e.") && !strA.equalsIgnoreCase(".%2e") && !strA.equalsIgnoreCase("%2e%2e")) {
                                if (((CharSequence) ah1.c.a(1, arrayList)).length() == 0) {
                                    arrayList.set(arrayList.size() - 1, strA);
                                } else {
                                    arrayList.add(strA);
                                }
                                if (z) {
                                    arrayList.add("");
                                }
                            } else if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                                arrayList.add("");
                            } else {
                                arrayList.set(arrayList.size() - 1, "");
                            }
                        }
                        if (z) {
                            iE3++;
                        }
                        iM = iE3;
                    }
                }
                if (iE2 < iN && input.charAt(iE2) == '?') {
                    int iF = wy1.d.f(input, iE2, '#', iN);
                    this.g = b.e(b.a(t.l, input, iE2 + 1, iF, " \"'<>#", LifecycleEventSource.ON_FRAGMENT_RESUMED));
                    iE2 = iF;
                }
                if (iE2 < iN || input.charAt(iE2) != '#') {
                }
                this.h = b.a(t.l, input, iE2 + 1, iN, "", 176);
                return;
            }
            int i7 = iM + i6;
            boolean z2 = false;
            boolean z3 = false;
            while (true) {
                iE = wy1.d.e(i7, iN, input, "@/\\?#");
                byte bCharAt = iE != iN ? input.charAt(iE) : (byte) -1;
                if (bCharAt == -1 || bCharAt == c4 || bCharAt == 47 || bCharAt == c || bCharAt == c3) {
                    break;
                }
                if (bCharAt == 64) {
                    if (z2) {
                        i4 = iE;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this.c);
                        sb2.append("%40");
                        input = str;
                        sb2.append(b.a(t.l, input, i7, i4, " \"':;<=>@[]^`{}|/\\?#", 240));
                        this.c = sb2.toString();
                    } else {
                        int iF2 = wy1.d.f(input, i7, ':', iE);
                        b bVar = t.l;
                        String strA2 = b.a(bVar, input, i7, iF2, " \"':;<=>@[]^`{}|/\\?#", 240);
                        if (z3) {
                            strA2 = b.b.a(this.b, "%40", strA2, new StringBuilder());
                        }
                        this.b = strA2;
                        if (iF2 != iE) {
                            int i8 = iF2 + 1;
                            i4 = iE;
                            this.c = b.a(bVar, str, i8, i4, " \"':;<=>@[]^`{}|/\\?#", 240);
                            z2 = true;
                        } else {
                            i4 = iE;
                        }
                        input = str;
                        z3 = true;
                    }
                    i7 = i4 + 1;
                }
                c3 = '?';
                c4 = '#';
                c = '\\';
            }
            int i9 = i7;
            int i10 = i9;
            while (true) {
                if (i10 < iE) {
                    char cCharAt5 = input.charAt(i10);
                    if (cCharAt5 == ':') {
                        i2 = i10;
                        break;
                    }
                    if (cCharAt5 == '[') {
                        do {
                            i10++;
                            if (i10 >= iE) {
                                break;
                            }
                        } while (input.charAt(i10) != ']');
                    }
                    i10++;
                } else {
                    i2 = iE;
                    break;
                }
            }
            int i11 = i2 + 1;
            if (i11 < iE) {
                b bVar2 = t.l;
                this.d = wy1.a.b(b.d(bVar2, input, i9, i2, 4));
                try {
                    i3 = Integer.parseInt(b.a(bVar2, input, i11, iE, "", 248));
                    if (1 > i3 || 65535 < i3) {
                        i3 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.e = i3;
                if (i3 == -1) {
                    StringBuilder sb3 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring2 = input.substring(i11, iE);
                    kotlin.jvm.internal.i.e(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    sb3.append(strSubstring2);
                    sb3.append('\"');
                    throw new IllegalArgumentException(sb3.toString().toString());
                }
            } else {
                this.d = wy1.a.b(b.d(t.l, input, i9, i2, 4));
                String str2 = this.a;
                kotlin.jvm.internal.i.c(str2);
                this.e = b.b(str2);
            }
            if (this.d == null) {
                StringBuilder sb4 = new StringBuilder("Invalid URL host: \"");
                String strSubstring3 = input.substring(i9, i2);
                kotlin.jvm.internal.i.e(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                sb4.append(strSubstring3);
                sb4.append('\"');
                throw new IllegalArgumentException(sb4.toString().toString());
            }
            iM = iE;
            iE2 = wy1.d.e(iM, iN, input, "?#");
            if (iM != iE2) {
                cCharAt = input.charAt(iM);
                if (cCharAt != '/') {
                    arrayList.clear();
                    arrayList.add("");
                    iM++;
                } else {
                    arrayList.clear();
                    arrayList.add("");
                    iM++;
                }
                while (iM < iE2) {
                    iE3 = wy1.d.e(iM, iE2, input, "/\\");
                    if (iE3 < iE2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    strA = b.a(t.l, input, iM, iE3, " \"<>^`{}|/\\?#", 240);
                    if (strA.equals(".")) {
                    }
                    if (z) {
                        iE3++;
                    }
                    iM = iE3;
                }
            }
            if (iE2 < iN) {
                int iF3 = wy1.d.f(input, iE2, '#', iN);
                this.g = b.e(b.a(t.l, input, iE2 + 1, iF3, " \"'<>#", LifecycleEventSource.ON_FRAGMENT_RESUMED));
                iE2 = iF3;
            }
            if (iE2 < iN) {
            }
        }

        /* JADX WARN: Code duplicated, block: B:32:0x008c  */
        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (this.b.length() > 0 || this.c.length() > 0) {
                sb.append(this.b);
                if (this.c.length() > 0) {
                    sb.append(':');
                    sb.append(this.c);
                }
                sb.append(OssImageUrlStrategy.FIRST_LEVEL_CONCAT);
            }
            String str2 = this.d;
            if (str2 != null) {
                if (kotlin.text.w.v(str2, ':')) {
                    sb.append('[');
                    sb.append(this.d);
                    sb.append(']');
                } else {
                    sb.append(this.d);
                }
            }
            int iB = this.e;
            if (iB != -1 || this.a != null) {
                if (iB == -1) {
                    b bVar = t.l;
                    String str3 = this.a;
                    kotlin.jvm.internal.i.c(str3);
                    bVar.getClass();
                    iB = b.b(str3);
                }
                String str4 = this.a;
                if (str4 != null) {
                    t.l.getClass();
                    if (iB != b.b(str4)) {
                        sb.append(':');
                        sb.append(iB);
                    }
                } else {
                    sb.append(':');
                    sb.append(iB);
                }
            }
            b bVar2 = t.l;
            ArrayList toPathString = this.f;
            bVar2.getClass();
            kotlin.jvm.internal.i.f(toPathString, "$this$toPathString");
            int size = toPathString.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append((String) toPathString.get(i));
            }
            if (this.g != null) {
                sb.append('?');
                b bVar3 = t.l;
                ArrayList arrayList = this.g;
                kotlin.jvm.internal.i.c(arrayList);
                bVar3.getClass();
                b.f(arrayList, sb);
            }
            if (this.h != null) {
                sb.append('#');
                sb.append(this.h);
            }
            String string = sb.toString();
            kotlin.jvm.internal.i.e(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }
    }

    public static final class b {
        public static String a(b bVar, String canonicalize, int i, int i2, String str, int i3) throws EOFException {
            int i4 = (i3 & 1) != 0 ? 0 : i;
            int length = (i3 & 2) != 0 ? canonicalize.length() : i2;
            boolean z = (i3 & 8) == 0;
            boolean z2 = (i3 & 16) == 0;
            boolean z3 = (i3 & 32) == 0;
            boolean z4 = (i3 & 64) == 0;
            bVar.getClass();
            kotlin.jvm.internal.i.f(canonicalize, "$this$canonicalize");
            int iCharCount = i4;
            while (iCharCount < length) {
                int iCodePointAt = canonicalize.codePointAt(iCharCount);
                int i5 = 32;
                int i6 = 128;
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || kotlin.text.w.v(str, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z || (z2 && !c(iCharCount, length, canonicalize)))) || (iCodePointAt == 43 && z3)))) {
                    gz1.g gVar = new gz1.g();
                    gVar.v0(i4, iCharCount, canonicalize);
                    gz1.g gVar2 = null;
                    while (iCharCount < length) {
                        int iCodePointAt2 = canonicalize.codePointAt(iCharCount);
                        if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                            if (iCodePointAt2 == 43 && z3) {
                                gVar.w0(z ? "+" : "%2B");
                            } else if (iCodePointAt2 < i5 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i6 && !z4) || kotlin.text.w.v(str, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z || (z2 && !c(iCharCount, length, canonicalize)))))) {
                                if (gVar2 == null) {
                                    gVar2 = new gz1.g();
                                }
                                gVar2.x0(iCodePointAt2);
                                while (!gVar2.z()) {
                                    byte B = gVar2.B();
                                    gVar.q0(37);
                                    char[] cArr = t.k;
                                    gVar.q0(cArr[((B & 255) >> 4) & 15]);
                                    gVar.q0(cArr[B & 15]);
                                }
                            } else {
                                gVar.x0(iCodePointAt2);
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt2);
                        i5 = 32;
                        i6 = 128;
                    }
                    return gVar.j0();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = canonicalize.substring(i4, length);
            kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        @JvmStatic
        public static int b(@NotNull String scheme) {
            kotlin.jvm.internal.i.f(scheme, "scheme");
            int iHashCode = scheme.hashCode();
            if (iHashCode != 3213448) {
                return (iHashCode == 99617003 && scheme.equals(OConstant.HTTPS)) ? 443 : -1;
            }
            return scheme.equals(OConstant.HTTP) ? 80 : -1;
        }

        public static boolean c(int i, int i2, String str) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && wy1.d.p(str.charAt(i + 1)) != -1 && wy1.d.p(str.charAt(i3)) != -1;
        }

        public static String d(b bVar, String percentDecode, int i, int i2, int i3) {
            int i4;
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = percentDecode.length();
            }
            boolean z = (i3 & 4) == 0;
            bVar.getClass();
            kotlin.jvm.internal.i.f(percentDecode, "$this$percentDecode");
            int iCharCount = i;
            while (iCharCount < i2) {
                char cCharAt = percentDecode.charAt(iCharCount);
                if (cCharAt == '%' || (cCharAt == '+' && z)) {
                    gz1.g gVar = new gz1.g();
                    gVar.v0(i, iCharCount, percentDecode);
                    while (iCharCount < i2) {
                        int iCodePointAt = percentDecode.codePointAt(iCharCount);
                        if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                            int iP = wy1.d.p(percentDecode.charAt(iCharCount + 1));
                            int iP2 = wy1.d.p(percentDecode.charAt(i4));
                            if (iP == -1 || iP2 == -1) {
                                gVar.x0(iCodePointAt);
                                iCharCount += Character.charCount(iCodePointAt);
                            } else {
                                gVar.q0((iP << 4) + iP2);
                                iCharCount = Character.charCount(iCodePointAt) + i4;
                            }
                        } else if (iCodePointAt == 43 && z) {
                            gVar.q0(32);
                            iCharCount++;
                        } else {
                            gVar.x0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        }
                    }
                    return gVar.j0();
                }
                iCharCount++;
            }
            String strSubstring = percentDecode.substring(i, i2);
            kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        @NotNull
        public static ArrayList e(@NotNull String str) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                int iB = kotlin.text.w.B(str, '&', i, 4);
                if (iB == -1) {
                    iB = str.length();
                }
                int iB2 = kotlin.text.w.B(str, '=', i, 4);
                if (iB2 == -1 || iB2 > iB) {
                    String strSubstring = str.substring(i, iB);
                    kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i, iB2);
                    kotlin.jvm.internal.i.e(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iB2 + 1, iB);
                    kotlin.jvm.internal.i.e(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i = iB + 1;
            }
            return arrayList;
        }

        public static void f(@NotNull ArrayList toQueryString, @NotNull StringBuilder sb) {
            kotlin.jvm.internal.i.f(toQueryString, "$this$toQueryString");
            kotlin.ranges.c cVarD = kotlin.ranges.h.d(kotlin.ranges.h.e(0, toQueryString.size()), 2);
            int first = cVarD.getFirst();
            int last = cVarD.getLast();
            int step = cVarD.getStep();
            if (step >= 0) {
                if (first > last) {
                    return;
                }
            } else if (first < last) {
                return;
            }
            while (true) {
                String str = (String) toQueryString.get(first);
                String str2 = (String) toQueryString.get(first + 1);
                if (first > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (first == last) {
                    return;
                } else {
                    first += step;
                }
            }
        }
    }

    public t(@NotNull String scheme, @NotNull String str, @NotNull String str2, @NotNull String host, int i, @NotNull ArrayList arrayList, @Nullable ArrayList arrayList2, @Nullable String str3, @NotNull String str4) {
        kotlin.jvm.internal.i.f(scheme, "scheme");
        kotlin.jvm.internal.i.f(host, "host");
        this.b = scheme;
        this.c = str;
        this.d = str2;
        this.e = host;
        this.f = i;
        this.g = arrayList;
        this.h = arrayList2;
        this.i = str3;
        this.j = str4;
        this.a = scheme.equals(OConstant.HTTPS);
    }

    @JvmName(name = "encodedPassword")
    @NotNull
    public final String a() {
        if (this.d.length() == 0) {
            return "";
        }
        int length = this.b.length() + 3;
        String str = this.j;
        String strSubstring = str.substring(kotlin.text.w.B(str, ':', length, 4) + 1, kotlin.text.w.B(str, OssImageUrlStrategy.FIRST_LEVEL_CONCAT, 0, 6));
        kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @JvmName(name = "encodedPath")
    @NotNull
    public final String b() {
        int length = this.b.length() + 3;
        String str = this.j;
        int iB = kotlin.text.w.B(str, '/', length, 4);
        String strSubstring = str.substring(iB, wy1.d.e(iB, str.length(), str, "?#"));
        kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @JvmName(name = "encodedPathSegments")
    @NotNull
    public final ArrayList c() {
        int length = this.b.length() + 3;
        String str = this.j;
        int iB = kotlin.text.w.B(str, '/', length, 4);
        int iE = wy1.d.e(iB, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iB < iE) {
            int i = iB + 1;
            int iF = wy1.d.f(str, i, '/', iE);
            String strSubstring = str.substring(i, iF);
            kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iB = iF;
        }
        return arrayList;
    }

    @JvmName(name = "encodedQuery")
    @Nullable
    public final String d() {
        if (this.h == null) {
            return null;
        }
        String str = this.j;
        int iB = kotlin.text.w.B(str, '?', 0, 6) + 1;
        String strSubstring = str.substring(iB, wy1.d.f(str, iB, '#', str.length()));
        kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @JvmName(name = "encodedUsername")
    @NotNull
    public final String e() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.b.length() + 3;
        String str = this.j;
        int iE = wy1.d.e(length, str.length(), str, ":@");
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(length, iE);
        kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof t) && kotlin.jvm.internal.i.a(((t) obj).j, this.j);
    }

    @NotNull
    public final a f() {
        a aVar = new a();
        String str = this.b;
        aVar.a = str;
        aVar.b = e();
        aVar.c = a();
        aVar.d = this.e;
        b bVar = l;
        bVar.getClass();
        int iB = b.b(str);
        int i = this.f;
        if (i == iB) {
            i = -1;
        }
        aVar.e = i;
        ArrayList arrayList = aVar.f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        String strSubstring = null;
        aVar.g = strD != null ? b.e(b.a(bVar, strD, 0, 0, " \"'<>#", 211)) : null;
        if (this.i != null) {
            String str2 = this.j;
            strSubstring = str2.substring(kotlin.text.w.B(str2, '#', 0, 6) + 1);
            kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
        }
        aVar.h = strSubstring;
        return aVar;
    }

    @Nullable
    public final a g(@NotNull String link) {
        kotlin.jvm.internal.i.f(link, "link");
        try {
            a aVar = new a();
            aVar.c(this, link);
            return aVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @NotNull
    public final String h() {
        a aVarG = g("/...");
        kotlin.jvm.internal.i.c(aVarG);
        b bVar = l;
        aVarG.b = b.a(bVar, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        aVarG.c = b.a(bVar, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        return aVarG.b().j;
    }

    public final int hashCode() {
        return this.j.hashCode();
    }

    @JvmName(name = "uri")
    @NotNull
    public final URI i() {
        a aVarF = f();
        String str = aVarF.d;
        aVarF.d = str != null ? new Regex("[\"<>^`{|}]").replace(str, "") : null;
        ArrayList arrayList = aVarF.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, b.a(l, (String) arrayList.get(i), 0, 0, "[]", 227));
        }
        ArrayList arrayList2 = aVarF.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str2 != null ? b.a(l, str2, 0, 0, "\\^`{|}", 195) : null);
            }
        }
        String str3 = aVarF.h;
        aVarF.h = str3 != null ? b.a(l, str3, 0, 0, " \"#<>\\^`{|}", 163) : null;
        String string = aVarF.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(string, ""));
                kotlin.jvm.internal.i.e(uriCreate, "try {\n        val stripp…e) // Unexpected!\n      }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    @NotNull
    public final String toString() {
        return this.j;
    }
}
