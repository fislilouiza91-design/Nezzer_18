package l7;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.uc.crashsdk.JNIBridge;
import java.math.BigDecimal;
import ws1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static void a(int i10, String str, String str2, Exception exc) {
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 > 4) {
            i10 = 4;
        }
        try {
            Class<?> cls = Class.forName("android.util.Log");
            String[] strArr = {"v", "d", "i", AHESnapshotModel.KEY_W, "e"};
            if (exc != null) {
                cls.getDeclaredMethod(strArr[i10], String.class, String.class, Throwable.class).invoke(null, str, str2, exc);
            } else {
                cls.getDeclaredMethod(strArr[i10], String.class, String.class).invoke(null, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(String str) {
        if (g.a()) {
            a(1, "crashsdk", str, null);
        }
    }

    public static void c(String str, Exception exc) {
        if (g.a()) {
            a(4, "crashsdk", str, exc);
        }
    }

    public static void d(String str) {
        if (g.a()) {
            a(2, "crashsdk", str, null);
        }
    }

    public static void e(String str) {
        if (g.a()) {
            a(3, "crashsdk", str, null);
        }
    }

    public static void f(String str) {
        if (ws1.b.s) {
            JNIBridge.nativeLog(4, "crashsdk", str);
        } else {
            a(2, "crashsdk", str, null);
        }
    }

    public static void g(String str, String str2) {
        if (ws1.b.s) {
            JNIBridge.nativeLog(5, str, str2);
        } else {
            a(3, str, str2, null);
        }
    }

    public static void h(String str, String str2) {
        if (ws1.b.s) {
            JNIBridge.nativeLog(6, str, str2);
        } else {
            a(4, str, str2, null);
        }
    }

    public static float i(float f10, float f11) {
        return new BigDecimal(Float.toString(f10)).divide(new BigDecimal(Float.toString(f11)), 2, 1).floatValue();
    }
}
