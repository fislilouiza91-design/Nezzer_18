package com.ut.mini.module.appstatus;

import android.app.Activity;
import android.os.Bundle;
import com.alibaba.analytics.core.config.i;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import ph.e;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTAppStatusMonitor {
    private static final int SWITCH_BACKGROUND_DELAY = 50;
    private static UTAppStatusMonitor mInstance = new UTAppStatusMonitor();
    private int mActivitiesActive = 0;
    private boolean mIsInForeground = false;
    private ScheduledFuture<?> mApplicationStatusScheduledFuture = null;
    private List<UTAppStatusCallbacks> mAppStatusCallbacksList = new LinkedList();
    private final Object mAppStatusCallbacksLockObj = new Object();
    private int mSwitchBackgroundDelay = 50;

    public class NotInForegroundRunnable implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            synchronized (UTAppStatusMonitor.this.mAppStatusCallbacksLockObj) {
                for (int i12 = 0; i12 < UTAppStatusMonitor.this.mAppStatusCallbacksList.size(); i12++) {
                    try {
                        UTAppStatusCallbacks uTAppStatusCallbacks = (UTAppStatusCallbacks) UTAppStatusMonitor.this.mAppStatusCallbacksList.get(i12);
                        if (uTAppStatusCallbacks instanceof UTAppStatusDelayCallbacks) {
                            ((UTAppStatusDelayCallbacks) uTAppStatusCallbacks).onSwitchBackgroundDelay();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        private NotInForegroundRunnable() {
        }
    }

    private UTAppStatusMonitor() {
        i.c().e(new i.b() { // from class: com.ut.mini.module.appstatus.UTAppStatusMonitor.1
            @Override // com.alibaba.analytics.core.config.i.b
            public String getKey() {
                return "switch_background_delay";
            }

            @Override // com.alibaba.analytics.core.config.i.b
            public void onChange(String str) {
                int i12;
                try {
                    i12 = Integer.parseInt(str);
                } catch (Exception unused) {
                    i12 = 50;
                }
                if (i12 < 0 || i12 > 500) {
                    UTAppStatusMonitor.this.mSwitchBackgroundDelay = 50;
                } else {
                    UTAppStatusMonitor.this.mSwitchBackgroundDelay = i12;
                }
                e.f("", "SwitchBackgroundDelay", Integer.valueOf(UTAppStatusMonitor.this.mSwitchBackgroundDelay));
            }
        });
    }

    private synchronized void clearApplicationStatusCheckExistingTimer() {
        ScheduledFuture<?> scheduledFuture = this.mApplicationStatusScheduledFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    public static UTAppStatusMonitor getInstance() {
        return mInstance;
    }

    public boolean isInForeground() {
        return this.mIsInForeground;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        synchronized (this.mAppStatusCallbacksLockObj) {
            for (int i12 = 0; i12 < this.mAppStatusCallbacksList.size(); i12++) {
                try {
                    this.mAppStatusCallbacksList.get(i12).onActivityCreated(activity, bundle);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void onActivityDestroyed(Activity activity) {
        synchronized (this.mAppStatusCallbacksLockObj) {
            for (int i12 = 0; i12 < this.mAppStatusCallbacksList.size(); i12++) {
                try {
                    this.mAppStatusCallbacksList.get(i12).onActivityDestroyed(activity);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void onActivityPaused(Activity activity) {
        synchronized (this.mAppStatusCallbacksLockObj) {
            for (int i12 = 0; i12 < this.mAppStatusCallbacksList.size(); i12++) {
                try {
                    this.mAppStatusCallbacksList.get(i12).onActivityPaused(activity);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void onActivityResumed(Activity activity) {
        synchronized (this.mAppStatusCallbacksLockObj) {
            for (int i12 = 0; i12 < this.mAppStatusCallbacksList.size(); i12++) {
                try {
                    this.mAppStatusCallbacksList.get(i12).onActivityResumed(activity);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        synchronized (this.mAppStatusCallbacksLockObj) {
            for (int i12 = 0; i12 < this.mAppStatusCallbacksList.size(); i12++) {
                try {
                    this.mAppStatusCallbacksList.get(i12).onActivitySaveInstanceState(activity, bundle);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void onActivityStarted(Activity activity) {
        clearApplicationStatusCheckExistingTimer();
        this.mActivitiesActive++;
        if (this.mIsInForeground) {
            return;
        }
        e.f("UTAppStatusMonitor", "onSwitchForeground");
        synchronized (this.mAppStatusCallbacksLockObj) {
            for (int i12 = 0; i12 < this.mAppStatusCallbacksList.size(); i12++) {
                try {
                    this.mAppStatusCallbacksList.get(i12).onSwitchForeground();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.mIsInForeground = true;
        }
    }

    public void onActivityStopped(Activity activity) {
        int i12 = this.mActivitiesActive - 1;
        this.mActivitiesActive = i12;
        if (i12 == 0) {
            e.f("UTAppStatusMonitor", "onSwitchBackground");
            synchronized (this.mAppStatusCallbacksLockObj) {
                for (int i13 = 0; i13 < this.mAppStatusCallbacksList.size(); i13++) {
                    try {
                        this.mAppStatusCallbacksList.get(i13).onSwitchBackground();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.mIsInForeground = false;
            }
            clearApplicationStatusCheckExistingTimer();
            o oVarB = o.b();
            NotInForegroundRunnable notInForegroundRunnable = new NotInForegroundRunnable();
            long j12 = this.mSwitchBackgroundDelay;
            oVarB.getClass();
            this.mApplicationStatusScheduledFuture = o.c(null, notInForegroundRunnable, j12);
        }
    }

    public void registerAppStatusCallbacks(UTAppStatusCallbacks uTAppStatusCallbacks) {
        if (uTAppStatusCallbacks != null) {
            synchronized (this.mAppStatusCallbacksLockObj) {
                this.mAppStatusCallbacksList.add(uTAppStatusCallbacks);
            }
        }
    }

    public void unregisterAppStatusCallbacks(UTAppStatusCallbacks uTAppStatusCallbacks) {
        if (uTAppStatusCallbacks != null) {
            synchronized (this.mAppStatusCallbacksLockObj) {
                this.mAppStatusCallbacksList.remove(uTAppStatusCallbacks);
            }
        }
    }
}
