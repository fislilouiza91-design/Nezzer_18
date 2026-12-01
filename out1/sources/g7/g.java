package g7;

import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f13583a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static b f13584b;

    public static void a(DimensionValueSet dimensionValueSet, String str, float f10) {
        if (f10 <= 0.0f || dimensionValueSet == null) {
            return;
        }
        dimensionValueSet.setValue(str, f10 + CodeInputView.EMPTY_TEXT);
    }

    public static void b(DimensionValueSet dimensionValueSet, String str, int i10) {
        if (i10 <= 0 || dimensionValueSet == null) {
            return;
        }
        dimensionValueSet.setValue(str, i10 + CodeInputView.EMPTY_TEXT);
    }

    public static void c(DimensionValueSet dimensionValueSet, String str, String str2) {
        if (TextUtils.isEmpty(str2) || dimensionValueSet == null) {
            return;
        }
        dimensionValueSet.setValue(str, str2);
    }
}
