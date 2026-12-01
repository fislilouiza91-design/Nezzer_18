package com.taobao.phenix.loader.network;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetworkResponseException extends RuntimeException {
    private final int mExtraCode;
    private final int mHttpCode;

    public NetworkResponseException(int i12, String str, int i13, Throwable th2) {
        super(str, th2);
        this.mHttpCode = i12;
        this.mExtraCode = i13;
    }

    public int getExtraCode() {
        return this.mExtraCode;
    }

    public int getHttpCode() {
        return this.mHttpCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + "(httpCode=" + this.mHttpCode + ", extraCode=" + this.mExtraCode + ", desc=" + getMessage() + ")";
    }

    public NetworkResponseException(int i12, String str) {
        this(i12, str, 0, null);
    }
}
