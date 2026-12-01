package com.huawei.hms.push.ups.entity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TokenResult extends CodeResult {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f47564c;

    public TokenResult() {
    }

    public String getToken() {
        return this.f47564c;
    }

    public void setToken(String str) {
        this.f47564c = str;
    }

    public TokenResult(int i12) {
        super(i12);
    }

    public TokenResult(int i12, String str) {
        super(i12, str);
    }

    public TokenResult(String str) {
        this.f47564c = str;
    }
}
