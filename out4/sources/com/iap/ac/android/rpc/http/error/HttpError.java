package com.iap.ac.android.rpc.http.error;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public enum HttpError {
    Unknown("Unknown"),
    UrlIsEmpty("UrlIsEmpty"),
    RetrieveStatusCodeError("RetrieveStatusCodeError"),
    NoHttpReqUrlAnnotation("NoHttpReqUrlAnnotation"),
    ResponseIsNull("ResponseIsNull"),
    ParseResponseJsonFailed("ParseResponseJsonFailed"),
    ParseResponseFailed("ParseResponseFailed");


    @NonNull
    protected String errorCode;

    HttpError(String str) {
        this.errorCode = str;
    }

    @NonNull
    public String getErrorCode() {
        return this.errorCode;
    }
}
