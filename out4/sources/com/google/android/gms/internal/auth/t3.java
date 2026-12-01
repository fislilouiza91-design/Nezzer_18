package com.google.android.gms.internal.auth;

import android.app.Application;
import android.content.Context;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.android.abilitykit.ability.storage.LocalStorageAbility;
import com.taobao.android.tcrash.utils.EnvUtils;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.spdy.spduLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t3 {
    public static int a = -1;
    public static String b = null;
    public static boolean c = false;
    public static Context d;
    public static AtomicBoolean e;

    public static Context a() {
        if (c) {
            return d;
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
            d = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
        } catch (Throwable th) {
            spduLog.Tloge("tnetsdk.UtilTool", (String) null, "invoke currentApplication failed:", new Object[]{th});
            try {
                Class<?> cls2 = Class.forName("android.app.AppGlobals");
                d = (Context) cls2.getMethod("getInitialApplication", new Class[0]).invoke(cls2, new Object[0]);
            } catch (Throwable th2) {
                spduLog.Tloge("tnetsdk.UtilTool", (String) null, "invoke getInitialApplication failed:", new Object[]{th2});
            }
        }
        c = true;
        return d;
    }

    public static String b() {
        String str;
        String str2 = b;
        if (str2 != null) {
            return str2;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getDeclaredMethod(LocalStorageAbility.API_GET, String.class).invoke(cls, "hw_sc.build.platform.version");
        } catch (Throwable unused) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        b = str;
        return str;
    }

    public static String c() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Boolean d(Context context, String str) {
        try {
            Class<?> cls = Class.forName("com.taobao.android.ab.api.ABGlobal");
            Boolean bool = (Boolean) cls.getDeclaredMethod("isFeatureOpened", Context.class, String.class).invoke(cls, context, str);
            bool.getClass();
            spduLog.Tloge("tnetsdk.UtilTool", (String) null, "[isABGlobalFeatureOpened]", new Object[]{"featureName", str, CommonConstant.KEY_STATUS, bool});
            return bool;
        } catch (Throwable th) {
            spduLog.Tloge("tnetsdk.UtilTool", (String) null, "[isABGlobalFeatureOpened]", new Object[]{th});
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public static boolean e() {
        ?? Equals;
        if (a == -1) {
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                Equals = "harmony".equals(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]));
            } catch (Exception unused) {
                Equals = 0;
            }
            a = Equals;
        }
        return a == 1;
    }

    public static boolean f(Context context) {
        if (e == null) {
            e = new AtomicBoolean(false);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean zBooleanValue = ((Boolean) EnvUtils.class.getDeclaredMethod("checkValidInstrumentation", Context.class).invoke(EnvUtils.class, context)).booleanValue();
                e.set(zBooleanValue);
                spduLog.Tloge("tnetsdk.UtilTool", (String) null, "isValidPathEnv=" + zBooleanValue, new Object[]{"cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)});
            } catch (Throwable th) {
                spduLog.Tloge("tnetsdk.UtilTool", (String) null, "[isValidPathEnv]", new Object[]{th});
            }
        }
        return e.get();
    }

    public static boolean g(byte b2) {
        return b2 > -65;
    }
}
