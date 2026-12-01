package com.huawei.hms.support.api.client;

import com.huawei.hms.common.api.Releasable;
import com.huawei.hms.support.api.client.Result;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Deprecated
public abstract class ResultCallbacks<R extends Result> implements ResultCallback<R> {
    private static final String TAG = "ResultCallbacks";

    public abstract void onFailure(Status status);

    public abstract void onSuccess(R r6);

    @Override // com.huawei.hms.support.api.client.ResultCallback
    public final void onResult(R r6) {
        try {
            Status status = r6.getStatus();
            if (status.isSuccess()) {
                onSuccess(r6);
                return;
            }
            onFailure(status);
            if (r6 instanceof Releasable) {
                ((Releasable) r6).release();
            }
        } catch (Exception e12) {
            HMSLog.w(TAG, "Failed to release " + r6 + ", reason: " + e12);
        }
    }
}
