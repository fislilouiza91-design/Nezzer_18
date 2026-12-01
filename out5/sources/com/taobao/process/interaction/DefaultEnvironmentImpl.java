package com.taobao.process.interaction;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.taobao.process.interaction.api.PREnvironmentService;
import com.taobao.process.interaction.utils.ProcessUtils;
import com.taobao.process.interaction.utils.ReflectUtils;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultEnvironmentImpl implements PREnvironmentService {
    private static String currentProcessName;

    @Override // com.taobao.process.interaction.api.PREnvironmentService
    public String defaultPlatform() {
        return null;
    }

    @Override // com.taobao.process.interaction.api.PREnvironmentService
    public Application getApplicationContext() {
        return BaseEntry.sContext;
    }

    @Override // com.taobao.process.interaction.api.PREnvironmentService
    public int getLpid() {
        try {
            if (ProcessUtils.isMainProcess()) {
                return 0;
            }
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) getApplicationContext().getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    String str = runningAppProcessInfo.processName;
                    if (!TextUtils.isEmpty(str)) {
                        return Integer.valueOf(str.substring(str.length() - 1)).intValue();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override // com.taobao.process.interaction.api.PREnvironmentService
    public String getProcessName() {
        try {
            String str = currentProcessName;
            if (str != null && str.length() > 0) {
                return currentProcessName;
            }
            try {
                currentProcessName = (String) ReflectUtils.invokeMethod(ReflectUtils.invokeMethod("android.app.ActivityThread", "currentActivityThread"), "getProcessName");
            } catch (Throwable unused) {
            }
            if (currentProcessName == null) {
                Application applicationContext = getApplicationContext();
                if (applicationContext == null) {
                    return null;
                }
                int iMyPid = Process.myPid();
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) applicationContext.getSystemService("activity")).getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        currentProcessName = runningAppProcessInfo.processName;
                    }
                }
            }
            return currentProcessName;
        } catch (Exception unused2) {
        }
    }

    @Override // com.taobao.process.interaction.api.PREnvironmentService
    public WeakReference<Activity> getTopActivity() {
        return null;
    }

    @Override // com.taobao.process.interaction.api.PREnvironmentService
    public boolean isForeground(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = context.getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(packageName) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return false;
    }
}
