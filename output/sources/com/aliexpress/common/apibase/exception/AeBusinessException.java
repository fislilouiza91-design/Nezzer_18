package com.aliexpress.common.apibase.exception;

import com.aliexpress.common.io.net.akita.exception.AkException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AeBusinessException extends AkException {
    public String scene;

    private AeBusinessException() {
    }

    private AeBusinessException(Throwable th2) {
        super(th2);
    }

    public AeBusinessException(String str) {
        super(str);
    }

    public AeBusinessException(String str, String str2) {
        super(str);
        this.scene = str2;
    }

    public AeBusinessException(String str, Throwable th2) {
        super(str, th2);
    }

    public AeBusinessException(String str, Throwable th2, String str2) {
        super(str, th2);
        this.scene = str2;
    }
}
