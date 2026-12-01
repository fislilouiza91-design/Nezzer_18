package androidx.core.widget;

import android.os.Build;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f2585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f2586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f2587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f2588d;

    @RequiresApi(19)
    public static class a {
        @DoNotInline
        public static void a(PopupWindow popupWindow, View view, int i12, int i13, int i14) {
            popupWindow.showAsDropDown(view, i12, i13, i14);
        }
    }

    @RequiresApi(23)
    public static class b {
        @DoNotInline
        public static boolean a(PopupWindow popupWindow) {
            return popupWindow.getOverlapAnchor();
        }

        @DoNotInline
        public static int b(PopupWindow popupWindow) {
            return popupWindow.getWindowLayoutType();
        }

        @DoNotInline
        public static void c(PopupWindow popupWindow, boolean z12) {
            popupWindow.setOverlapAnchor(z12);
        }

        @DoNotInline
        public static void d(PopupWindow popupWindow, int i12) {
            popupWindow.setWindowLayoutType(i12);
        }
    }

    public static void a(@NonNull PopupWindow popupWindow, boolean z12) {
        if (Build.VERSION.SDK_INT >= 23) {
            b.c(popupWindow, z12);
            return;
        }
        if (!f2588d) {
            try {
                Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                f2587c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f2588d = true;
        }
        Field field = f2587c;
        if (field != null) {
            try {
                field.set(popupWindow, Boolean.valueOf(z12));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public static void b(@NonNull PopupWindow popupWindow, int i12) {
        if (Build.VERSION.SDK_INT >= 23) {
            b.d(popupWindow, i12);
            return;
        }
        if (!f2586b) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f2585a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            f2586b = true;
        }
        Method method = f2585a;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i12));
            } catch (Exception unused2) {
            }
        }
    }
}
