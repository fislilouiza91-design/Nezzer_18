package com.aidc.immortal;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8385a = 0;

    public static void a(BaseInitApplication baseInitApplication, boolean z12) {
        boolean z13;
        int i12;
        long jCurrentTimeMillis;
        m mVar = new m(baseInitApplication, z12);
        try {
            try {
                z13 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getBoolean("delay_switch", true);
            } catch (Exception e12) {
                KLog.d("RemoteConfig", "getConfigFromSP fail:", e12, "key", "delay_switch");
                z13 = true;
            }
        } catch (Throwable th2) {
            KLog.d("RemoteConfig", "[getDelaySwitchState] error.", th2, new Object[0]);
            z13 = false;
        }
        if (!z13 || !z12) {
            mVar.run();
            return;
        }
        long j12 = 3600;
        try {
            try {
                j12 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getLong("delay_time", 3600L);
            } catch (Throwable th3) {
                KLog.d("RemoteConfig", "[getDelayTime] error.", th3, new Object[0]);
                j12 = 0;
            }
        } catch (Exception e13) {
            KLog.d("RemoteConfig", "getConfigFromSP fail:", e13, "key", "delay_time");
        }
        long millis = TimeUnit.SECONDS.toMillis(j12);
        SharedPreferences sharedPreferences = baseInitApplication.getSharedPreferences("DelayedStartupTask", 0);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j13 = sharedPreferences.getLong("first_install_time", 0L);
        int i13 = sharedPreferences.getInt("last_known_version", 0);
        boolean z14 = sharedPreferences.getBoolean("task_executed", false);
        try {
            i12 = baseInitApplication.getPackageManager().getPackageInfo(baseInitApplication.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e14) {
            KLog.d("DelayedStartupTask", "Unable to get current version number", e14, new Object[0]);
            i12 = 0;
        }
        try {
            jCurrentTimeMillis = baseInitApplication.getPackageManager().getPackageInfo(baseInitApplication.getPackageName(), 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e15) {
            KLog.d("DelayedStartupTask", "Unable to get package information", e15, new Object[0]);
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (j13 == 0 || j13 < jCurrentTimeMillis || i12 > i13) {
            sharedPreferences.edit().putLong("first_install_time", jCurrentTimeMillis2).putInt("last_known_version", i12).putBoolean("task_executed", false).apply();
            KLog.c("DelayedStartupTask", "Detects a new installation or update and resets the task state", new Object[0]);
            j13 = jCurrentTimeMillis2;
            z14 = false;
        }
        if (z14) {
            KLog.c("DelayedStartupTask", "Tasks have been performed previously and are performed immediately", new Object[0]);
            mVar.run();
            return;
        }
        long j14 = jCurrentTimeMillis2 - j13;
        if (j14 > millis) {
            KLog.c("DelayedStartupTask", "Delay time expired, execute startup task", new Object[0]);
            mVar.run();
            sharedPreferences.edit().putBoolean("task_executed", true).apply();
        } else {
            KLog.c("DelayedStartupTask", "Not yet due for implementation, still waiting" + TimeUnit.MILLISECONDS.toMinutes(millis - j14) + " minutes ", new Object[0]);
        }
    }
}
