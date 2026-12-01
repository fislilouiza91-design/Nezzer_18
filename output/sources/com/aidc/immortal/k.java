package com.aidc.immortal;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f8377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ActivityManager f8378b;

    public static String a() {
        if (TextUtils.isEmpty(f8377a)) {
            if (Build.VERSION.SDK_INT >= 28) {
                f8377a = Application.getProcessName();
            } else {
                f8377a = ActivityThread.currentProcessName();
            }
            if (TextUtils.isEmpty(f8377a)) {
                f8377a = b(Process.myPid());
            }
        }
        return f8377a;
    }

    public static String b(int i12) throws Throwable {
        if (f8378b == null) {
            f8378b = (ActivityManager) ActivityThread.currentActivityThread().getApplication().getSystemService("activity");
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = f8378b.getRunningAppProcesses();
        if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null && runningAppProcessInfo.pid == i12) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/" + i12 + "/cmdline"));
            try {
                String line = bufferedReader2.readLine();
                if (!TextUtils.isEmpty(line)) {
                    line = line.trim();
                }
                try {
                    bufferedReader2.close();
                    return line;
                } catch (IOException e12) {
                    e12.printStackTrace();
                    return line;
                }
            } catch (Exception unused) {
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                }
                return "";
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void c(BaseInitApplication baseInitApplication, String str) {
        try {
            Intent intent = new Intent();
            intent.setClassName(baseInitApplication.getPackageName(), str);
            if (Build.VERSION.SDK_INT >= 26) {
                baseInitApplication.bindService(intent, new j(baseInitApplication), 1);
            } else {
                baseInitApplication.startService(intent);
            }
        } catch (Throwable th2) {
            KLog.d("k", "start service error", th2, new Object[0]);
        }
    }
}
