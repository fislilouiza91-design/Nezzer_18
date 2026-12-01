package com.taobao.zcache;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PackRequest {
    private Error error;
    private final String info;
    private final String name;
    private long progressId;
    private String traceId;

    public PackRequest(String str) {
        this.traceId = null;
        this.progressId = 0L;
        this.error = null;
        this.name = str;
        this.info = null;
    }

    public Error getError() {
        return this.error;
    }

    public String getInfo() {
        return this.info;
    }

    public String getName() {
        return this.name;
    }

    public long getProgressId() {
        return this.progressId;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setError(Error error) {
        this.error = error;
    }

    public void setProgressId(long j12) {
        this.progressId = j12;
    }

    public void setTraceId(String str) {
        this.traceId = str;
    }

    public PackRequest(String str, String str2) {
        this.traceId = null;
        this.progressId = 0L;
        this.error = null;
        this.name = str;
        this.info = str2;
    }
}
