package com.taobao.alivfssdk.cache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AVFSException extends IllegalStateException {
    public static final int ERROR = -1;
    public static final int ERROR_INDEXING = -4;
    public static final int ERROR_IO = -2;
    public static final int ERROR_SERIALIZATION = -3;
    private final int mErrorCode;

    public AVFSException(String str, Throwable th2, int i12) {
        super(str, th2);
        this.mErrorCode = i12;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }
}
