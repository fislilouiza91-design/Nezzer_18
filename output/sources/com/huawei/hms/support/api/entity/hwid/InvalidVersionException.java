package com.huawei.hms.support.api.entity.hwid;

import com.huawei.hms.support.api.client.Status;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class InvalidVersionException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Status f47615a;

    public InvalidVersionException(Status status) {
        this.f47615a = status;
    }

    public Status getError() {
        return this.f47615a;
    }
}
