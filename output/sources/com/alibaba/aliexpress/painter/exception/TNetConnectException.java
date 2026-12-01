package com.alibaba.aliexpress.painter.exception;

import java.net.ConnectException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class TNetConnectException extends ConnectException {
    public int statusCode;

    public TNetConnectException(String str) {
        super(str);
        this.statusCode = 0;
    }

    public TNetConnectException(int i12) {
        this.statusCode = i12;
    }

    public TNetConnectException(String str, int i12) {
        super(str);
        this.statusCode = i12;
    }

    public TNetConnectException() {
        this.statusCode = 0;
    }
}
