package g7;

import android.text.TextUtils;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f53570a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f53571b;

    public static void a(DimensionValueSet dimensionValueSet, String str, float f12) {
        if (f12 <= 0.0f || dimensionValueSet == null) {
            return;
        }
        dimensionValueSet.setValue(str, f12 + "");
    }

    public static void b(DimensionValueSet dimensionValueSet, String str, int i12) {
        if (i12 <= 0 || dimensionValueSet == null) {
            return;
        }
        dimensionValueSet.setValue(str, i12 + "");
    }

    public static void c(DimensionValueSet dimensionValueSet, String str, String str2) {
        if (TextUtils.isEmpty(str2) || dimensionValueSet == null) {
            return;
        }
        dimensionValueSet.setValue(str, str2);
    }
}
