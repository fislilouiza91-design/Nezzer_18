package com.uc.webview.internal.setup;

import com.taobao.analysis.v3.Constants;
import com.uc.webview.base.Log;
import com.uc.webview.base.UCKnownException;
import com.uc.webview.export.extension.IRunningCoreInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class r0 implements IRunningCoreInfo.FailedInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UCKnownException f49739a;

    public r0(UCKnownException uCKnownException) {
        this.f49739a = uCKnownException;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo.FailedInfo
    public final int errorCode() {
        return this.f49739a.errCode();
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo.FailedInfo
    public final UCKnownException exception() {
        return this.f49739a;
    }

    @Override // com.uc.webview.export.extension.IRunningCoreInfo.FailedInfo
    public final String reason() {
        return this.f49739a.errMsg();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f49739a.errCode());
        sb2.append(Constants.Symbol.COLON);
        sb2.append(this.f49739a.errMsg());
        sb2.append(Constants.Symbol.COLON);
        Throwable cause = this.f49739a.getCause();
        int i12 = Log.f49150c;
        int i13 = com.uc.webview.base.klog.d.f49202h;
        sb2.append(android.util.Log.getStackTraceString(cause));
        return sb2.toString();
    }
}
