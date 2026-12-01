package com.taobao.android.tcrash;

import android.app.Application;
import com.taobao.android.tcrash.monitor.ApplicationExitManager;
import com.taobao.android.tcrash.monitor.MonitorLauncher;
import com.taobao.android.tcrash.monitor.TCrashMonitor;
import com.taobao.android.tcrash.utils.RuntimeUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TCrashIdleLauncher {
    public static void init(Application application, HashMap<String, Object> map) {
        TCrashOrange.create().init(application);
        MonitorLauncher.create().launch();
        ApplicationExitManager.Data lastExitInfo = new ApplicationExitManager(application, RuntimeUtils.processName(application)).getLastExitInfo();
        if (lastExitInfo != null) {
            TCrashMonitor.instance().commit("LastCrash", lastExitInfo.reason, lastExitInfo.content);
        }
    }
}
