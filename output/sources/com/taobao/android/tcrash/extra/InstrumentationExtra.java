package com.taobao.android.tcrash.extra;

import androidx.annotation.Nullable;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import com.taobao.android.tcrash.utils.ObjectInvoker;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class InstrumentationExtra implements JvmUncaughtCrashListener {
    public static Object getCurrentActivityThread() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new Class[0]);
        declaredMethod.setAccessible(true);
        return declaredMethod.invoke(null, new Object[0]);
    }

    @Override // com.taobao.android.tcrash.JvmUncaughtCrashListener
    @Nullable
    public Map<String, Object> onJvmUncaughtCrash(Thread thread, Throwable th2) {
        try {
            Object object = ObjectInvoker.wrap(getCurrentActivityThread()).get("mInstrumentation").toObject();
            HashMap map = new HashMap();
            map.put("instrumentation", object.getClass().getName());
            return map;
        } catch (Throwable unused) {
            return null;
        }
    }
}
