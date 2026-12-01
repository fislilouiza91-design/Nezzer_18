package n2;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class c {
    public static void a(int i10, StringBuilder sb2) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(WVUtils.URL_DATA_CHAR);
            if (i11 < i10 - 1) {
                sb2.append(",");
            }
        }
    }
}
