package mi1;

import android.os.Build;
import com.uc.webview.export.extension.UCExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f61902a;

    static {
        f61902a = Build.VERSION.SDK_INT >= 31 ? UCExtension.EXTEND_INPUT_TYPE_IDCARD : 0;
    }
}
