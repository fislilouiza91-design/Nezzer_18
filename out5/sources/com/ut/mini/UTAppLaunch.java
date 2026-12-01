package com.ut.mini;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.widget.k;
import com.ut.mini.module.appstatus.UTAppStatusCallbacks;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import ph.a;
import ph.e;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class UTAppLaunch implements UTAppStatusCallbacks {
    private static final String IS_FIRST_TIME_LAUNCH = "_is_ft";
    private static final String IS_HOT_LAUNCH = "_is_hl";
    private static final String TAG = "UTAppLaunch";
    private static final String UT_DATABASE_NAME = "ut.db";
    private static boolean bCheckedFirstAppLaunch = false;
    private static boolean bEnable = true;
    private static boolean bFirstAppLaunch = false;
    private static UTAppLaunch mInstance;
    private boolean bFirstSend = true;
    private boolean bMainProcess = false;

    private UTAppLaunch() {
    }

    public static void checkFirstLaunch(Context context) {
        if (!bEnable || bCheckedFirstAppLaunch) {
            return;
        }
        boolean z = true;
        bCheckedFirstAppLaunch = true;
        File databasePath = context.getDatabasePath(UT_DATABASE_NAME);
        if (databasePath != null && databasePath.exists()) {
            z = false;
        }
        bFirstAppLaunch = z;
    }

    public static UTAppLaunch getInstance() {
        if (mInstance == null) {
            synchronized (UTAppLaunch.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UTAppLaunch();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void send(Map<String, String> map) {
        UTAnalytics.getInstance().getDefaultTracker().send(new UTAppLaunchHitBuilder("UT", 1023, "/tracking.init.rdy", null, null, map).build());
    }

    private void sendFirstLaunch(final Context context) {
        o oVarB = o.b();
        Runnable runnable = new Runnable() { // from class: com.ut.mini.UTAppLaunch.1
            @Override // java.lang.Runnable
            public void run() {
                if (context != null) {
                    HashMap map = new HashMap();
                    if (UTAppLaunch.bFirstAppLaunch) {
                        map.put(UTAppLaunch.IS_FIRST_TIME_LAUNCH, "1");
                    } else {
                        map.put(UTAppLaunch.IS_FIRST_TIME_LAUNCH, "0");
                    }
                    map.put(UTAppLaunch.IS_HOT_LAUNCH, "0");
                    UTAppLaunch.this.send(map);
                    e.f(UTAppLaunch.TAG, new Object[]{"sendAppLaunch _is_ft", Boolean.valueOf(UTAppLaunch.bFirstAppLaunch)});
                }
            }
        };
        oVarB.getClass();
        o.d(runnable);
    }

    private void sendHotLaunch() {
        send(k.b(IS_HOT_LAUNCH, "1"));
        e.f(TAG, new Object[]{"sendHotLaunch _is_hl", 1});
    }

    private void sendLaunch(Context context) {
        if (!bEnable || context == null) {
            return;
        }
        if (this.bFirstSend) {
            this.bMainProcess = a.e(context);
            sendFirstLaunch(context);
            this.bFirstSend = false;
        } else if (this.bMainProcess) {
            sendHotLaunch();
        }
    }

    public static void setEnable(boolean z) {
        bEnable = z;
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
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
    }

    @Override // com.ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchForeground() {
        sendLaunch(fh.a.a().a);
    }
}
