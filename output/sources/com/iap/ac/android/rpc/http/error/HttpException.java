package com.iap.ac.android.rpc.http.error;

import aq0.a0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class HttpException extends Exception {
    public String errorCode;
    public String errorMessage;

    public HttpException(String str, String str2) {
        this.errorCode = str;
        this.errorMessage = str2;
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb2 = new StringBuilder("HttpException{errorCode='");
        sb2.append(this.errorCode);
        sb2.append("', errorMessage='");
        return a0.b(sb2, this.errorMessage, "'}");
    }
}
