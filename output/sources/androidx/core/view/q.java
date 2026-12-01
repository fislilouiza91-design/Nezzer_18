package androidx.core.view;

import android.view.ViewGroup;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(17)
public final class q {
    @DoNotInline
    public static int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getLayoutDirection();
    }

    @DoNotInline
    public static int b(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginEnd();
    }

    @DoNotInline
    public static int c(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.getMarginStart();
    }

    @DoNotInline
    public static boolean d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.isMarginRelative();
    }

    @DoNotInline
    public static void e(ViewGroup.MarginLayoutParams marginLayoutParams, int i12) {
        marginLayoutParams.resolveLayoutDirection(i12);
    }

    @DoNotInline
    public static void f(ViewGroup.MarginLayoutParams marginLayoutParams, int i12) {
        marginLayoutParams.setLayoutDirection(i12);
    }

    @DoNotInline
    public static void g(ViewGroup.MarginLayoutParams marginLayoutParams, int i12) {
        marginLayoutParams.setMarginEnd(i12);
    }

    @DoNotInline
    public static void h(ViewGroup.MarginLayoutParams marginLayoutParams, int i12) {
        marginLayoutParams.setMarginStart(i12);
    }
}
