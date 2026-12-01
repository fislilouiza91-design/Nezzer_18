package ah0;

import android.text.TextUtils;
import java.util.Map;
import zg0.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements c {
    public static void a(String str, String str2, String str3, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }

    @Override // zg0.c
    public void onConfigUpdate(String str, Map map) {
        if (map == null) {
            return;
        }
        if (map.containsKey("third_party_domain_regex")) {
            String str2 = (String) map.get("third_party_domain_regex");
            if (!TextUtils.isEmpty(str2) && !str2.equals(b.f573a)) {
                ib0.a.c().A("third_party_domain_regex", str2);
                b.f573a = str2;
                b.f576d = null;
            }
        }
        if (map.containsKey("ali_domain_regex")) {
            String str3 = (String) map.get("ali_domain_regex");
            if (!TextUtils.isEmpty(str3) && !str3.equals(b.f574b)) {
                ib0.a.c().A("ali_domain_regex", str3);
                b.f574b = str3;
                b.f575c = null;
            }
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(ib0.a.c().a("enableIpAccess", false));
            if (map.containsKey("enableIpAccess")) {
                b.f577e = Boolean.valueOf(Boolean.parseBoolean((String) map.get("enableIpAccess")));
            } else {
                b.f577e = Boolean.FALSE;
            }
            if (boolValueOf.equals(b.f577e)) {
                return;
            }
            ib0.a.c().u("enableIpAccess", b.f577e.booleanValue());
        } catch (Throwable unused) {
        }
    }
}
