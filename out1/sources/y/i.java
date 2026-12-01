package y;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f17015a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f17016b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f17017c;

    public static synchronized boolean a() {
        int i10;
        if (f17015a) {
            return f17016b;
        }
        f17015a = true;
        String str = a.a().f16952b;
        if (str == null) {
            f17016b = false;
            f17015a = false;
            return false;
        }
        char[] charArray = str.toCharArray();
        while (i10 < charArray.length) {
            char c10 = charArray[i10];
            i10 = (c10 >= '0' && c10 <= '9') ? i10 + 1 : 0;
            f17016b = false;
            return false;
        }
        f17016b = true;
        return true;
    }

    public static String b() {
        try {
            String cookie = CookieManager.getInstance().getCookie("h5." + a.f16947l.getValue() + ".taobao.com");
            if (TextUtils.isEmpty(cookie)) {
                return null;
            }
            int iIndexOf = cookie.indexOf("abt=");
            char cCharAt = iIndexOf == -1 ? 'a' : cookie.charAt(iIndexOf + 4);
            if ('a' > cCharAt || cCharAt > 'z') {
                return null;
            }
            String strValueOf = String.valueOf(cCharAt);
            if (!strValueOf.equals(c1.b.e("abt", CodeInputView.EMPTY_TEXT))) {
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
        if (str.contains(".")) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit != null && strArrSplit.length >= 2) {
                lValueOf = Long.valueOf(Long.parseLong(strArrSplit[0]));
                str3 = strArrSplit[1];
            }
        }
        lValueOf = Long.valueOf(Long.parseLong(str));
        str3 = null;
        String[] strArrSplit2 = c1.b.e(str2, SplashScreen.track.spmD).split("\\.");
        return lValueOf.longValue() > Long.parseLong(strArrSplit2[0]) || (lValueOf.longValue() == Long.parseLong(strArrSplit2[0]) && (str3 == null ? strArrSplit2.length > 1 : !((strArrSplit2.length <= 1 || str3.equals(strArrSplit2[1])) && strArrSplit2.length >= 2)));
    }
}
