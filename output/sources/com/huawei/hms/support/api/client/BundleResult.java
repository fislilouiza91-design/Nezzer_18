package com.huawei.hms.support.api.client;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BundleResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f47601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f47602b;

    public BundleResult(int i12, Bundle bundle) {
        this.f47601a = i12;
        this.f47602b = bundle;
    }

    public int getResultCode() {
        return this.f47601a;
    }

    public Bundle getRspBody() {
        return this.f47602b;
    }

    public void setResultCode(int i12) {
        this.f47601a = i12;
    }

    public void setRspBody(Bundle bundle) {
        this.f47602b = bundle;
    }
}
