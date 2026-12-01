package dn;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.app.AEApp;
import kl1.c;
import kl1.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements c {
    public static boolean a = false;

    /* JADX WARN: Multi-variable type inference failed */
    public static int b(AEApp aEApp, int i) {
        return (int) ((i * aEApp.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void a(d dVar) {
        int i;
        int i2 = dVar.f;
        String str = dVar.a;
        int length = str.length();
        if (i2 < length) {
            char cCharAt = str.charAt(i2);
            i = 0;
            while (fy1.a.d(cCharAt) && i2 < length) {
                i++;
                i2++;
                if (i2 < length) {
                    cCharAt = str.charAt(i2);
                }
            }
        } else {
            i = 0;
        }
        if (i >= 2) {
            char cCharAt2 = str.charAt(dVar.f);
            char cCharAt3 = str.charAt(dVar.f + 1);
            if (fy1.a.d(cCharAt2) && fy1.a.d(cCharAt3)) {
                dVar.d((char) ((cCharAt3 - '0') + ((cCharAt2 - '0') * 10) + SecExceptionCode.SEC_ERROR_INIT_STRONG_DEPEND_ERROR));
                dVar.f += 2;
                return;
            } else {
                throw new IllegalArgumentException("not digits: " + cCharAt2 + cCharAt3);
            }
        }
        char cA = dVar.a();
        int iG = fy1.a.g(str, dVar.f, 0);
        if (iG == 0) {
            if (!fy1.a.e(cA)) {
                dVar.d((char) (cA + 1));
                dVar.f++;
                return;
            } else {
                dVar.d((char) 235);
                dVar.d((char) (cA - 127));
                dVar.f++;
                return;
            }
        }
        if (iG == 1) {
            dVar.d((char) 230);
            dVar.g = 1;
            return;
        }
        if (iG == 2) {
            dVar.d((char) 239);
            dVar.g = 2;
            return;
        }
        if (iG == 3) {
            dVar.d((char) 238);
            dVar.g = 3;
        } else if (iG == 4) {
            dVar.d((char) 240);
            dVar.g = 4;
        } else {
            if (iG != 5) {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(iG)));
            }
            dVar.d((char) 231);
            dVar.g = 5;
        }
    }
}
