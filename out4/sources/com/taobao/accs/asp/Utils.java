package com.taobao.accs.asp;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.utils.IPCUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
class Utils {
    private static final String TAG = "Utils";
    private static volatile String sCoreProviderProcess;
    private static volatile String sCurrentProcess;

    public static String getCoreProviderProcess() {
        if (sCoreProviderProcess != null) {
            return sCoreProviderProcess;
        }
        try {
            ComponentName componentName = new ComponentName(ARanger.getContext(), PrefsIPCChannel.CORE_CONTENT_PROVIDER);
            PackageManager packageManager = ARanger.getContext().getPackageManager();
            if (packageManager != null) {
                sCoreProviderProcess = packageManager.getProviderInfo(componentName, 0).processName;
            }
        } catch (Exception e) {
            ALog.e(TAG, "getCoreProviderProcess", e, new Object[0]);
        }
        return sCoreProviderProcess;
    }

    public static String getCurrentProcess() {
        if (sCurrentProcess != null) {
            return sCurrentProcess;
        }
        sCurrentProcess = IPCUtils.getCurrentProcessName();
        return sCurrentProcess;
    }

    public static boolean isCoreProcess() {
        return getCurrentProcess().endsWith(":channel");
    }

    public static boolean isCoreProcessLive() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String coreProviderProcess = getCoreProviderProcess();
        if (TextUtils.isEmpty(coreProviderProcess) || (runningAppProcesses = GlobalClientInfo.getInstance(ARanger.getContext()).getActivityManager().getRunningAppProcesses()) == null) {
            return false;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (it.hasNext()) {
            if (it.next().processName.equals(coreProviderProcess)) {
                return true;
            }
        }
        return false;
    }
}
