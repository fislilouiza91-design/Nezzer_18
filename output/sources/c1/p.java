package c1;

import android.annotation.SuppressLint;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.taobao.windvane.util.MimeTypeEnum;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SuppressLint({"DefaultLocale"})
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f6264a = new HashMap();

    static {
        for (MimeTypeEnum mimeTypeEnum : MimeTypeEnum.values()) {
            f6264a.put(mimeTypeEnum.getSuffix(), mimeTypeEnum.getMimeType());
        }
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().startsWith("http://") || str.toLowerCase().startsWith("https://");
    }

    public static String b(String str) {
        return (TextUtils.isEmpty(str) || str.indexOf("#") == -1) ? str : str.substring(0, str.indexOf("#"));
    }

    public static String c(String str) {
        int iIndexOf;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i12 = 0;
        while (true) {
            iIndexOf = str.indexOf(WVUtils.URL_DATA_CHAR, i12);
            if (iIndexOf == -1) {
                iIndexOf = -1;
                break;
            }
            int i13 = iIndexOf + 1;
            if (i13 >= length || str.charAt(i13) != '?') {
                break;
            }
            i12 = iIndexOf + 2;
        }
        if (iIndexOf != -1) {
            return str.substring(0, iIndexOf);
        }
        return str.indexOf("#") > 0 ? str.substring(0, str.indexOf("#")) : str;
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strReplace = str.startsWith("http:") ? str.replace("http:", "") : null;
        if (str.startsWith("https:")) {
            strReplace = str.replace("https:", "");
        }
        return TextUtils.isEmpty(strReplace) ? str : strReplace;
    }
}
