package g7;

import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static h f53565a;

    public static void a(HashMap<String, String> map) {
        boolean z12;
        String str = map.get("peroid");
        boolean z13 = true;
        if (TextUtils.isEmpty(str)) {
            z12 = false;
        } else {
            try {
                l7.c.a().putLong("validperiod", Long.valueOf(str).longValue());
                z12 = true;
            } catch (NumberFormatException e12) {
                e12.printStackTrace();
                z12 = false;
            }
        }
        String str2 = map.get(Constants.KEY_EVENT_COLLECT_SWITCH);
        if (!TextUtils.isEmpty(str2)) {
            if (str2.equalsIgnoreCase("True")) {
                l7.c.a().putBoolean(Constants.KEY_EVENT_COLLECT_SWITCH, true);
            } else {
                l7.c.a().putBoolean(Constants.KEY_EVENT_COLLECT_SWITCH, false);
            }
            z12 = true;
        }
        String str3 = map.get("reportPeroid");
        if (TextUtils.isEmpty(str3)) {
            z13 = z12;
        } else {
            try {
                l7.c.a().putLong("report_validperiod", Long.valueOf(str3).longValue());
            } catch (NumberFormatException e13) {
                e13.printStackTrace();
                z13 = z12;
            }
        }
        if (z13) {
            l7.c.a().commit();
        }
    }

    public static int b() {
        h hVar = f53565a;
        if (hVar == null) {
            return -2;
        }
        int iA = b.a(hVar.f53572a.b());
        if (iA != -2 && iA != -3) {
            return iA;
        }
        int i12 = c.e.f53564a.e().f53562c;
        if (i12 >= 90) {
            return 0;
        }
        if (i12 >= 70) {
            return 1;
        }
        return i12 >= 0 ? 2 : 0;
    }

    public static float c() {
        h hVar = f53565a;
        if (hVar == null) {
            return -2.0f;
        }
        float fB = hVar.f53572a.b();
        if (fB < 0.0f) {
            fB = 80.0f;
        }
        return (int) fB;
    }
}
