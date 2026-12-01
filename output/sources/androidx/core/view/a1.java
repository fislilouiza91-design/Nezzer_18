package androidx.core.view;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(21)
public final class a1 {
    @DoNotInline
    public static boolean a(ViewParent viewParent, View view, float f12, float f13, boolean z12) {
        return viewParent.onNestedFling(view, f12, f13, z12);
    }

    @DoNotInline
    public static boolean b(ViewParent viewParent, View view, float f12, float f13) {
        return viewParent.onNestedPreFling(view, f12, f13);
    }

    @DoNotInline
    public static void c(ViewParent viewParent, View view, int i12, int i13, int[] iArr) {
        viewParent.onNestedPreScroll(view, i12, i13, iArr);
    }

    @DoNotInline
    public static void d(ViewParent viewParent, View view, int i12, int i13, int i14, int i15) {
        viewParent.onNestedScroll(view, i12, i13, i14, i15);
    }

    @DoNotInline
    public static void e(ViewParent viewParent, View view, View view2, int i12) {
        viewParent.onNestedScrollAccepted(view, view2, i12);
    }

    @DoNotInline
    public static boolean f(ViewParent viewParent, View view, View view2, int i12) {
        return viewParent.onStartNestedScroll(view, view2, i12);
    }

    @DoNotInline
    public static void g(ViewParent viewParent, View view) {
        viewParent.onStopNestedScroll(view);
    }
}
