package com.taobao.zcache;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NetworkRequest {
    private final String bizId;
    private final HashMap<String, String> header;
    private final int timeout;
    private final String traceId;
    private final String url;

    public NetworkRequest(String str, int i12, HashMap<String, String> map, String str2, String str3) {
        this.url = str;
        this.timeout = i12;
        this.header = map;
        this.traceId = str2;
        this.bizId = str3;
    }

    public String getBizId() {
        return this.bizId;
    }

    public HashMap<String, String> getHeader() {
        return this.header;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public String getUrl() {
        return this.url;
    }
}
