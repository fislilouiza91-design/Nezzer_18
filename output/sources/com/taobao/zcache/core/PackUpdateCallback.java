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

    public void finish(String str, boolean z12, int i12, String str2) {
        Error error = i12 != 0 ? new Error(i12, str2) : null;
        PackUpdateResultCallback packUpdateResultCallback = this.resultCallback;
        if (packUpdateResultCallback != null) {
            packUpdateResultCallback.finish(str, new PackUpdateResult(str, z12, error));
            return;
        }
        PackUpdateFinishedCallback packUpdateFinishedCallback = this.finishedCallback;
        if (packUpdateFinishedCallback != null) {
            packUpdateFinishedCallback.finish(str, error);
        }
    }
}
