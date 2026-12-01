package yy1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmName;
import kotlin.text.Regex;
import kotlin.text.w;
import okhttp3.d0;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okhttp3.l;
import okhttp3.m;
import okhttp3.s;
import okhttp3.t;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@JvmName(name = "HttpHeaders")
public final class e {
    static {
        ByteString.INSTANCE.getClass();
        ByteString.Companion.c("\"\\");
        ByteString.Companion.c("\t ,=");
    }

    public static final boolean a(@NotNull d0 d0Var) {
        if (kotlin.jvm.internal.i.a(d0Var.b.c, "HEAD")) {
            return false;
        }
        int i = d0Var.e;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || wy1.d.j(d0Var) != -1) {
            return true;
        }
        String strA = d0Var.g.a("Transfer-Encoding");
        if (strA == null) {
            strA = null;
        }
        return "chunked".equalsIgnoreCase(strA);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0053  */
    public static final void b(@NotNull m receiveHeaders, @NotNull t url, @NotNull s headers) {
        List listUnmodifiableList;
        l lVar;
        kotlin.jvm.internal.i.f(receiveHeaders, "$this$receiveHeaders");
        kotlin.jvm.internal.i.f(url, "url");
        kotlin.jvm.internal.i.f(headers, "headers");
        if (receiveHeaders == m.a) {
            return;
        }
        l.n.getClass();
        List<String> listL = headers.l("Set-Cookie");
        int size = listL.size();
        int i = 0;
        int i2 = 0;
        ArrayList arrayList = null;
        while (i2 < size) {
            String setCookie = listL.get(i2);
            kotlin.jvm.internal.i.f(setCookie, "setCookie");
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArr = wy1.d.a;
            char c = ';';
            int iF = wy1.d.f(setCookie, i, ';', setCookie.length());
            char c2 = '=';
            int iF2 = wy1.d.f(setCookie, i, '=', iF);
            if (iF2 != iF) {
                String strY = wy1.d.y(i, iF2, setCookie);
                if (strY.length() != 0) {
                    if (wy1.d.l(strY) == -1) {
                        String strY2 = wy1.d.y(iF2 + 1, iF, setCookie);
                        if (wy1.d.l(strY2) == -1) {
                            int i3 = iF + 1;
                            int length = setCookie.length();
                            long j = 253402300799999L;
                            long jB = 253402300799999L;
                            String str = null;
                            String str2 = null;
                            boolean z = false;
                            long j2 = -1;
                            boolean z2 = false;
                            boolean z3 = true;
                            boolean z4 = false;
                            while (true) {
                                if (i3 >= length) {
                                    if (j2 == Long.MIN_VALUE) {
                                        j = Long.MIN_VALUE;
                                    } else if (j2 != -1) {
                                        long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * ((long) 1000) : Long.MAX_VALUE);
                                        if (j3 >= jCurrentTimeMillis && j3 <= 253402300799999L) {
                                            j = j3;
                                        }
                                    } else {
                                        j = jB;
                                    }
                                    String str3 = url.e;
                                    if (str != null) {
                                        if (!kotlin.jvm.internal.i.a(str3, str) && (!kotlin.text.t.l(str3, str, false) || str3.charAt((str3.length() - str.length()) - 1) != '.' || wy1.d.f.matches(str3))) {
                                            break;
                                        }
                                    } else {
                                        str = str3;
                                    }
                                    if (str3.length() == str.length() || PublicSuffixDatabase.g.a(str) != null) {
                                        String strSubstring = "/";
                                        if (str2 == null || !kotlin.text.t.t(str2, "/", false)) {
                                            String strB = url.b();
                                            int iG = w.G(strB, 0, '/', 6);
                                            if (iG != 0) {
                                                strSubstring = strB.substring(0, iG);
                                                kotlin.jvm.internal.i.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                            }
                                            str2 = strSubstring;
                                        }
                                        lVar = new l(strY, strY2, j, str, str2, z4, z, z2, z3);
                                        break;
                                    }
                                } else {
                                    int iF3 = wy1.d.f(setCookie, i3, c, length);
                                    int iF4 = wy1.d.f(setCookie, i3, c2, iF3);
                                    String strY3 = wy1.d.y(i3, iF4, setCookie);
                                    String strY4 = iF4 < iF3 ? wy1.d.y(iF4 + 1, iF3, setCookie) : "";
                                    if (strY3.equalsIgnoreCase("expires")) {
                                        try {
                                            jB = l.a.b(strY4.length(), strY4);
                                            z2 = true;
                                        } catch (NumberFormatException | IllegalArgumentException unused) {
                                        }
                                    } else if (strY3.equalsIgnoreCase("max-age")) {
                                        try {
                                            long j4 = Long.parseLong(strY4);
                                            j2 = j4 <= 0 ? Long.MIN_VALUE : j4;
                                        } catch (NumberFormatException e) {
                                            if (!new Regex("-?\\d+").matches(strY4)) {
                                                throw e;
                                            }
                                            j2 = kotlin.text.t.t(strY4, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                        }
                                        z2 = true;
                                    } else if (strY3.equalsIgnoreCase("domain")) {
                                        if (kotlin.text.t.l(strY4, ".", false)) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        String strB2 = wy1.a.b(w.I(strY4, "."));
                                        if (strB2 == null) {
                                            throw new IllegalArgumentException();
                                        }
                                        str = strB2;
                                        z3 = false;
                                    } else if (strY3.equalsIgnoreCase("path")) {
                                        str2 = strY4;
                                    } else if (strY3.equalsIgnoreCase("secure")) {
                                        z4 = true;
                                    } else if (strY3.equalsIgnoreCase("httponly")) {
                                        z = true;
                                    }
                                    i3 = iF3 + 1;
                                    c = ';';
                                    c2 = '=';
                                }
                            }
                        }
                    }
                }
                lVar = null;
                break;
            } else {
                lVar = null;
                break;
            }
            if (lVar != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(lVar);
            }
            i2++;
            i = 0;
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.i.e(listUnmodifiableList, "Collections.unmodifiableList(cookies)");
        } else {
            listUnmodifiableList = EmptyList.INSTANCE;
        }
        listUnmodifiableList.isEmpty();
    }
}
