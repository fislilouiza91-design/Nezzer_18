package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.google.android.play.core.splitinstall.internal.z0;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z0 f46192a = new z0("SplitInstallHelper");

    public static void a(@NonNull Context context, @NonNull String str) throws UnsatisfiedLinkError {
        synchronized (d0.class) {
            try {
                System.loadLibrary(str);
            } catch (UnsatisfiedLinkError e12) {
                String str2 = context.getApplicationInfo().nativeLibraryDir + MMYYInputEditText.Separator + System.mapLibraryName(str);
                if (!new File(str2).exists()) {
                    throw e12;
                }
                System.load(str2);
            }
        }
    }

    public static void b(@NonNull Context context) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 <= 25 || i12 >= 28) {
            return;
        }
        z0 z0Var = f46192a;
        z0Var.d("Calling dispatchPackageBroadcast", new Object[0]);
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method method = cls.getMethod("currentActivityThread", new Class[0]);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mAppThread");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objInvoke);
            obj.getClass().getMethod("dispatchPackageBroadcast", Integer.TYPE, String[].class).invoke(obj, 3, new String[]{context.getPackageName()});
            z0Var.d("Called dispatchPackageBroadcast", new Object[0]);
        } catch (Exception e12) {
            z0Var.c(e12, "Update app info with dispatchPackageBroadcast failed!", new Object[0]);
        }
    }
}
