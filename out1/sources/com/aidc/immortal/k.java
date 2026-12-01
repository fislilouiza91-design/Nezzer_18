package com.aidc.immortal;

import android.app.ActivityManager;
import android.app.ActivityThread;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f6273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ActivityManager f6274b;

    public static String a() {
        if (TextUtils.isEmpty(f6273a)) {
            if (Build.VERSION.SDK_INT >= 28) {
                f6273a = Application.getProcessName();
            } else {
                f6273a = ActivityThread.currentProcessName();
            }
            if (TextUtils.isEmpty(f6273a)) {
                f6273a = b(Process.myPid());
            }
        }
        return f6273a;
    }

    public static String b(int i10) throws Throwable {
        if (f6274b == null) {
            f6274b = (ActivityManager) ActivityThread.currentActivityThread().getApplication().getSystemService("activity");
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = f6274b.getRunningAppProcesses();
        if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null && runningAppProcessInfo.pid == i10) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/" + i10 + "/cmdline"));
            try {
                String line = bufferedReader2.readLine();
                if (!TextUtils.isEmpty(line)) {
                    line = line.trim();
                }
                try {
                    bufferedReader2.close();
                    return line;
                } catch (IOException e10) {
                    e10.printStackTrace();
                    return line;
                }
            } catch (Exception unused) {
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e11) {
                        e11.printStackTrace();
                    }
                }
                return CodeInputView.EMPTY_TEXT;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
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
