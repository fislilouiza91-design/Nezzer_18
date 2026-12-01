package s2;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(21)
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f67830a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f67831b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f67832c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f67833d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f67834e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f67835f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f67836g = true;

    @SuppressLint({"NewApi"})
    public float a(@NonNull View view) {
        if (f67834e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f67834e = false;
            }
        }
        return view.getAlpha();
    }

    public void b(@NonNull View view, int i12, int i13, int i14, int i15) {
        if (!f67831b) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
                f67830a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f67831b = true;
        }
        Method method = f67830a;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15));
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e12) {
                throw new RuntimeException(e12.getCause());
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void c(@NonNull View view, float f12) {
        if (f67834e) {
            try {
                view.setTransitionAlpha(f12);
                return;
            } catch (NoSuchMethodError unused) {
                f67834e = false;
            }
        }
        view.setAlpha(f12);
    }

    public void d(int i12, @NonNull View view) {
        if (!f67833d) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f67832c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f67833d = true;
        }
        Field field = f67832c;
        if (field != null) {
            try {
                f67832c.setInt(view, i12 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void e(@NonNull Matrix matrix, @NonNull View view) {
        if (f67835f) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f67835f = false;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void f(@NonNull Matrix matrix, @NonNull View view) {
        if (f67836g) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f67836g = false;
            }
        }
    }
}
