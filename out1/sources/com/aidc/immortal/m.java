package com.aidc.immortal;

import android.content.SharedPreferences;
import com.aliexpress.module.launcher.BaseInitApplication;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseInitApplication f6277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6278b;

    public m(BaseInitApplication baseInitApplication, boolean z10) {
        this.f6277a = baseInitApplication;
        this.f6278b = z10;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        char c10;
        BaseInitApplication baseInitApplication = this.f6277a;
        n nVar = new n(baseInitApplication, 0);
        try {
            try {
                z10 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getBoolean("throttled_switch", true);
            } catch (Exception e10) {
                KLog.d("RemoteConfig", "getConfigFromSP fail:", e10, "key", "throttled_switch");
                z10 = true;
            }
        } catch (Throwable th2) {
            KLog.d("RemoteConfig", "[getThrottledSwitchState] error.", th2, new Object[0]);
            z10 = false;
        }
        if (!z10 || !this.f6278b) {
            nVar.run();
            return;
        }
        long j10 = 30;
        try {
            j10 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getLong("throttled_interval", 30L);
            c10 = 1;
        } catch (Exception e11) {
            c10 = 1;
            try {
                KLog.d("RemoteConfig", "getConfigFromSP fail:", e11, "key", "throttled_interval");
            } catch (Throwable th3) {
                th = th3;
                KLog.d("RemoteConfig", "[getThrottledInterval] error.", th, new Object[0]);
                j10 = 0;
            }
        } catch (Throwable th4) {
            th = th4;
            c10 = 1;
            KLog.d("RemoteConfig", "[getThrottledInterval] error.", th, new Object[0]);
            j10 = 0;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long j11 = 3;
        try {
            try {
                j11 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getLong("throttled_count", 3L);
            } catch (Exception e12) {
                Object[] objArr = new Object[2];
                objArr[0] = "key";
                objArr[c10] = "throttled_count";
                KLog.d("RemoteConfig", "getConfigFromSP fail:", e12, objArr);
            }
        } catch (Throwable th5) {
            KLog.d("RemoteConfig", "[getThrottledCount] error.", th5, new Object[0]);
            j11 = 0;
        }
        long millis = timeUnit.toMillis(j10);
        SharedPreferences sharedPreferences = baseInitApplication.getSharedPreferences("ThrottledStartupTask", 4);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j12 = sharedPreferences.getLong("window_start_time", 0L);
        int i10 = sharedPreferences.getInt("execution_count", 0);
        long j13 = sharedPreferences.getLong("last_execution_time", 0L);
        if (jCurrentTimeMillis - j12 > millis) {
            j12 = jCurrentTimeMillis;
            i10 = 0;
        }
        if (i10 >= j11) {
            KLog.c("ThrottledStartupTask", androidx.credentials.e.b(j11, "Skip startup tasks. Maximum number of executions has been reached in the current time window"), new Object[0]);
            return;
        }
        KLog.c("ThrottledStartupTask", a50.a.d(new StringBuilder("Perform start-up tasks. The time that has elapsed since the last execution"), (jCurrentTimeMillis - j13) / 1000, " seconds"), new Object[0]);
        nVar.run();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong("last_execution_time", jCurrentTimeMillis);
        editorEdit.putLong("window_start_time", j12);
        editorEdit.putInt("execution_count", i10 + 1);
        editorEdit.apply();
    }
}
