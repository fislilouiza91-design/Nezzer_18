package s2;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.alibaba.fastjson.parser.JSONToken;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(JSONToken.SET)
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f15732a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f15733b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Field f15734c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f15735d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f15736e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f15737f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f15738g = true;

    @SuppressLint({"NewApi"})
    public float a(@NonNull View view) {
        if (f15736e) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f15736e = false;
            }
        }
        return view.getAlpha();
    }

    public void b(@NonNull View view, int i10, int i11, int i12, int i13) {
        if (!f15733b) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
                f15732a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f15733b = true;
        }
        Method method = f15732a;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
            } catch (IllegalAccessException unused2) {
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void c(@NonNull View view, float f10) {
        if (f15736e) {
            try {
                com.huawei.hms.framework.common.c.b(view, f10);
                return;
            } catch (NoSuchMethodError unused) {
                f15736e = false;
            }
        }
        view.setAlpha(f10);
    }

    public void d(int i10, @NonNull View view) {
        if (!f15735d) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f15734c = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f15735d = true;
        }
        Field field = f15734c;
        if (field != null) {
            try {
                f15734c.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void e(@NonNull Matrix matrix, @NonNull View view) {
        if (f15737f) {
            try {
                com.huawei.hms.framework.common.e.b(matrix, view);
            } catch (NoSuchMethodError unused) {
                f15737f = false;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void f(@NonNull Matrix matrix, @NonNull View view) {
        if (f15738g) {
            try {
                com.huawei.hms.framework.common.f.c(matrix, view);
            } catch (NoSuchMethodError unused) {
                f15738g = false;
            }
        }
    }
}
