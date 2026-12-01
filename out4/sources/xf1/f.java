package xf1;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    public static gr0.a.d a;

    @NonNull
    public static String[] a(String[] strArr) {
        if (strArr.length % 2 != 0) {
            new IllegalArgumentException(Arrays.toString(strArr));
            e.b("UTAdapter", "event not paired");
        }
        String[] strArr2 = new String[strArr.length / 2];
        for (int i = 0; i < strArr.length / 2; i++) {
            int i2 = i * 2;
            String str = strArr[i2 + 1];
            if (str == null) {
                str = "";
            }
            strArr2[i] = b.b.a(strArr[i2], "=", str, new StringBuilder());
        }
        return strArr2;
    }

    public static void b(String str, String str2, String... strArr) {
        a.g(str, str2, a(strArr));
    }
}
