package g7;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h f13578a;

    public static void a(HashMap<String, String> map) {
        boolean z10;
        String str = map.get("peroid");
        boolean z11 = true;
        if (TextUtils.isEmpty(str)) {
            z10 = false;
        } else {
            try {
                l7.c.a().putLong("validperiod", Long.valueOf(str).longValue());
                z10 = true;
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
                z10 = false;
            }
        }
        String str2 = map.get("switch");
        if (!TextUtils.isEmpty(str2)) {
            if (str2.equalsIgnoreCase("True")) {
                l7.c.a().putBoolean("switch", true);
            } else {
                l7.c.a().putBoolean("switch", false);
            }
            z10 = true;
        }
        String str3 = map.get("reportPeroid");
        if (TextUtils.isEmpty(str3)) {
            z11 = z10;
        } else {
            try {
                l7.c.a().putLong("report_validperiod", Long.valueOf(str3).longValue());
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
                z11 = z10;
            }
        }
        if (z11) {
            l7.c.a().commit();
        }
    }

    public static int b() {
        h hVar = f13578a;
        if (hVar == null) {
            return -2;
        }
        int iA = b.a(hVar.f13585a.b());
        if (iA != -2 && iA != -3) {
            return iA;
        }
        int i10 = c.e.f13577a.e().f13575c;
        if (i10 >= 90) {
            return 0;
        }
        if (i10 >= 70) {
            return 1;
        }
        return i10 >= 0 ? 2 : 0;
    }

    public static float c() {
        h hVar = f13578a;
        if (hVar == null) {
            return -2.0f;
        }
        float fB = hVar.f13585a.b();
        if (fB < 0.0f) {
            fB = 80.0f;
        }
        return (int) fB;
    }
}
