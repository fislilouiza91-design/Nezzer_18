package com.taobao.monitor.impl.util;

import android.app.ActivityManager;
import android.os.Process;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProcessUtils {
    private ProcessUtils() {
    }

    public static long getProcessStartSystemTime() {
        File file = new File("/proc/" + Process.myPid() + "/comm");
        if (file.exists()) {
            return file.lastModified();
        }
        return -1L;
    }

    public static boolean isChannelExist() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            String str = Global.instance().context().getPackageName() + ":channel";
            ActivityManager activityManager = (ActivityManager) Global.instance().context().getSystemService("activity");
            if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo != null && str.equals(runningAppProcessInfo.processName)) {
                    return true;
                }
            }
        } catch (Throwable th2) {
            DataLoggerUtils.log("ProcessUtils", th2);
        }
        return false;
    }
}
