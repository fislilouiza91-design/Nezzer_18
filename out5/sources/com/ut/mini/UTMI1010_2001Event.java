package com.ut.mini;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.credentials.e;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.d;
import com.alibaba.analytics.g;
import com.alibaba.analytics.h;
import com.ugc.aaf.base.net.error.InvokeNetError;
import com.ut.mini.module.appstatus.UTAppStatusDelayCallbacks;
import fh.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class UTMI1010_2001Event implements UTAppStatusDelayCallbacks {
    private static UTMI1010_2001Event mInstance;
    private long mToForegroundTimestamp = 0;
    private long mToBackgroundTimestamp = 0;

    private UTMI1010_2001Event() {
    }

    private void _send1010Hit(long j) throws IllegalAccessException, InstantiationException {
        if (a.a().b) {
            return;
        }
        if (j > 0) {
            UTAppLaunchHitBuilder uTAppLaunchHitBuilder = new UTAppLaunchHitBuilder("UT", InvokeNetError.CODE_TIMEOUT_ERROR, e.b(j, ""), e.b(0 != this.mToBackgroundTimestamp ? SystemClock.elapsedRealtime() - this.mToBackgroundTimestamp : 0L, ""), null, null);
            uTAppLaunchHitBuilder.setProperty("_priority", "5");
            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            if (defaultTracker != null) {
                defaultTracker.send(uTAppLaunchHitBuilder.build());
            } else {
                ph.e.f("Record app display event error", new Object[]{"Fatal Error,must call setRequestAuthentication method first."});
            }
        }
    }

    public static UTMI1010_2001Event getInstance() {
        if (mInstance == null) {
            synchronized (UTMI1010_2001Event.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTMI1010_2001Event();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
        UTPageHitHelper.getInstance().pageDestroyed(activity);
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
        UTPageHitHelper.getInstance().pageDisAppearByAuto(activity);
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
        UTPageHitHelper.getInstance().pageAppearByAuto(activity);
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchBackground() {
        UTPageHitHelper.getInstance().pageSwitchBackground();
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusDelayCallbacks
    public void onSwitchBackgroundDelay() throws IllegalAccessException, InstantiationException {
        _send1010Hit(SystemClock.elapsedRealtime() - this.mToForegroundTimestamp);
        this.mToBackgroundTimestamp = SystemClock.elapsedRealtime();
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new d());
        }
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new g());
        }
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchForeground() {
        this.mToForegroundTimestamp = SystemClock.elapsedRealtime();
        if (AnalyticsMgr.b()) {
            AnalyticsMgr.d.a(new h());
        }
    }
}
