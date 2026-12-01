package yf1;

import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            if (str.lastIndexOf("/") > 0) {
                if (str.indexOf(".jpg") > 0) {
                    return str.substring(str.lastIndexOf("/") + 1, str.indexOf(".jpg") + 4);
                }
                if (str.indexOf(".jpeg") > 0) {
                    return str.substring(str.lastIndexOf("/") + 1, str.indexOf(".jpeg") + 5);
                }
                if (str.indexOf(".png") > 0) {
                    return str.substring(str.lastIndexOf("/") + 1, str.indexOf(".png") + 4);
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }
}
