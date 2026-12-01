package com.taobao.zcache.core;

import androidx.annotation.Keep;
import com.taobao.zcache.Error;
import com.taobao.zcache.PackUpdateFinishedCallback;
import com.taobao.zcache.PackUpdateResult;
import com.taobao.zcache.PackUpdateResultCallback;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class PackUpdateCallback {
    public PackUpdateResultCallback resultCallback = null;
    public PackUpdateFinishedCallback finishedCallback = null;

    public void finish(String str, boolean z, int i, String str2) {
        Error error = i != 0 ? new Error(i, str2) : null;
        PackUpdateResultCallback packUpdateResultCallback = this.resultCallback;
        if (packUpdateResultCallback != null) {
            packUpdateResultCallback.finish(str, new PackUpdateResult(str, z, error));
            return;
        }
        PackUpdateFinishedCallback packUpdateFinishedCallback = this.finishedCallback;
        if (packUpdateFinishedCallback != null) {
            packUpdateFinishedCallback.finish(str, error);
        }
    }
}
