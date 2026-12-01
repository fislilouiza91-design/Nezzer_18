package qy1;

import android.taobao.windvane.extra.uc.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f66938b;

    public a(String str, int i12) {
        int length;
        if (i12 < 0) {
            throw new IllegalArgumentException(i.b("The number of function arguments can not be less than 0 for '", str, "'"));
        }
        if (str != null && (length = str.length()) != 0) {
            for (int i13 = 0; i13 < length; i13++) {
                char cCharAt = str.charAt(i13);
                if (Character.isLetter(cCharAt) || cCharAt == '_' || (Character.isDigit(cCharAt) && i13 > 0)) {
                }
            }
            this.f66937a = str;
            this.f66938b = i12;
            return;
        }
        throw new IllegalArgumentException(i.b("The function name '", str, "' is invalid"));
    }

    public abstract double a(double... dArr);
}
