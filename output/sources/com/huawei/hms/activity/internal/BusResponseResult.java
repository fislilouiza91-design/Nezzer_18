package com.huawei.hms.activity.internal;

import android.content.Intent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BusResponseResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Intent f46751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f46752b;

    public int getCode() {
        return this.f46752b;
    }

    public Intent getIntent() {
        return this.f46751a;
    }

    public void setCode(int i12) {
        this.f46752b = i12;
    }

    public void setIntent(Intent intent) {
        this.f46751a = intent;
    }
}
