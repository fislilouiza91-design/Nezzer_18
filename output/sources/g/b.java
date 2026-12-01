package g;

import android.content.res.Resources;
import android.util.TypedValue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    public static int a(float f12, Resources resources) {
        return (int) TypedValue.applyDimension(1, f12, resources.getDisplayMetrics());
    }
}
