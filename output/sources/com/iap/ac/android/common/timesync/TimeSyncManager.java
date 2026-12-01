package com.iap.ac.android.common.timesync;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iap.ac.android.common.log.ACLog;
import com.iap.ac.android.common.timesync.component.ITimeSyncCallback;
import com.iap.ac.android.common.timesync.component.ITimeSyncService;
import com.iap.ac.android.common.timesync.component.defaults.DefaultTimeSyncServiceImpl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TimeSyncManager {
    private static final String TAG = "com.iap.ac.android.common.timesync.TimeSyncManager";
    private static volatile Map<String, TimeSyncManager> instanceMap = new HashMap();
    private ITimeSyncService timeSyncComponent;

    private TimeSyncManager(Context context) {
        this.timeSyncComponent = createTimeSyncComponent(context);
    }

    private ITimeSyncService createTimeSyncComponent(Context context) {
        return new DefaultTimeSyncServiceImpl(context);
    }

    public static TimeSyncManager getInstance(Context context, @NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        TimeSyncManager timeSyncManager = instanceMap.get(str);
        if (timeSyncManager != null) {
            return timeSyncManager;
        }
        if (context == null) {
            ACLog.e(TAG, "context is null, can not create TimeSyncManager instance");
            return null;
        }
        synchronized (TimeSyncManager.class) {
            if (timeSyncManager == null) {
                try {
                    timeSyncManager = new TimeSyncManager(context);
                    instanceMap.put(str, timeSyncManager);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return timeSyncManager;
    }

    public long getLastSyncTime() {
        ITimeSyncService iTimeSyncService = this.timeSyncComponent;
        if (iTimeSyncService != null) {
            return iTimeSyncService.getLastSyncTime();
        }
        ACLog.e(TAG, "can not get server time because timeSyncComponent is null, return local time");
        return -1L;
    }

    public long getServerTime() {
        ITimeSyncService iTimeSyncService = this.timeSyncComponent;
        if (iTimeSyncService != null) {
            return iTimeSyncService.getServerTime();
        }
        ACLog.e(TAG, "can not get server time because timeSyncComponent is null, return local time");
        return System.currentTimeMillis();
    }

    public synchronized void setServerTime(long j12, long j13) {
        ITimeSyncService iTimeSyncService = this.timeSyncComponent;
        if (iTimeSyncService == null) {
            ACLog.e(TAG, "set server time failed because timeSyncComponent is null");
        } else {
            iTimeSyncService.setServerTime(j12, j13);
        }
    }

    public synchronized void syncTime(@Nullable ITimeSyncCallback iTimeSyncCallback) {
        if (this.timeSyncComponent == null) {
            ACLog.e(TAG, "set server time failed because timeSyncComponent is null");
            return;
        }
        ACLog.i(TAG, "syncTime begin, callback is:" + iTimeSyncCallback);
        this.timeSyncComponent.syncTime(iTimeSyncCallback);
    }
}
