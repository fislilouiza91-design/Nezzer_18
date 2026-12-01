package com.huawei.hms.push;

import com.huawei.hms.aaid.constant.ErrorEnum;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class BaseException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f47455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ErrorEnum f47456b;

    public BaseException(int i12) {
        ErrorEnum errorEnumFromCode = ErrorEnum.fromCode(i12);
        this.f47456b = errorEnumFromCode;
        this.f47455a = errorEnumFromCode.getExternalCode();
    }

    public int getErrorCode() {
        return this.f47455a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f47456b.getMessage();
    }
}
