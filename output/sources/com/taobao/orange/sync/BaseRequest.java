package com.taobao.orange.sync;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseRequest<T> {
    public static final int CODE_EMPTY = -2;
    public static final int CODE_INVAILD = -5;
    public static final int CODE_MD5 = -3;
    public static final int CODE_PRASE = -4;
    public static final int CODE_UNKNOW = -1;
    public static final int CODE_UTDIDISNULL = -6;
    protected int code = -1;
    protected int httpCode = 200;
    protected String message;

    public String getCode() {
        return String.valueOf(this.code);
    }

    public int getHttpCode() {
        return this.httpCode;
    }

    public String getMessage() {
        return this.message;
    }

    public void setCode(int i12) {
        this.code = i12;
    }

    public void setHttpCode(int i12) {
        this.httpCode = i12;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public abstract T syncRequest();
}
