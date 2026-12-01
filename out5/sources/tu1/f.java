package tu1;

import aq0.a0;
import com.alibaba.android.umbrella.link.m;
import com.google.android.gms.measurement.internal.m9;
import com.google.android.gms.measurement.internal.r3;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f implements r3 {
    public final Object a;

    public void a(String str, int i, IOException iOException, byte[] bArr, Map map) {
        ((m9) this.a).m(str, i, iOException, bArr, map);
    }

    public boolean b(double d, String... strArr) {
        double d2;
        if (strArr.length != 0) {
            for (String str : strArr) {
                ci.b bVar = (ci.b) this.a;
                bVar.getClass();
                try {
                    d2 = Double.parseDouble(bVar.a(str, String.valueOf(-1.0d)));
                } catch (NumberFormatException unused) {
                    d2 = -1.0d;
                }
                char c = d2 == -1.0d ? (char) 2 : d > d2 ? (char) 1 : (char) 0;
                if (2 != c) {
                    return 1 == c;
                }
            }
        }
        return d > 0.0d;
    }

    public boolean c(String str, String str2) {
        return e(String.format("G_%S_%S", str, str2), String.format("G_%S_%S", str, "ANY"), "G_ANY_ANY");
    }

    public boolean d(String str, String str2, String str3, String str4) {
        double dRandom = Math.random();
        String str5 = m.b(str2) ? str2 : "ANY";
        if (m.b(str4)) {
            String strA = b.b.a(str3, "_", str4, ag0.i.c("CF_", str, "_", str5, "_"));
            String strB = a0.b(ag0.i.c("CF_", str, "_", str5, "_"), str3, "_ANY");
            String strA2 = android.taobao.windvane.extra.uc.m.a("CF_", str, "_", str5, "_ANY_ANY");
            StringBuilder sbC = ag0.i.c("CF_", str, "_ANY_", str3, "_");
            sbC.append(str4);
            return b(dRandom, strA, strB, strA2, sbC.toString(), android.taobao.windvane.extra.uc.i.b("CF_", str, "_ANY_ANY_ANY"), "CF_ANY_ANY_ANY_ANY");
        }
        if ("TSchedule".equals(str)) {
            StringBuilder sbC2 = ag0.i.c("CS_", str, "_", str5, "_");
            sbC2.append(str3);
            return b(dRandom, sbC2.toString(), android.taobao.windvane.extra.uc.m.a("CS_", str, "_", str5, "_ANY"), android.taobao.windvane.extra.uc.i.b("CS_", str, "_ANY_ANY"), "CS_ANY_ANY_ANY");
        }
        StringBuilder sbC3 = ag0.i.c("CS_", str, "_", str5, "_");
        sbC3.append(str3);
        return b(dRandom, sbC3.toString(), "CS_ANY_ANY_ANY");
    }

    public boolean e(String... strArr) {
        if (strArr.length != 0) {
            for (String str : strArr) {
                if (!m.a(str)) {
                    String strA = ((ci.b) this.a).a(str, "");
                    Boolean boolValueOf = m.a(strA) ? null : Boolean.valueOf(strA);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                }
            }
        }
        return false;
    }

    public f() {
        this.a = new ci.b();
    }
}
