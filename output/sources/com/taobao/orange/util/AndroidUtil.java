package com.taobao.orange.util;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.text.TextUtils;
import com.taobao.orange.GlobalOrange;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AndroidUtil {
    private static final String AE_CHANNEL_PROCESS_NAME = "com.alibaba.aliexpresshd:channel";
    private static final String TAG = "AndroidUtil";
    private static final String TAOBAO_CHANNEL_PROCESS_NAME = "com.taobao.taobao:channel";
    private static final String TAOBAO_PACKAGE_NAME = "com.taobao.taobao";
    private static final String TMALL_PACKAGE_NAME = "com.tmall.wireless";
    public static String currentProcess = "";
    private static String mainProcess = "";

    private static String getProcessName(Context context, int i12) {
        String str = "";
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            try {
                if (runningAppProcessInfo.pid == i12) {
                    str = runningAppProcessInfo.processName;
                }
                if (mainProcess.equals(runningAppProcessInfo.processName)) {
                    GlobalOrange.isMainProcessAlive = true;
                    OLog.e(TAG, "getProcessName: " + GlobalOrange.isMainProcessAlive, new Object[0]);
                }
                if (AE_CHANNEL_PROCESS_NAME.equals(runningAppProcessInfo.processName)) {
                    GlobalOrange.isChannelProcessAlive = true;
                }
            } catch (Exception unused) {
            }
        }
        return str;
    }

    public static boolean isMainProcess(Context context) {
        if (context == null) {
            return true;
        }
        try {
            if (TextUtils.isEmpty(mainProcess)) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
                mainProcess = str;
                OLog.d(TAG, "isMainProcess", "mainProcessName", str);
            }
            if (TextUtils.isEmpty(currentProcess)) {
                String processName = getProcessName(context, Process.myPid());
                currentProcess = processName;
                OLog.d(TAG, "isMainProcess", "currentProcessName", processName);
            }
            if (!TextUtils.isEmpty(mainProcess) && !TextUtils.isEmpty(currentProcess)) {
                return mainProcess.equalsIgnoreCase(currentProcess);
            }
        } catch (Throwable th2) {
            OLog.e(TAG, "isMainProcess", th2, new Object[0]);
        }
        return true;
    }

    public static boolean isNetworkConnected(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isAvailable();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isTaobaoChannelProcess(Context context) {
        return isTaobaoChannelProcess(context, false);
    }

    public static boolean isTaobaoPackage(Context context) {
        if (context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        return "com.taobao.taobao".equals(packageName) || TMALL_PACKAGE_NAME.equals(packageName);
    }

    public static void setCurrentProcessName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        currentProcess = str;
    }

    public static void setThreadPriority() {
        try {
            Process.setThreadPriority(2);
        } catch (Throwable th2) {
            OLog.e(TAG, "setThreadPriority", th2, new Object[0]);
        }
    }

    public static boolean isTaobaoChannelProcess(Context context, boolean z12) {
        try {
            if (TextUtils.isEmpty(mainProcess) || z12) {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.processName;
                mainProcess = str;
                OLog.e(TAG, "isMainProcess", "mainProcessName", str);
            }
            if (TextUtils.isEmpty(currentProcess) || z12) {
                currentProcess = getProcessName(context, Process.myPid());
                OLog.e(TAG, "currentProcess:" + currentProcess, new Object[0]);
            }
        } catch (Throwable th2) {
            OLog.e(TAG, "isTaobaoChannelProcess", th2.toString());
        }
        return AE_CHANNEL_PROCESS_NAME.equals(currentProcess);
    }
}
