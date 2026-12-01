package com.aliexpress.service.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.os.Process;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f39316a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Boolean f39318c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f39317b = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f39319d = new Object();

    public static boolean a(Context context) {
        if (f39318c != null) {
            return f39318c.booleanValue();
        }
        synchronized (f39319d) {
            try {
                if (f39318c != null) {
                    return f39318c.booleanValue();
                }
                String strC = c(context);
                if (strC == null) {
                    return false;
                }
                f39318c = Boolean.valueOf(strC.equals(context.getApplicationInfo().processName));
                return f39318c.booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean b() {
        Looper mainLooper = Looper.getMainLooper();
        return mainLooper != null && mainLooper.getThread() == Thread.currentThread();
    }

    public static String c(Context context) {
        String str;
        if (f39316a != null) {
            return f39316a;
        }
        synchronized (f39317b) {
            if (f39316a != null) {
                return f39316a;
            }
            try {
                int iMyPid = Process.myPid();
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                if (runningAppProcesses != null && runningAppProcesses.size() > 0) {
                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = null;
                            break;
                        }
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next != null && next.pid == iMyPid) {
                            str = next.processName;
                            break;
                        }
                        str = null;
                        break;
                    }
                }
                str = null;
                break;
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            f39316a = str;
            return str;
        }
    }
}
