package com.taobao.analysis.v3;

import android.content.Context;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FalcoGlobal {
    private static volatile Context context;

    public static Context retrieveContext() {
        if (context != null) {
            return context;
        }
        synchronized (FalcoGlobal.class) {
            if (context != null) {
                return context;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                context = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return context;
        }
    }

    public static void setContext(Context context2) {
        context = context2;
    }
}
