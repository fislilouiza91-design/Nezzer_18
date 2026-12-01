package com.iap.ac.android.common.timesync.component;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface ITimeSyncService {
    public static final long DEFAULT_LAST_SYNC_TIME = -1;

    long getLastSyncTime();

    long getServerTime();

    void setServerTime(long j12, long j13);

    void syncTime(@Nullable ITimeSyncCallback iTimeSyncCallback);
}
