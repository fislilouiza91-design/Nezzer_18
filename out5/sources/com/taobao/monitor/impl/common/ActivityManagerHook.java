package com.taobao.monitor.impl.common;

import android.app.ActivityManager;
import android.os.Build;
import com.taobao.monitor.impl.util.FieldUtils;
import com.taobao.monitor.logger.Logger;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.List;
import java.util.Observer;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ActivityManagerHook {
    private static final String TAG = "ActivityManagerHook";

    public static void start(List<Observer> list) {
        try {
            Object objectFromField = Build.VERSION.SDK_INT >= 26 ? FieldUtils.getObjectFromField(null, ActivityManager.class.getDeclaredField("IActivityManagerSingleton")) : FieldUtils.getObjectFromField(null, Class.forName("android.app.ActivityManagerNative").getDeclaredField("gDefault"));
            Class<?> cls = Class.forName("android.util.Singleton");
            try {
                Method declaredMethod = cls.getDeclaredMethod(MtopConnection.REQ_MODE_GET, new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(objectFromField, new Object[0]);
            } catch (Exception unused) {
            }
            Field declaredField = cls.getDeclaredField("mInstance");
            Object objectFromField2 = FieldUtils.getObjectFromField(objectFromField, declaredField);
            if (objectFromField2 == null) {
                return;
            }
            Class<?> cls2 = Class.forName("android.app.IActivityManager");
            ActivityManagerProxy activityManagerProxy = new ActivityManagerProxy(objectFromField2);
            Iterator<Observer> it = list.iterator();
            while (it.hasNext()) {
                activityManagerProxy.addObserver(it.next());
            }
            FieldUtils.setFieldToObject(objectFromField, declaredField, objectFromField2, Proxy.newProxyInstance(ActivityManagerHook.class.getClassLoader(), new Class[]{cls2}, activityManagerProxy));
            Logger.d(TAG, "Hook IActivityManager success");
        } catch (Exception unused2) {
            Logger.d(TAG, "Hook IActivityManager failed");
        }
    }
}
