package fx1;

import com.taobao.tao.log.TLogConstant;
import kl1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements kl1.c {
    public static gx1.c a;

    public static String b(StringBuilder sb) {
        int length = sb.length();
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (sb.charAt(0) << 18) + ((length >= 2 ? sb.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? sb.charAt(2) : (char) 0) << 6) + (length >= 4 ? sb.charAt(3) : (char) 0);
        char c = (char) ((iCharAt >> 16) & 255);
        char c2 = (char) ((iCharAt >> 8) & 255);
        char c3 = (char) (iCharAt & 255);
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c);
        if (length >= 2) {
            sb2.append(c2);
        }
        if (length >= 3) {
            sb2.append(c3);
        }
        return sb2.toString();
    }

    public void a(d dVar) {
        String str;
        StringBuilder sb;
        boolean z;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            boolean zB = dVar.b();
            str = dVar.a;
            sb = dVar.e;
            z = true;
            if (!zB) {
                break;
            }
            char cA = dVar.a();
            if (cA >= ' ' && cA <= '?') {
                sb2.append(cA);
            } else {
                if (cA < '@' || cA > '^') {
                    fy1.a.c(cA);
                    throw null;
                }
                sb2.append((char) (cA - '@'));
            }
            dVar.f++;
            if (sb2.length() >= 4) {
                sb.append(b(sb2));
                sb2.delete(0, 4);
                if (fy1.a.g(str, dVar.f, 4) != 4) {
                    dVar.g = 0;
                    break;
                }
            }
        }
        sb2.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
        try {
            int length = sb2.length();
            if (length == 0) {
                dVar.g = 0;
                return;
            }
            if (length == 1) {
                dVar.c(sb.length());
                int length2 = dVar.h.b - sb.length();
                int length3 = (str.length() - dVar.i) - dVar.f;
                if (length3 > length2) {
                    dVar.c(sb.length() + 1);
                    length2 = dVar.h.b - sb.length();
                }
                if (length3 <= length2 && length2 <= 2) {
                    dVar.g = 0;
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i = length - 1;
            String strB = b(sb2);
            if (dVar.b() || i > 2) {
                z = false;
            }
            if (i <= 2) {
                dVar.c(sb.length() + i);
                if (dVar.h.b - sb.length() >= 3) {
                    dVar.c(sb.length() + strB.length());
                    z = false;
                }
            }
            if (z) {
                dVar.h = null;
                dVar.f -= i;
            } else {
                sb.append(strB);
            }
            dVar.g = 0;
        } catch (Throwable th) {
            dVar.g = 0;
            throw th;
        }
    }
}
