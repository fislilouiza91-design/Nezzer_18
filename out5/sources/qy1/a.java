package qy1;

import android.taobao.windvane.extra.uc.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {
    public final String a;
    public final int b;

    public a(String str, int i) {
        int length;
        if (i < 0) {
            throw new IllegalArgumentException(i.b("The number of function arguments can not be less than 0 for '", str, "'"));
        }
        if (str != null && (length = str.length()) != 0) {
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isLetter(cCharAt) || cCharAt == '_' || (Character.isDigit(cCharAt) && i2 > 0)) {
                }
            }
            this.a = str;
            this.b = i;
            return;
        }
        throw new IllegalArgumentException(i.b("The function name '", str, "' is invalid"));
    }

    public abstract double a(double... dArr);
}
