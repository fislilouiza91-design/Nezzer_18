package cm1;

import android.taobao.windvane.extra.uc.i;
import com.taobao.tao.messagekit.core.Contants.Constant;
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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f6820a = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f6821b;

    static {
        String[] strArr = {Constant.Monitor.C_ACCS_CNT, Constant.Monitor.C_CONSUME_OTHERS, "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        f6821b = strArr;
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
        char c12;
        int i12;
        char c13;
        String[] strArr;
        Collection<List<?>> subjectAlternativeNames;
        int i13;
        int i14;
        int i15;
        int i16;
        b bVar = new b(x509Certificate.getSubjectX500Principal());
        bVar.f6815c = 0;
        bVar.f6816d = 0;
        bVar.f6817e = 0;
        bVar.f6818f = 0;
        String str3 = bVar.f6813a;
        bVar.f6819g = str3.toCharArray();
        List arrayList = Collections.EMPTY_LIST;
        String strC = bVar.c();
        if (strC == null) {
            break;
        }
        while (true) {
            int i17 = bVar.f6815c;
            int i18 = bVar.f6814b;
            if (i17 >= i18) {
                break;
                break;
            }
            char c14 = bVar.f6819g[i17];
            if (c14 == '\"') {
                int i19 = i17 + 1;
                bVar.f6815c = i19;
                bVar.f6816d = i19;
                bVar.f6817e = i19;
                while (true) {
                    int i22 = bVar.f6815c;
                    if (i22 == i18) {
                        throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                    }
                    char[] cArr2 = bVar.f6819g;
                    char c15 = cArr2[i22];
                    if (c15 == '\"') {
                        bVar.f6815c = i22 + 1;
                        while (true) {
                            int i23 = bVar.f6815c;
                            if (i23 >= i18 || bVar.f6819g[i23] != ' ') {
                                break;
                            } else {
                                bVar.f6815c = i23 + 1;
                            }
                        }
                        char[] cArr3 = bVar.f6819g;
                        int i24 = bVar.f6816d;
                        str2 = new String(cArr3, i24, bVar.f6817e - i24);
                        break;
                    }
                    if (c15 == '\\') {
                        cArr2[bVar.f6817e] = bVar.b();
                    } else {
                        cArr2[bVar.f6817e] = c15;
                    }
                    bVar.f6815c++;
                    bVar.f6817e++;
                }
            } else if (c14 == '#') {
                if (i17 + 4 >= i18) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                }
                bVar.f6816d = i17;
                bVar.f6815c = i17 + 1;
                while (true) {
                    int i25 = bVar.f6815c;
                    if (i25 == i18 || (c12 = (cArr = bVar.f6819g)[i25]) == '+' || c12 == ',' || c12 == ';') {
                        bVar.f6817e = i25;
                        break;
                    }
                    if (c12 == ' ') {
                        bVar.f6817e = i25;
                        bVar.f6815c = i25 + 1;
                        while (true) {
                            int i26 = bVar.f6815c;
                            if (i26 >= i18 || bVar.f6819g[i26] != ' ') {
                                break;
                            } else {
                                bVar.f6815c = i26 + 1;
                            }
                        }
                    } else {
                        if (c12 >= 'A' && c12 <= 'F') {
                            cArr[i25] = (char) (c12 + ' ');
                        }
                        bVar.f6815c = i25 + 1;
                    }
                }
                int i27 = bVar.f6817e;
                int i28 = bVar.f6816d;
                int i29 = i27 - i28;
                if (i29 < 5 || (i29 & 1) == 0) {
                    throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                }
                int i32 = i29 / 2;
                byte[] bArr = new byte[i32];
                int i33 = i28 + 1;
                for (int i34 = 0; i34 < i32; i34++) {
                    bArr[i34] = (byte) bVar.a(i33);
                    i33 += 2;
                }
                str2 = new String(bVar.f6819g, bVar.f6816d, i29);
            } else if (c14 != '+' && c14 != ',' && c14 != ';') {
                bVar.f6816d = i17;
                bVar.f6817e = i17;
                while (true) {
                    int i35 = bVar.f6815c;
                    if (i35 >= i18) {
                        char[] cArr4 = bVar.f6819g;
                        int i36 = bVar.f6816d;
                        str2 = new String(cArr4, i36, bVar.f6817e - i36);
                        break;
                    }
                    char[] cArr5 = bVar.f6819g;
                    char c16 = cArr5[i35];
                    if (c16 != ' ') {
                        if (c16 != ';') {
                            if (c16 == '\\') {
                                int i37 = bVar.f6817e;
                                bVar.f6817e = i37 + 1;
                                cArr5[i37] = bVar.b();
                                bVar.f6815c++;
                            } else if (c16 != '+' && c16 != ',') {
                                int i38 = bVar.f6817e;
                                bVar.f6817e = i38 + 1;
                                cArr5[i38] = c16;
                                bVar.f6815c = i35 + 1;
                            }
                        }
                        int i39 = bVar.f6816d;
                        str2 = new String(cArr5, i39, bVar.f6817e - i39);
                        break;
                    }
                    int i42 = bVar.f6817e;
                    bVar.f6818f = i42;
                    bVar.f6815c = i35 + 1;
                    bVar.f6817e = i42 + 1;
                    cArr5[i42] = ' ';
                    while (true) {
                        i12 = bVar.f6815c;
                        if (i12 >= i18) {
                            break;
                        }
                        char[] cArr6 = bVar.f6819g;
                        if (cArr6[i12] != ' ') {
                            break;
                        }
                        int i43 = bVar.f6817e;
                        bVar.f6817e = i43 + 1;
                        cArr6[i43] = ' ';
                        bVar.f6815c = i12 + 1;
                    }
                    if (i12 == i18 || (c13 = bVar.f6819g[i12]) == ',' || c13 == '+' || c13 == ';') {
                        char[] cArr7 = bVar.f6819g;
                        int i44 = bVar.f6816d;
                        str2 = new String(cArr7, i44, bVar.f6818f - i44);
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
            int i45 = bVar.f6815c;
            if (i45 >= i18) {
                break;
            }
            char c17 = bVar.f6819g[i45];
            if (c17 != ',' && c17 != ';' && c17 != '+') {
                throw new IllegalStateException("Malformed DN: ".concat(str3));
            }
            bVar.f6815c = i45 + 1;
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
                    int i46 = length - 3;
                    if (lowerCase2.charAt(i46) == '.') {
                        if (Arrays.binarySearch(f6821b, lowerCase2.substring(2, i46)) < 0) {
                        }
                        if (zEquals) {
                            break;
                            break;
                        }
                    }
                    if (!f6820a.matcher(str).matches()) {
                        zEquals = lowerCase.endsWith(lowerCase2.substring(1));
                        if (zEquals) {
                            i14 = 0;
                            while (i13 < lowerCase.length()) {
                                if (lowerCase.charAt(i13) == '.') {
                                    i14++;
                                }
                            }
                            i16 = 0;
                            while (i15 < lowerCase2.length()) {
                                if (lowerCase2.charAt(i15) == '.') {
                                    i16++;
                                }
                            }
                            if (i14 == i16) {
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
                    if (!f6820a.matcher(str).matches()) {
                        zEquals = lowerCase.endsWith(lowerCase2.substring(1));
                        if (zEquals) {
                            i14 = 0;
                            for (i13 = 0; i13 < lowerCase.length(); i13++) {
                                if (lowerCase.charAt(i13) == '.') {
                                    i14++;
                                }
                            }
                            i16 = 0;
                            for (i15 = 0; i15 < lowerCase2.length(); i15++) {
                                if (lowerCase2.charAt(i15) == '.') {
                                    i16++;
                                }
                            }
                            if (i14 == i16) {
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
