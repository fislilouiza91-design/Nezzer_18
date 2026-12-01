package com.aidc.immortal;

import android.content.SharedPreferences;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseInitApplication f8381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8382b;

    public m(BaseInitApplication baseInitApplication, boolean z12) {
        this.f8381a = baseInitApplication;
        this.f8382b = z12;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z12;
        char c12;
        BaseInitApplication baseInitApplication = this.f8381a;
        n nVar = new n(baseInitApplication, 0);
        try {
            try {
                z12 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getBoolean("throttled_switch", true);
            } catch (Exception e12) {
                KLog.d("RemoteConfig", "getConfigFromSP fail:", e12, "key", "throttled_switch");
                z12 = true;
            }
        } catch (Throwable th2) {
            KLog.d("RemoteConfig", "[getThrottledSwitchState] error.", th2, new Object[0]);
            z12 = false;
        }
        if (!z12 || !this.f8382b) {
            nVar.run();
            return;
        }
        long j12 = 30;
        try {
            j12 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getLong("throttled_interval", 30L);
            c12 = 1;
        } catch (Exception e13) {
            c12 = 1;
            try {
                KLog.d("RemoteConfig", "getConfigFromSP fail:", e13, "key", "throttled_interval");
            } catch (Throwable th3) {
                th = th3;
                KLog.d("RemoteConfig", "[getThrottledInterval] error.", th, new Object[0]);
                j12 = 0;
            }
        } catch (Throwable th4) {
            th = th4;
            c12 = 1;
            KLog.d("RemoteConfig", "[getThrottledInterval] error.", th, new Object[0]);
            j12 = 0;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long j13 = 3;
        try {
            try {
                j13 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getLong("throttled_count", 3L);
            } catch (Exception e14) {
                Object[] objArr = new Object[2];
                objArr[0] = "key";
                objArr[c12] = "throttled_count";
                KLog.d("RemoteConfig", "getConfigFromSP fail:", e14, objArr);
            }
        } catch (Throwable th5) {
            KLog.d("RemoteConfig", "[getThrottledCount] error.", th5, new Object[0]);
            j13 = 0;
        }
        long millis = timeUnit.toMillis(j12);
        SharedPreferences sharedPreferences = baseInitApplication.getSharedPreferences("ThrottledStartupTask", 4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j14 = sharedPreferences.getLong("window_start_time", 0L);
        int i12 = sharedPreferences.getInt("execution_count", 0);
        long j15 = sharedPreferences.getLong("last_execution_time", 0L);
        if (jCurrentTimeMillis - j14 > millis) {
            j14 = jCurrentTimeMillis;
            i12 = 0;
        }
        if (i12 >= j13) {
            KLog.c("ThrottledStartupTask", androidx.credentials.e.b(j13, "Skip startup tasks. Maximum number of executions has been reached in the current time window"), new Object[0]);
            return;
        }
        KLog.c("ThrottledStartupTask", a50.a.d(new StringBuilder("Perform start-up tasks. The time that has elapsed since the last execution"), (jCurrentTimeMillis - j15) / 1000, " seconds"), new Object[0]);
        nVar.run();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong("last_execution_time", jCurrentTimeMillis);
        editorEdit.putLong("window_start_time", j14);
        editorEdit.putInt("execution_count", i12 + 1);
        editorEdit.apply();
    }
}
