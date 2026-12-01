package com.huawei.hms.api;

import android.content.Intent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HuaweiServicesRepairableException extends UserRecoverableException {
    private final int statusCode;

    public HuaweiServicesRepairableException(int i12, String str, Intent intent) {
        super(str, intent);
        this.statusCode = i12;
    }

    public int getConnectionStatusCode() {
        return this.statusCode;
    }
}
