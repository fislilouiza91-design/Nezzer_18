package com.huawei.hms.ads.installreferrer.api;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public interface InstallReferrerStateListener {
    @Keep
    void onInstallReferrerServiceDisconnected();

    @Keep
    void onInstallReferrerSetupFinished(int i12);
}
