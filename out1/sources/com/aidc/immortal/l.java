package com.aidc.immortal;

import android.app.NotificationManager;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.taobao.orange.OrangeConfig;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseInitApplication f6275a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            BaseInitApplication baseInitApplication = l.this.f6275a;
            try {
                if (j61.a.b().k()) {
                    t6.c cVarB = t6.c.b();
                    long j10 = 60;
                    try {
                        try {
                            j10 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getLong("sync_interval", 60L);
                        } catch (Exception e10) {
                            KLog.d("RemoteConfig", "getConfigFromSP fail:", e10, "key", "sync_interval");
                        }
                    } catch (Throwable th2) {
                        KLog.d("RemoteConfig", "[getSyncInterval] error.", th2, new Object[0]);
                        j10 = 0;
                    }
                    try {
                        try {
                            z10 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getBoolean("sync_start_switch", false);
                        } catch (Exception e11) {
                            KLog.d("RemoteConfig", "getConfigFromSP fail:", e11, "key", "sync_start_switch");
                            z10 = false;
                            cVarB.c(baseInitApplication, j10, z10);
                        }
                    } catch (Throwable th3) {
                        KLog.d("RemoteConfig", "[getSyncStartSwitchState] error.", th3, new Object[0]);
                        z10 = false;
                    }
                    cVarB.c(baseInitApplication, j10, z10);
                }
            } catch (Exception e12) {
                KLog.e("o", e12.getMessage(), new Object[0]);
            }
        }
    }

    public l(BaseInitApplication baseInitApplication) {
        this.f6275a = baseInitApplication;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zB;
        boolean zB2;
        boolean zB3;
        boolean zB4;
        int i10;
        boolean zB5;
        boolean zB6;
        boolean z10;
        boolean zB7;
        boolean z11;
        boolean zB8;
        BaseInitApplication baseInitApplication = this.f6275a;
        try {
            q.a.f6283a.f6282a = baseInitApplication;
            OrangeConfig.getInstance().registerListener(new String[]{BaseMonitor.MODULE}, new p(), true);
            b.a(baseInitApplication);
            boolean zContains = k.a().contains(":channel");
            if (zContains) {
                try {
                    zB = q.b(baseInitApplication, "monitor_switch", true);
                } catch (Throwable th2) {
                    KLog.d("RemoteConfig", "[getMonitorSwitchState] error.", th2, new Object[0]);
                    zB = false;
                }
                if (zB) {
                    k.c(baseInitApplication, DaemonService.class.getName());
                    k.c(baseInitApplication, ProcessStateService.class.getName());
                }
            }
            try {
                zB2 = q.b(baseInitApplication, "sync_switch", false);
            } catch (Throwable th3) {
                KLog.d("RemoteConfig", "[getSyncSwitchState] error.", th3, new Object[0]);
                zB2 = false;
            }
            boolean z12 = zB2 && zContains;
            try {
                zB3 = q.b(baseInitApplication, "work_switch", false);
            } catch (Throwable th4) {
                KLog.d("RemoteConfig", "[getWorkSwitchState] error.", th4, new Object[0]);
                zB3 = false;
            }
            boolean z13 = zB3 && zContains && !t.b(baseInitApplication);
            if (!((NotificationManager) baseInitApplication.getSystemService("notification")).areNotificationsEnabled()) {
                try {
                    z10 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getBoolean("notification_switch", true);
                } catch (Exception e10) {
                    try {
                        KLog.d("RemoteConfig", "getConfigFromSP fail:", e10, "key", "notification_switch");
                        z10 = true;
                    } catch (Throwable th5) {
                        th = th5;
                        KLog.d("RemoteConfig", "[getNotificationSwitchState] error.", th, new Object[0]);
                        z10 = false;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    KLog.d("RemoteConfig", "[getNotificationSwitchState] error.", th, new Object[0]);
                    z10 = false;
                }
                if (z10) {
                    if (z12) {
                        t6.c.b().a(baseInitApplication);
                    }
                    try {
                        zB7 = q.b(baseInitApplication, "cancel_all_switch", false);
                    } catch (Throwable th7) {
                        KLog.d("RemoteConfig", "[getCancelAllSwitchState] error.", th7, new Object[0]);
                        zB7 = false;
                    }
                    if (zB7) {
                        u6.b.a.f16416a.getClass();
                        u6.b.a(baseInitApplication, true);
                    }
                    if (z13) {
                        try {
                            zB8 = q.b(baseInitApplication, "cancel_switch", true);
                            z11 = false;
                        } catch (Throwable th8) {
                            z11 = false;
                            KLog.d("RemoteConfig", "[getCancelSwitchState] error.", th8, new Object[0]);
                            zB8 = false;
                        }
                        if (zB8) {
                            u6.b.a.f16416a.getClass();
                            u6.b.a(baseInitApplication, z11);
                            return;
                        }
                        return;
                    }
                    return;
                }
                KLog.d("o", "init error", th, new Object[0]);
            }
            try {
                zB4 = q.b(baseInitApplication, "global_switch", false);
            } catch (Throwable th9) {
                KLog.d("RemoteConfig", "[getGlobalSwitchState] error.", th9, new Object[0]);
                zB4 = false;
            }
            if (zB4) {
                o.a(baseInitApplication, zContains);
            }
            if (z13) {
                u6.b bVar = u6.b.a.f16416a;
                long j10 = 30;
                try {
                    try {
                        j10 = baseInitApplication.getSharedPreferences(BaseMonitor.MODULE, 4).getLong("work_interval", 30L);
                    } catch (Exception e11) {
                        KLog.d("RemoteConfig", "getConfigFromSP fail:", e11, "key", "work_interval");
                    }
                } catch (Throwable th10) {
                    KLog.d("RemoteConfig", "[getWorkInterval] error.", th10, new Object[0]);
                    j10 = 0;
                }
                bVar.getClass();
                u6.b.c(baseInitApplication, j10);
            } else if (zContains) {
                try {
                    zB5 = q.b(baseInitApplication, "cancel_switch", true);
                    i10 = 0;
                } catch (Throwable th11) {
                    i10 = 0;
                    KLog.d("RemoteConfig", "[getCancelSwitchState] error.", th11, new Object[0]);
                    zB5 = false;
                }
                if (zB5) {
                    try {
                        zB6 = q.b(baseInitApplication, "cancel_all_switch", i10);
                    } catch (Throwable th12) {
                        KLog.d("RemoteConfig", "[getCancelAllSwitchState] error.", th12, new Object[i10]);
                        zB6 = false;
                    }
                    if (zB6) {
                        u6.b.a.f16416a.getClass();
                        u6.b.a(baseInitApplication, true);
                    }
                    u6.b bVar2 = u6.b.a.f16416a;
                    boolean zB9 = t.b(baseInitApplication);
                    bVar2.getClass();
                    u6.b.a(baseInitApplication, zB9);
                }
            }
            if (z12) {
                i.b(new a(), 15L, TimeUnit.SECONDS);
            } else if (zContains) {
                t6.c.b().a(baseInitApplication);
            }
        } catch (Throwable th13) {
            KLog.d("o", "init error", th13, new Object[0]);
        }
    }
}
