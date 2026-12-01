package f61;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.aliexpress.service.utils.permission.AfterPermissionGranted;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class b {

    public interface a extends androidx.core.app.b.g {
        void onPermissionsDenied(int i12, List<String> list);

        void onPermissionsGranted(int i12, List<String> list);
    }

    public static void a(Object obj) {
        if (!(obj instanceof Fragment) && !(obj instanceof Activity)) {
            throw new IllegalArgumentException("Caller must be an Activity or a Fragment.");
        }
        if (!(obj instanceof a)) {
            throw new IllegalArgumentException("Caller must implement PermissionCallbacks.");
        }
    }

    public static void b(Object obj, String[] strArr, int i12) {
        a(obj);
        if (obj instanceof Activity) {
            androidx.core.app.b.e((Activity) obj, strArr, i12);
        } else if (obj instanceof Fragment) {
            try {
                ((Fragment) obj).requestPermissions(strArr, i12);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean c(Context context, String... strArr) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        for (String str : strArr) {
            if (ContextCompat.a(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static void d(int i12, String[] strArr, int[] iArr, Object obj) {
        a(obj);
        a aVar = (a) obj;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i13 = 0; i13 < strArr.length; i13++) {
            String str = strArr[i13];
            if (iArr[i13] == 0) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            aVar.onPermissionsGranted(i12, arrayList);
        }
        if (!arrayList2.isEmpty()) {
            aVar.onPermissionsDenied(i12, arrayList2);
        }
        if (arrayList.isEmpty() || !arrayList2.isEmpty()) {
            return;
        }
        for (Method method : obj.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(AfterPermissionGranted.class) && ((AfterPermissionGranted) method.getAnnotation(AfterPermissionGranted.class)).value() == i12) {
                if (method.getParameterTypes().length > 0) {
                    throw new RuntimeException("Cannot execute non-void method " + method.getName());
                }
                try {
                    if (!method.isAccessible()) {
                        method.setAccessible(true);
                    }
                    method.invoke(obj, new Object[0]);
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
        }
    }

    public static void e(Object obj, String str, int i12, String... strArr) {
        a(obj);
        boolean z12 = false;
        for (String str2 : strArr) {
            z12 = z12 || f(obj, str2);
        }
        if (!z12) {
            b(obj, strArr, i12);
            return;
        }
        new AlertDialog.Builder(obj instanceof Activity ? (Activity) obj : obj instanceof Fragment ? ((Fragment) obj).getActivity() : null).setMessage(str).setCancelable(false).setPositiveButton(R.string.ok, new f61.a(obj, strArr, i12)).create().show();
    }

    public static boolean f(Object obj, String str) {
        if (obj instanceof Activity) {
            return androidx.core.app.b.f((Activity) obj, str);
        }
        if (obj instanceof Fragment) {
            return ((Fragment) obj).shouldShowRequestPermissionRationale(str);
        }
        return false;
    }
}
