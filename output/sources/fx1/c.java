package fx1;

import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.taobao.ju.track.csv.CsvReader;
import com.taobao.tao.log.TLogConstant;
import kl1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements kl1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static gx1.c f53185a;

    public static String b(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (sb2.charAt(0) << 18) + ((length >= 2 ? sb2.charAt(1) : (char) 0) << CsvReader.Letters.FORM_FEED) + ((length >= 3 ? sb2.charAt(2) : (char) 0) << 6) + (length >= 4 ? sb2.charAt(3) : (char) 0);
        char c12 = (char) ((iCharAt >> 16) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        char c13 = (char) ((iCharAt >> 8) & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        char c14 = (char) (iCharAt & CommonSearchBar.STROKE_ALPHA_OPAQUE);
        StringBuilder sb3 = new StringBuilder(3);
        sb3.append(c12);
        if (length >= 2) {
            sb3.append(c13);
        }
        if (length >= 3) {
            sb3.append(c14);
        }
        return sb3.toString();
    }

    @Override // kl1.c
    public void a(d dVar) {
        String str;
        StringBuilder sb2;
        boolean z12;
        StringBuilder sb3 = new StringBuilder();
        while (true) {
            boolean zB = dVar.b();
            str = dVar.f57821a;
            sb2 = dVar.f57825e;
            z12 = true;
            if (!zB) {
                break;
            }
            char cA = dVar.a();
            if (cA >= ' ' && cA <= '?') {
                sb3.append(cA);
            } else {
                if (cA < '@' || cA > '^') {
                    fy1.a.c(cA);
                    throw null;
                }
                sb3.append((char) (cA - '@'));
            }
            dVar.f57826f++;
            if (sb3.length() >= 4) {
                sb2.append(b(sb3));
                sb3.delete(0, 4);
                if (fy1.a.g(str, dVar.f57826f, 4) != 4) {
                    dVar.f57827g = 0;
                    break;
                }
            }
        }
        sb3.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
        try {
            int length = sb3.length();
            if (length == 0) {
                dVar.f57827g = 0;
                return;
            }
            if (length == 1) {
                dVar.c(sb2.length());
                int length2 = dVar.f57828h.f57836b - sb2.length();
                int length3 = (str.length() - dVar.f57829i) - dVar.f57826f;
                if (length3 > length2) {
                    dVar.c(sb2.length() + 1);
                    length2 = dVar.f57828h.f57836b - sb2.length();
                }
                if (length3 <= length2 && length2 <= 2) {
                    dVar.f57827g = 0;
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i12 = length - 1;
            String strB = b(sb3);
            if (dVar.b() || i12 > 2) {
                z12 = false;
            }
            if (i12 <= 2) {
                dVar.c(sb2.length() + i12);
                if (dVar.f57828h.f57836b - sb2.length() >= 3) {
                    dVar.c(sb2.length() + strB.length());
                    z12 = false;
                }
            }
            if (z12) {
                dVar.f57828h = null;
                dVar.f57826f -= i12;
            } else {
                sb2.append(strB);
            }
            dVar.f57827g = 0;
        } catch (Throwable th2) {
            dVar.f57827g = 0;
            throw th2;
        }
    }
}
