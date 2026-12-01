package n2;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class c {
    public static void a(int i12, StringBuilder sb2) {
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append(WVUtils.URL_DATA_CHAR);
            if (i13 < i12 - 1) {
                sb2.append(",");
            }
        }
    }
}
