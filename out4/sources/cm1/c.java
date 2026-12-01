package cm1;

import android.taobao.windvane.extra.uc.i;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    public static final Pattern a = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
    public static final String[] b;

    static {
        String[] strArr = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        b = strArr;
        Arrays.sort(strArr);
    }

    /* JADX WARN: Code duplicated, block: B:173:0x030c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0319  */
    /* JADX WARN: Code duplicated, block: B:178:0x0324  */
    /* JADX WARN: Code duplicated, block: B:181:0x032c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0332  */
    /* JADX WARN: Code duplicated, block: B:188:0x033f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0345  */
    /* JADX WARN: Code duplicated, block: B:193:0x034c  */
    /* JADX WARN: Code duplicated, block: B:194:0x034e  */
    /* JADX WARN: Code duplicated, block: B:212:0x0359 A[EDGE_INSN: B:212:0x0359->B:198:0x0359 BREAK  A[LOOP:2: B:154:0x02ad->B:218:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0357 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:? A[LOOP:2: B:154:0x02ad->B:218:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0334 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x0347 A[SYNTHETIC] */
    public static final void a(X509Certificate x509Certificate, String str) throws SSLException {
        String str2;
        char[] cArr;
        char c;
        int i;
        char c2;
        String[] strArr;
        Collection<List<?>> subjectAlternativeNames;
        int i2;
        int i3;
        int i4;
        int i5;
        b bVar = new b(x509Certificate.getSubjectX500Principal());
        bVar.c = 0;
        bVar.d = 0;
        bVar.e = 0;
        bVar.f = 0;
        String str3 = bVar.a;
        bVar.g = str3.toCharArray();
        List arrayList = Collections.EMPTY_LIST;
        String strC = bVar.c();
        if (strC == null) {
            break;
        }
        while (true) {
            int i6 = bVar.c;
            int i7 = bVar.b;
            if (i6 >= i7) {
                break;
                break;
            }
            char c3 = bVar.g[i6];
            if (c3 == '\"') {
                int i8 = i6 + 1;
                bVar.c = i8;
                bVar.d = i8;
                bVar.e = i8;
                while (true) {
                    int i9 = bVar.c;
                    if (i9 == i7) {
                        throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                    }
                    char[] cArr2 = bVar.g;
                    char c4 = cArr2[i9];
                    if (c4 == '\"') {
                        bVar.c = i9 + 1;
                        while (true) {
                            int i10 = bVar.c;
                            if (i10 >= i7 || bVar.g[i10] != ' ') {
                                break;
                            } else {
                                bVar.c = i10 + 1;
                            }
                        }
                        char[] cArr3 = bVar.g;
                        int i11 = bVar.d;
                        str2 = new String(cArr3, i11, bVar.e - i11);
                        break;
                    }
                    if (c4 == '\\') {
                        cArr2[bVar.e] = bVar.b();
                    } else {
                        cArr2[bVar.e] = c4;
                    }
                    bVar.c++;
                    bVar.e++;
                }
            } else if (c3 == '#') {
                if (i6 + 4 >= i7) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                }
                bVar.d = i6;
                bVar.c = i6 + 1;
                while (true) {
                    int i12 = bVar.c;
                    if (i12 == i7 || (c = (cArr = bVar.g)[i12]) == '+' || c == ',' || c == ';') {
                        bVar.e = i12;
                        break;
                    }
                    if (c == ' ') {
                        bVar.e = i12;
                        bVar.c = i12 + 1;
                        while (true) {
                            int i13 = bVar.c;
                            if (i13 >= i7 || bVar.g[i13] != ' ') {
                                break;
                            } else {
                                bVar.c = i13 + 1;
                            }
                        }
                    } else {
                        if (c >= 'A' && c <= 'F') {
                            cArr[i12] = (char) (c + ' ');
                        }
                        bVar.c = i12 + 1;
                    }
                }
                int i14 = bVar.e;
                int i15 = bVar.d;
                int i16 = i14 - i15;
                if (i16 < 5 || (i16 & 1) == 0) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                }
                int i17 = i16 / 2;
                byte[] bArr = new byte[i17];
                int i18 = i15 + 1;
                for (int i19 = 0; i19 < i17; i19++) {
                    bArr[i19] = (byte) bVar.a(i18);
                    i18 += 2;
                }
                str2 = new String(bVar.g, bVar.d, i16);
            } else if (c3 != '+' && c3 != ',' && c3 != ';') {
                bVar.d = i6;
                bVar.e = i6;
                while (true) {
                    int i20 = bVar.c;
                    if (i20 >= i7) {
                        char[] cArr4 = bVar.g;
                        int i21 = bVar.d;
                        str2 = new String(cArr4, i21, bVar.e - i21);
                        break;
                    }
                    char[] cArr5 = bVar.g;
                    char c5 = cArr5[i20];
                    if (c5 != ' ') {
                        if (c5 != ';') {
                            if (c5 == '\\') {
                                int i22 = bVar.e;
                                bVar.e = i22 + 1;
                                cArr5[i22] = bVar.b();
                                bVar.c++;
                            } else if (c5 != '+' && c5 != ',') {
                                int i23 = bVar.e;
                                bVar.e = i23 + 1;
                                cArr5[i23] = c5;
                                bVar.c = i20 + 1;
                            }
                        }
                        int i24 = bVar.d;
                        str2 = new String(cArr5, i24, bVar.e - i24);
                        break;
                    }
                    int i25 = bVar.e;
                    bVar.f = i25;
                    bVar.c = i20 + 1;
                    bVar.e = i25 + 1;
                    cArr5[i25] = ' ';
                    while (true) {
                        i = bVar.c;
                        if (i >= i7) {
                            break;
                        }
                        char[] cArr6 = bVar.g;
                        if (cArr6[i] != ' ') {
                            break;
                        }
                        int i26 = bVar.e;
                        bVar.e = i26 + 1;
                        cArr6[i26] = ' ';
                        bVar.c = i + 1;
                    }
                    if (i == i7 || (c2 = bVar.g[i]) == ',' || c2 == '+' || c2 == ';') {
                        char[] cArr7 = bVar.g;
                        int i27 = bVar.d;
                        str2 = new String(cArr7, i27, bVar.f - i27);
                        break;
                    }
                }
            } else {
                str2 = "";
            }
            if ("cn".equalsIgnoreCase(strC)) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                }
                arrayList.add(str2);
            }
            int i28 = bVar.c;
            if (i28 >= i7) {
                break;
            }
            char c6 = bVar.g[i28];
            if (c6 != ',' && c6 != ';' && c6 != '+') {
                throw new IllegalStateException("Malformed DN: ".concat(str3));
            }
            bVar.c = i28 + 1;
            strC = bVar.c();
            if (strC == null) {
                throw new IllegalStateException("Malformed DN: ".concat(str3));
            }
        }
        String[] strArr2 = null;
        if (arrayList.isEmpty()) {
            strArr = null;
        } else {
            strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
        }
        LinkedList linkedList = new LinkedList();
        try {
            subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
        } catch (CertificateParsingException unused) {
            subjectAlternativeNames = null;
        }
        if (subjectAlternativeNames != null) {
            for (List<?> list : subjectAlternativeNames) {
                if (((Integer) list.get(0)).intValue() == 2) {
                    linkedList.add((String) list.get(1));
                }
            }
        }
        if (!linkedList.isEmpty()) {
            strArr2 = new String[linkedList.size()];
            linkedList.toArray(strArr2);
        }
        Arrays.toString(strArr);
        Arrays.toString(strArr2);
        LinkedList linkedList2 = new LinkedList();
        if (strArr != null && strArr.length > 0) {
            String str4 = strArr[0];
            if (str4 != null) {
                linkedList2.add(str4);
            }
        }
        if (strArr2 != null) {
            for (String str5 : strArr2) {
                if (str5 != null) {
                    linkedList2.add(str5);
                }
            }
        }
        if (linkedList2.isEmpty()) {
            throw new SSLException(i.b("Certificate for <", str, "> doesn't contain CN or DNS subjectAlt"));
        }
        StringBuffer stringBuffer = new StringBuffer();
        String lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
        Iterator it = linkedList2.iterator();
        boolean zEquals = false;
        while (it.hasNext()) {
            String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ENGLISH);
            stringBuffer.append(" <");
            stringBuffer.append(lowerCase2);
            stringBuffer.append('>');
            if (it.hasNext()) {
                stringBuffer.append(" OR");
            }
            if (lowerCase2.startsWith("*.") && lowerCase2.indexOf(46, 2) != -1) {
                int length = lowerCase2.length();
                if (length >= 7 && length <= 9) {
                    int i29 = length - 3;
                    if (lowerCase2.charAt(i29) == '.') {
                        if (Arrays.binarySearch(b, lowerCase2.substring(2, i29)) < 0) {
                        }
                        if (zEquals) {
                            break;
                            break;
                        }
                    }
                    if (!a.matcher(str).matches()) {
                        zEquals = lowerCase.endsWith(lowerCase2.substring(1));
                        if (zEquals) {
                            i3 = 0;
                            while (i2 < lowerCase.length()) {
                                if (lowerCase.charAt(i2) == '.') {
                                    i3++;
                                }
                            }
                            i5 = 0;
                            while (i4 < lowerCase2.length()) {
                                if (lowerCase2.charAt(i4) == '.') {
                                    i5++;
                                }
                            }
                            if (i3 == i5) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        }
                    }
                    if (zEquals) {
                        break;
                        break;
                    }
                } else {
                    if (!a.matcher(str).matches()) {
                        zEquals = lowerCase.endsWith(lowerCase2.substring(1));
                        if (zEquals) {
                            i3 = 0;
                            for (i2 = 0; i2 < lowerCase.length(); i2++) {
                                if (lowerCase.charAt(i2) == '.') {
                                    i3++;
                                }
                            }
                            i5 = 0;
                            for (i4 = 0; i4 < lowerCase2.length(); i4++) {
                                if (lowerCase2.charAt(i4) == '.') {
                                    i5++;
                                }
                            }
                            if (i3 == i5) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        }
                    }
                    if (zEquals) {
                        break;
                    }
                }
            }
            zEquals = lowerCase.equals(lowerCase2);
            if (zEquals) {
                break;
                break;
            }
        }
        if (zEquals) {
            return;
        }
        throw new SSLException("hostname in certificate didn't match: <" + str + "> !=" + ((Object) stringBuffer));
    }
}
