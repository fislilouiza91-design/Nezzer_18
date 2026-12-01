package androidx.core.view;

import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(17)
public final class o {
    @DoNotInline
    public static void a(int i12, int i13, int i14, Rect rect, int i15, int i16, Rect rect2, int i17) {
        Gravity.apply(i12, i13, i14, rect, i15, i16, rect2, i17);
    }

    @DoNotInline
    public static void b(int i12, int i13, int i14, Rect rect, Rect rect2, int i15) {
        Gravity.apply(i12, i13, i14, rect, rect2, i15);
    }

    @DoNotInline
    public static void c(int i12, Rect rect, Rect rect2, int i13) {
        Gravity.applyDisplay(i12, rect, rect2, i13);
    }
}
