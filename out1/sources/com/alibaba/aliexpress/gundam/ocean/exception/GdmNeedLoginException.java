package com.alibaba.aliexpress.gundam.ocean.exception;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GdmNeedLoginException extends GdmBaseException {
    private GdmNeedLoginException() {
    }

    private GdmNeedLoginException(Throwable th2) {
        super(th2);
    }

    public GdmNeedLoginException(String str) {
        super(str);
    }

    public GdmNeedLoginException(String str, Throwable th2) {
        super(str, th2);
    }
}
