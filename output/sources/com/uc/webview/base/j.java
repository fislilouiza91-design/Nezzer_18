package com.uc.webview.base;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f49196a;

    static {
        String strA;
        if (Build.VERSION.SDK_INT >= 28) {
            strA = i.a();
        } else {
            try {
                try {
                    strA = (String) Class.forName("android.app.ActivityThread").getMethod("currentProcessName", null).invoke(null, null);
                } catch (Throwable unused) {
                    Class<?> cls = Class.forName("android.app.ActivityThread");
                    strA = (String) cls.getMethod("getProcessName", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
                }
            } catch (Throwable unused2) {
                Context context = EnvInfo.getContext();
                if (context != null) {
                    int iMyPid = Process.myPid();
                    for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                        if (runningAppProcessInfo.pid == iMyPid) {
                            strA = runningAppProcessInfo.processName;
                        }
                    }
                    strA = "";
                } else {
                    strA = "";
                }
            }
        }
        f49196a = strA;
    }
}
