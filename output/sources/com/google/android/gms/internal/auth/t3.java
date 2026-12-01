package com.google.android.gms.internal.auth;

import android.app.Application;
import android.content.Context;
import com.taobao.android.tcrash.utils.EnvUtils;
import com.taobao.orange.OConstant;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.spdy.spduLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f43731a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f43732b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f43733c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Context f43734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static AtomicBoolean f43735e;

    public static Context a() {
        if (f43733c) {
            return f43734d;
        }
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
            f43734d = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
        } catch (Throwable th2) {
            spduLog.Tloge("tnetsdk.UtilTool", null, "invoke currentApplication failed:", th2);
            try {
                Class<?> cls2 = Class.forName("android.app.AppGlobals");
                f43734d = (Context) cls2.getMethod("getInitialApplication", new Class[0]).invoke(cls2, new Object[0]);
            } catch (Throwable th3) {
                spduLog.Tloge("tnetsdk.UtilTool", null, "invoke getInitialApplication failed:", th3);
            }
        }
        f43733c = true;
        return f43734d;
    }

    public static String b() {
        String str;
        String str2 = f43732b;
        if (str2 != null) {
            return str2;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, "hw_sc.build.platform.version");
        } catch (Throwable unused) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        f43732b = str;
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
            spduLog.Tloge("tnetsdk.UtilTool", null, "[isABGlobalFeatureOpened]", "featureName", str, "status", bool);
            return bool;
        } catch (Throwable th2) {
            spduLog.Tloge("tnetsdk.UtilTool", null, "[isABGlobalFeatureOpened]", th2);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public static boolean e() {
        ?? Equals;
        if (f43731a == -1) {
            try {
                Class<?> cls = Class.forName("com.huawei.system.BuildEx");
                Equals = "harmony".equals(cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]));
            } catch (Exception unused) {
                Equals = 0;
            }
            f43731a = Equals;
        }
        return f43731a == 1;
    }

    public static boolean f(Context context) {
        if (f43735e == null) {
            f43735e = new AtomicBoolean(false);
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean zBooleanValue = ((Boolean) EnvUtils.class.getDeclaredMethod("checkValidInstrumentation", Context.class).invoke(EnvUtils.class, context)).booleanValue();
                f43735e.set(zBooleanValue);
                spduLog.Tloge("tnetsdk.UtilTool", null, "isValidPathEnv=" + zBooleanValue, OConstant.MEASURE_FILE_COST_TIME, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th2) {
                spduLog.Tloge("tnetsdk.UtilTool", null, "[isValidPathEnv]", th2);
            }
        }
        return f43735e.get();
    }

    public static boolean g(byte b12) {
        return b12 > -65;
    }
}
