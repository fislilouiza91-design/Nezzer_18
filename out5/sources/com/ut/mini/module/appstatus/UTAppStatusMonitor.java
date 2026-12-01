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
                for (int i = 0; i < UTAppStatusMonitor.this.mAppStatusCallbacksList.size(); i++) {
                    try {
                        UTAppStatusCallbacks uTAppStatusCallbacks = (UTAppStatusCallbacks) UTAppStatusMonitor.this.mAppStatusCallbacksList.get(i);
                        if (uTAppStatusCallbacks instanceof UTAppStatusDelayCallbacks) {
                            ((UTAppStatusDelayCallbacks) uTAppStatusCallbacks).onSwitchBackgroundDelay();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        private NotInForegroundRunnable() {
        }
    }

    private UTAppStatusMonitor() {
        i.c().e(new i.b() { // from class: com.ut.mini.module.appstatus.UTAppStatusMonitor.1
            public String getKey() {
                return "switch_background_delay";
            }

            public void onChange(String str) {
                int i;
                try {
                    i = Integer.parseInt(str);
                } catch (Exception unused) {
                    i = 50;
                }
                if (i < 0 || i > 500) {
                    UTAppStatusMonitor.this.mSwitchBackgroundDelay = 50;
                } else {
                    UTAppStatusMonitor.this.mSwitchBackgroundDelay = i;
                }
                e.f("", new Object[]{"SwitchBackgroundDelay", Integer.valueOf(UTAppStatusMonitor.this.mSwitchBackgroundDelay)});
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
            for (int i = 0; i < this.mAppStatusCallbacksList.size(); i++) {
                try {
                    this.mAppStatusCallbacksList.get(i).onActivityCreated(activity, bundle);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void onActivityDestroyed(Activity activity) {
        synchronized (this.mAppStatusCallbacksLockObj) {
            for (int i = 0; i < this.mAppStatusCallbacksList.size(); i++) {
                try {
                    this.mAppStatusCallbacksList.get(i).onActivityDestroyed(activity);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void onActivityPaused(Activity activity) {
        synchronized (this.mAppStatusCallbacksLockObj) {
            for (int i = 0; i < this.mAppStatusCallbacksList.size(); i++) {
                try {
                    this.mAppStatusCallbacksList.get(i).onActivityPaused(activity);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void onActivityResumed(Activity activity) {
        synchronized (this.mAppStatusCallbacksLockObj) {
            for (int i = 0; i < this.mAppStatusCallbacksList.size(); i++) {
                try {
                    this.mAppStatusCallbacksList.get(i).onActivityResumed(activity);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        synchronized (this.mAppStatusCallbacksLockObj) {
            for (int i = 0; i < this.mAppStatusCallbacksList.size(); i++) {
                try {
                    this.mAppStatusCallbacksList.get(i).onActivitySaveInstanceState(activity, bundle);
                } catch (Throwable th) {
                    throw th;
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
        e.f("UTAppStatusMonitor", new Object[]{"onSwitchForeground"});
        synchronized (this.mAppStatusCallbacksLockObj) {
            for (int i = 0; i < this.mAppStatusCallbacksList.size(); i++) {
                try {
                    this.mAppStatusCallbacksList.get(i).onSwitchForeground();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.mIsInForeground = true;
        }
    }

    public void onActivityStopped(Activity activity) {
        int i = this.mActivitiesActive - 1;
        this.mActivitiesActive = i;
        if (i == 0) {
            e.f("UTAppStatusMonitor", new Object[]{"onSwitchBackground"});
            synchronized (this.mAppStatusCallbacksLockObj) {
                for (int i2 = 0; i2 < this.mAppStatusCallbacksList.size(); i2++) {
                    try {
                        this.mAppStatusCallbacksList.get(i2).onSwitchBackground();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.mIsInForeground = false;
            }
            clearApplicationStatusCheckExistingTimer();
            o oVarB = o.b();
            NotInForegroundRunnable notInForegroundRunnable = new NotInForegroundRunnable();
            long j = this.mSwitchBackgroundDelay;
            oVarB.getClass();
            this.mApplicationStatusScheduledFuture = o.c((ScheduledFuture) null, notInForegroundRunnable, j);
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
