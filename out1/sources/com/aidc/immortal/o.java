package com.aidc.immortal;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6281a = 0;

    public static void a(BaseInitApplication baseInitApplication, boolean z10) {
        boolean z11;
        int i10;
        long jCurrentTimeMillis;
        m mVar = new m(baseInitApplication, z10);
        try {
            try {
                z11 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getBoolean("delay_switch", true);
            } catch (Exception e10) {
                KLog.d("RemoteConfig", "getConfigFromSP fail:", e10, "key", "delay_switch");
                z11 = true;
            }
        } catch (Throwable th2) {
            KLog.d("RemoteConfig", "[getDelaySwitchState] error.", th2, new Object[0]);
            z11 = false;
        }
        if (!z11 || !z10) {
            mVar.run();
            return;
        }
        long j10 = 3600;
        try {
            try {
                j10 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getLong("delay_time", 3600L);
            } catch (Throwable th3) {
                KLog.d("RemoteConfig", "[getDelayTime] error.", th3, new Object[0]);
                j10 = 0;
            }
        } catch (Exception e11) {
            KLog.d("RemoteConfig", "getConfigFromSP fail:", e11, "key", "delay_time");
        }
        long millis = TimeUnit.SECONDS.toMillis(j10);
        SharedPreferences sharedPreferences = baseInitApplication.getSharedPreferences("DelayedStartupTask", 0);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j11 = sharedPreferences.getLong("first_install_time", 0L);
        int i11 = sharedPreferences.getInt("last_known_version", 0);
        boolean z12 = sharedPreferences.getBoolean("task_executed", false);
        try {
            i10 = baseInitApplication.getPackageManager().getPackageInfo(baseInitApplication.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e12) {
            KLog.d("DelayedStartupTask", "Unable to get current version number", e12, new Object[0]);
            i10 = 0;
        }
        try {
            jCurrentTimeMillis = baseInitApplication.getPackageManager().getPackageInfo(baseInitApplication.getPackageName(), 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e13) {
            KLog.d("DelayedStartupTask", "Unable to get package information", e13, new Object[0]);
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        if (j11 == 0 || j11 < jCurrentTimeMillis || i10 > i11) {
            sharedPreferences.edit().putLong("first_install_time", jCurrentTimeMillis2).putInt("last_known_version", i10).putBoolean("task_executed", false).apply();
            KLog.c("DelayedStartupTask", "Detects a new installation or update and resets the task state", new Object[0]);
            j11 = jCurrentTimeMillis2;
            z12 = false;
        }
        if (z12) {
            KLog.c("DelayedStartupTask", "Tasks have been performed previously and are performed immediately", new Object[0]);
            mVar.run();
            return;
        }
        long j12 = jCurrentTimeMillis2 - j11;
        if (j12 > millis) {
            KLog.c("DelayedStartupTask", "Delay time expired, execute startup task", new Object[0]);
            mVar.run();
            sharedPreferences.edit().putBoolean("task_executed", true).apply();
        } else {
            KLog.c("DelayedStartupTask", "Not yet due for implementation, still waiting" + TimeUnit.MILLISECONDS.toMinutes(millis - j12) + " minutes ", new Object[0]);
        }
    }
}
