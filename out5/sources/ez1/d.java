package ez1;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d implements HostnameVerifier {
    public static final d a = new d();

    public static List a(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return EmptyList.INSTANCE;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && i.a(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return EmptyList.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00fa  */
    public static boolean b(@NotNull X509Certificate x509Certificate, @NotNull String host) {
        boolean zA;
        int length;
        i.f(host, "host");
        byte[] bArr = wy1.d.a;
        if (wy1.d.f.matches(host)) {
            String strB = wy1.a.b(host);
            List listA = a(x509Certificate, 7);
            if (!(listA instanceof Collection) || !listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    if (i.a(strB, wy1.a.b((String) it.next()))) {
                        return true;
                    }
                }
            }
            return false;
        }
        Locale locale = Locale.US;
        i.e(locale, "Locale.US");
        String lowerCase = host.toLowerCase(locale);
        i.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        List<String> listA2 = a(x509Certificate, 2);
        if (!(listA2 instanceof Collection) || !listA2.isEmpty()) {
            for (String strConcat : listA2) {
                if (lowerCase.length() == 0 || t.t(lowerCase, ".", false) || t.l(lowerCase, "..", false) || strConcat == null || strConcat.length() == 0 || t.t(strConcat, ".", false) || t.l(strConcat, "..", false)) {
                    zA = false;
                } else {
                    String strConcat2 = !t.l(lowerCase, ".", false) ? lowerCase.concat(".") : lowerCase;
                    if (!t.l(strConcat, ".", false)) {
                        strConcat = strConcat.concat(".");
                    }
                    Locale locale2 = Locale.US;
                    i.e(locale2, "Locale.US");
                    if (strConcat == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String lowerCase2 = strConcat.toLowerCase(locale2);
                    i.e(lowerCase2, "(this as java.lang.String).toLowerCase(locale)");
                    if (!w.u(lowerCase2, "*", false)) {
                        zA = i.a(strConcat2, lowerCase2);
                    } else if (!t.t(lowerCase2, "*.", false) || w.B(lowerCase2, '*', 1, 4) != -1 || strConcat2.length() < lowerCase2.length() || "*.".equals(lowerCase2)) {
                        zA = false;
                    } else {
                        String strSubstring = lowerCase2.substring(1);
                        i.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
                        if (t.l(strConcat2, strSubstring, false) && ((length = strConcat2.length() - strSubstring.length()) <= 0 || w.G(strConcat2, length - 1, '.', 4) == -1)) {
                            zA = true;
                        } else {
                            zA = false;
                        }
                    }
                }
                if (zA) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(@NotNull String host, @NotNull SSLSession session) {
        i.f(host, "host");
        i.f(session, "session");
        try {
            Certificate certificate = session.getPeerCertificates()[0];
            if (certificate != null) {
                return b((X509Certificate) certificate, host);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (SSLException unused) {
            return false;
        }
    }
}
