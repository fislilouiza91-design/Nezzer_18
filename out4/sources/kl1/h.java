package kl1;

import com.ugc.aaf.base.util.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h extends j {
    public final void a(d dVar) {
        StringBuilder sb = new StringBuilder();
        while (dVar.b()) {
            char cA = dVar.a();
            dVar.f++;
            g(cA, sb);
            if (sb.length() % 3 == 0) {
                j.n(dVar, sb);
                if (fy1.a.g(dVar.a, dVar.f, 3) != 3) {
                    dVar.g = 0;
                    break;
                }
            }
        }
        i(dVar, sb);
    }

    public final int g(char c, StringBuilder sb) {
        if (c == '\r') {
            sb.append((char) 0);
            return 1;
        }
        if (c == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c == '*') {
            sb.append((char) 1);
            return 1;
        }
        if (c == '>') {
            sb.append((char) 2);
            return 1;
        }
        if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
            return 1;
        }
        if (c < 'A' || c > 'Z') {
            fy1.a.c(c);
            throw null;
        }
        sb.append((char) (c - '3'));
        return 1;
    }

    public final int h() {
        return 3;
    }

    public final void i(d dVar, StringBuilder sb) {
        StringBuilder sb2 = dVar.e;
        dVar.c(sb2.length());
        int length = dVar.h.b - sb2.length();
        dVar.f -= sb.length();
        String str = dVar.a;
        if ((str.length() - dVar.i) - dVar.f > 1 || length > 1 || (str.length() - dVar.i) - dVar.f != length) {
            dVar.d((char) 254);
        }
        if (dVar.g < 0) {
            dVar.g = 0;
        }
    }
}
