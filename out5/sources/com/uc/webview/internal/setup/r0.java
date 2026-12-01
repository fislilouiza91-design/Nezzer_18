package com.uc.webview.internal.setup;

import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.export.extension.IRunningCoreInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r0 implements IRunningCoreInfo.FailedInfo {
    public final UCKnownException a;

    public r0(UCKnownException uCKnownException) {
        this.a = uCKnownException;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo.FailedInfo
    public final int errorCode() {
        return this.a.errCode();
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo.FailedInfo
    public final UCKnownException exception() {
        return this.a;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo.FailedInfo
    public final String reason() {
        return this.a.errMsg();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.errCode());
        sb.append(":");
        sb.append(this.a.errMsg());
        sb.append(":");
        Throwable cause = this.a.getCause();
        int i = Log.c;
        int i2 = com.uc.webview.base.klog.d.h;
        sb.append(android.util.Log.getStackTraceString(cause));
        return sb.toString();
    }
}
