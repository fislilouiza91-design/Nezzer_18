package com.aliexpress.common.apibase.exception;

import com.aliexpress.common.io.net.akita.exception.AkException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AeNeedLoginException extends AkException {
    private AeNeedLoginException() {
    }

    private AeNeedLoginException(Throwable th) {
        super(th);
    }

    public AeNeedLoginException(String str) {
        super(str);
    }

    public AeNeedLoginException(String str, Throwable th) {
        super(str, th);
    }
}
