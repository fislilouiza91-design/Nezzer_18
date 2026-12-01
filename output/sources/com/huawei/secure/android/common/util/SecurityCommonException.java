package com.huawei.secure.android.common.util;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SecurityCommonException extends Exception {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f47757c = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f47758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f47759b;

    public SecurityCommonException() {
    }

    public String getMsgDes() {
        return this.f47759b;
    }

    public String getRetCd() {
        return this.f47758a;
    }

    public SecurityCommonException(Throwable th2) {
        super(th2);
    }

    public SecurityCommonException(String str, Throwable th2) {
        super(str, th2);
    }

    public SecurityCommonException(String str) {
        super(str);
        this.f47759b = str;
    }

    public SecurityCommonException(String str, String str2) {
        this.f47758a = str;
        this.f47759b = str2;
    }
}
