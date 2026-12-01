package com.taobao.alivfsadapter.utils;

import android.app.Application;
import android.content.Context;
import androidx.annotation.UiThread;
import com.taobao.tao.Globals;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSApplicationUtils {
    private static Application sApplication;

    @UiThread
    public static synchronized Application getApplication() {
        try {
            if (sApplication == null) {
                sApplication = getSystemApp();
            }
            if (sApplication == null) {
                try {
                    sApplication = Globals.getApplication();
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sApplication;
    }

    @UiThread
    private static Application getSystemApp() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            Field declaredField = cls.getDeclaredField("mInitialApplication");
            declaredField.setAccessible(true);
            return (Application) declaredField.get(declaredMethod.invoke(null, new Object[0]));
        } catch (Exception unused) {
            return null;
        }
    }

    @UiThread
    public synchronized Context getApplicationContext() {
        Application application;
        try {
            if (sApplication == null) {
                sApplication = getSystemApp();
            }
            application = sApplication;
        } catch (Throwable th2) {
            throw th2;
        }
        return application == null ? null : application.getApplicationContext();
    }
}
