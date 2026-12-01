package com.taobao.aranger.exception;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IPCException extends Exception {
    private final int mErrorCode;

    public IPCException(int i12, String str) {
        super(str);
        this.mErrorCode = i12;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public IPCException(int i12, Throwable th2) {
        super(th2.toString(), th2);
        this.mErrorCode = i12;
    }
}
