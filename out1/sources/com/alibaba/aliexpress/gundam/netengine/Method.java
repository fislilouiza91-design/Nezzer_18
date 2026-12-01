package com.alibaba.aliexpress.gundam.netengine;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public enum Method {
    GET("GET"),
    POST("POST");

    private String httpMethod;

    Method(String str) {
        this.httpMethod = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.httpMethod;
    }
}
