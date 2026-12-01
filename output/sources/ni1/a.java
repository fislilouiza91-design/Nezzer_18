package ni1;

import android.os.Build;
import com.uc.webview.export.extension.UCExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f63078a;

    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    static {
        int i12 = Build.VERSION.SDK_INT;
        int i13 = UCExtension.EXTEND_INPUT_TYPE_IDCARD;
        if (i12 < 31) {
            if (i12 >= 30) {
                String str = Build.VERSION.CODENAME;
                if (str.length() != 1 || str.charAt(0) < 'S' || str.charAt(0) > 'Z') {
                    i13 = 0;
                }
            } else {
                i13 = 0;
            }
        }
        f63078a = i13;
    }
}
