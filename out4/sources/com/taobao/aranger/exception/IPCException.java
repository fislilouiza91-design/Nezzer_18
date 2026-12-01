package com.taobao.aranger.exception;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IPCException extends Exception {
    private final int mErrorCode;

    public IPCException(int i, String str) {
        super(str);
        this.mErrorCode = i;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public IPCException(int i, Throwable th) {
        super(th.toString(), th);
        this.mErrorCode = i;
    }
}
