package qj;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f66542a;

    /* JADX INFO: renamed from: qj.a$a, reason: collision with other inner class name */
    public static class C0870a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f66543a;

        static {
            a aVar = new a();
            aVar.f66542a = new HashMap();
            f66543a = aVar;
        }
    }

    public final String a(Context context) {
        HashMap map = this.f66542a;
        String str = (String) map.get("sp_lang_string_key");
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = pj.a.a(context, "sp_lang_string_key");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        Locale localeA = rj.b.a();
        String language = localeA != null ? localeA.getLanguage() : "";
        map.put("sp_lang_string_key", language);
        pj.a.c(context, "sp_lang_string_key", language);
        return language;
    }

    public final String b(Context context) {
        HashMap map = this.f66542a;
        String str = (String) map.get("sp_region_string_key");
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = pj.a.a(context, "sp_region_string_key");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        Locale localeA = rj.b.a();
        String country = localeA != null ? localeA.getCountry() : "";
        map.put("sp_region_string_key", country);
        pj.a.c(context, "sp_region_string_key", country);
        return country;
    }

    public final String c(Context context) {
        HashMap map = this.f66542a;
        String str = (String) map.get("sp_timezone_string_key");
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = pj.a.a(context, "sp_timezone_string_key");
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        TimeZone timeZone = TimeZone.getDefault();
        String id = timeZone != null ? timeZone.getID() : "";
        map.put("sp_timezone_string_key", id);
        pj.a.c(context, "sp_timezone_string_key", id);
        return id;
    }

    public final void d(Context context) {
        String strB = b(context);
        String strA = a(context);
        HashMap map = this.f66542a;
        String strA2 = (String) map.get("sp_currency_string_key");
        if (TextUtils.isEmpty(strA2)) {
            strA2 = pj.a.a(context, "sp_currency_string_key");
            if (TextUtils.isEmpty(strA2)) {
                Locale localeA = rj.b.a();
                strA2 = (String) b.f66544a.get(localeA != null ? localeA.getCountry() : "");
                if (TextUtils.isEmpty(strA2)) {
                    strA2 = "USD";
                }
                map.put("sp_currency_string_key", strA2);
                pj.a.c(context, "sp_currency_string_key", strA2);
            }
        }
        String strC = c(context);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(strB)) {
            ah0.a.a("region=", strB, ContainerUtils.FIELD_DELIMITER, sb2);
        }
        if (!TextUtils.isEmpty(strA)) {
            ah0.a.a("lang=", strA, ContainerUtils.FIELD_DELIMITER, sb2);
        }
        if (!TextUtils.isEmpty(strA2)) {
            ah0.a.a("currency=", strA2, ContainerUtils.FIELD_DELIMITER, sb2);
        }
        if (!TextUtils.isEmpty(strC)) {
            sb2.append("tz=");
            sb2.append(strC);
        }
        pj.a.c(context, "sp_locale_string_key", sb2.toString());
    }
}
