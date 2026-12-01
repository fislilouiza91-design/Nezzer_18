package com.huawei.hms.push.ups.entity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class CodeResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f47562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47563b;

    public CodeResult() {
    }

    public String getReason() {
        return this.f47563b;
    }

    public int getReturnCode() {
        return this.f47562a;
    }

    public void setReason(String str) {
        this.f47563b = str;
    }

    public void setReturnCode(int i12) {
        this.f47562a = i12;
    }

    public CodeResult(int i12) {
        this.f47562a = i12;
    }

    public CodeResult(int i12, String str) {
        this.f47562a = i12;
        this.f47563b = str;
    }
}
