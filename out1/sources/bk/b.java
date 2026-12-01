package bk;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.g0;
import com.alibaba.global.payment.sdk.permission.AfterPermissionGranted;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.global.payment.result.AEPaymentResultFragment2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public interface a extends androidx.core.app.b.g {
        void onPermissionsDenied(int i10, List<String> list);

        void onPermissionsGranted(int i10, List<String> list);
    }

    public static void a(AEPaymentResultFragment2 aEPaymentResultFragment2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1463300267")) {
            iSurgeon.surgeon$dispatch("1463300267", new Object[]{aEPaymentResultFragment2});
        } else {
            if (!g0.b(aEPaymentResultFragment2)) {
                throw new IllegalArgumentException("Caller must be an Activity or a Fragment.");
            }
            if (!g0.b(aEPaymentResultFragment2)) {
                throw new IllegalArgumentException("Caller must implement PermissionCallbacks.");
            }
        }
    }

    public static void b(AEPaymentResultFragment2 aEPaymentResultFragment2, String[] strArr, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1382576753")) {
            iSurgeon.surgeon$dispatch("1382576753", new Object[]{aEPaymentResultFragment2, strArr, Integer.valueOf(i10)});
            return;
        }
        a(aEPaymentResultFragment2);
        if (g0.b(aEPaymentResultFragment2)) {
            try {
                aEPaymentResultFragment2.requestPermissions(strArr, i10);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean c(Context context, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1431151830")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1431151830", new Object[]{context, strArr})).booleanValue();
        }
        if (Build.VERSION.SDK_INT >= 23) {
            for (String str : strArr) {
                if (ContextCompat.a(context, str) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void d(int i10, String[] strArr, int[] iArr, AEPaymentResultFragment2 aEPaymentResultFragment2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1684412974")) {
            iSurgeon.surgeon$dispatch("1684412974", new Object[]{Integer.valueOf(i10), strArr, iArr, aEPaymentResultFragment2});
            return;
        }
        a(aEPaymentResultFragment2);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            String str = strArr[i11];
            if (iArr[i11] == 0) {
                arrayList.add(str);
            } else {
                arrayList2.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            aEPaymentResultFragment2.onPermissionsGranted(i10, arrayList);
        }
        if (!arrayList2.isEmpty()) {
            aEPaymentResultFragment2.onPermissionsDenied(i10, arrayList2);
        }
        if (arrayList.isEmpty() || !arrayList2.isEmpty()) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-192446565")) {
            iSurgeon2.surgeon$dispatch("-192446565", new Object[]{aEPaymentResultFragment2, Integer.valueOf(i10)});
            return;
        }
        for (Method method : AEPaymentResultFragment2.class.getDeclaredMethods()) {
            if (method.isAnnotationPresent(AfterPermissionGranted.class) && ((AfterPermissionGranted) method.getAnnotation(AfterPermissionGranted.class)).value() == i10) {
                if (method.getParameterTypes().length > 0) {
                    throw new RuntimeException("Cannot execute non-void method " + method.getName());
                }
                try {
                    if (!method.isAccessible()) {
                        method.setAccessible(true);
                    }
                    method.invoke(aEPaymentResultFragment2, new Object[0]);
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
        }
    }

    public static void e(AEPaymentResultFragment2 aEPaymentResultFragment2, String str, int i10, String... strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1592360090")) {
            iSurgeon.surgeon$dispatch("-1592360090", new Object[]{aEPaymentResultFragment2, str, Integer.valueOf(i10), strArr});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1518735686")) {
            iSurgeon2.surgeon$dispatch("1518735686", new Object[]{aEPaymentResultFragment2, str, 2131890128, 2131890129, Integer.valueOf(i10), strArr});
            return;
        }
        a(aEPaymentResultFragment2);
        boolean z10 = false;
        for (String str2 : strArr) {
            z10 = z10 || f(aEPaymentResultFragment2, str2);
        }
        if (!z10) {
            b(aEPaymentResultFragment2, strArr, i10);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        new AlertDialog.Builder(InstrumentAPI.support(iSurgeon3, "1617170208") ? (Activity) iSurgeon3.surgeon$dispatch("1617170208", new Object[]{aEPaymentResultFragment2}) : g0.b(aEPaymentResultFragment2) ? aEPaymentResultFragment2.getActivity() : null).setMessage(str).setCancelable(false).setPositiveButton(2131890128, new bk.a(aEPaymentResultFragment2, strArr, i10)).create().show();
    }

    public static boolean f(AEPaymentResultFragment2 aEPaymentResultFragment2, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2116471258")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2116471258", new Object[]{aEPaymentResultFragment2, str})).booleanValue();
        }
        if (g0.b(aEPaymentResultFragment2)) {
            return aEPaymentResultFragment2.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }
}
