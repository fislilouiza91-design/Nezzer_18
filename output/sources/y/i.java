package y;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.taobao.ju.track.impl.TrackImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f73619a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f73620b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f73621c;

    public static synchronized boolean a() {
        int i12;
        if (f73619a) {
            return f73620b;
        }
        f73619a = true;
        String str = a.a().f73556b;
        if (str == null) {
            f73620b = false;
            f73619a = false;
            return false;
        }
        char[] charArray = str.toCharArray();
        while (i12 < charArray.length) {
            char c12 = charArray[i12];
            i12 = (c12 >= '0' && c12 <= '9') ? i12 + 1 : 0;
            f73620b = false;
            return false;
        }
        f73620b = true;
        return true;
    }

    public static String b() {
        try {
            String cookie = CookieManager.getInstance().getCookie("h5." + a.f73551l.getValue() + ".taobao.com");
            if (TextUtils.isEmpty(cookie)) {
                return null;
            }
            int iIndexOf = cookie.indexOf("abt=");
            char cCharAt = iIndexOf == -1 ? 'a' : cookie.charAt(iIndexOf + 4);
            if ('a' > cCharAt || cCharAt > 'z') {
                return null;
            }
            String strValueOf = String.valueOf(cCharAt);
            if (!strValueOf.equals(c1.b.e("abt", ""))) {
                c1.b.h("wv_main_config", "abt", strValueOf);
            }
            return strValueOf;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean c(String str, String str2) {
        Long lValueOf;
        String str3;
        if (str.contains(TrackImpl.PARAM_INTERNAL_SPM_SPLIT)) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit != null && strArrSplit.length >= 2) {
                lValueOf = Long.valueOf(Long.parseLong(strArrSplit[0]));
                str3 = strArrSplit[1];
            }
        }
        lValueOf = Long.valueOf(Long.parseLong(str));
        str3 = null;
        String[] strArrSplit2 = c1.b.e(str2, "0").split("\\.");
        return lValueOf.longValue() > Long.parseLong(strArrSplit2[0]) || (lValueOf.longValue() == Long.parseLong(strArrSplit2[0]) && (str3 == null ? strArrSplit2.length > 1 : !((strArrSplit2.length <= 1 || str3.equals(strArrSplit2[1])) && strArrSplit2.length >= 2)));
    }
}
