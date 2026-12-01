package com.taobao.zcache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ResourceRequest {
    private Map<String, String> _header;
    private String _referrer;
    private RequestType _requestType;
    private double _timeout;
    private String _traceId;
    private final String _url;

    public ResourceRequest(@NonNull String str) {
        this._referrer = null;
        this._header = null;
        this._timeout = 0.0d;
        this._traceId = null;
        this._requestType = RequestType.Normal;
        this._url = str;
    }

    public Map<String, String> getHeader() {
        return this._header;
    }

    @Deprecated
    public String getMD5() {
        return null;
    }

    @Deprecated
    public String getPackName() {
        return null;
    }

    @Deprecated
    public String getPackVersion() {
        return null;
    }

    public String getReferrer() {
        return this._referrer;
    }

    public RequestType getRequestType() {
        return this._requestType;
    }

    public double getTimeout() {
        return this._timeout;
    }

    public String getTraceId() {
        return this._traceId;
    }

    public String getUrl() {
        return this._url;
    }

    public void setHeader(@Nullable Map<String, String> map) {
        this._header = map;
    }

    @Deprecated
    public void setMD5(String str) {
    }

    @Deprecated
    public void setPackName(String str) {
    }

    @Deprecated
    public void setPackVersion(String str) {
    }

    public void setReferrer(@Nullable String str) {
        this._referrer = str;
    }

    public void setRequestType(@Nullable RequestType requestType) {
        this._requestType = requestType;
    }

    public void setTimeout(double d12) {
        this._timeout = d12;
    }

    public void setTraceId(@Nullable String str) {
        this._traceId = str;
    }

    public ResourceRequest(@NonNull String str, @Nullable String str2) {
        this._referrer = null;
        this._header = null;
        this._timeout = 0.0d;
        this._traceId = null;
        this._requestType = RequestType.Normal;
        this._url = str;
        this._referrer = str2;
    }

    public ResourceRequest(@NonNull String str, @Nullable Map<String, String> map) {
        this._referrer = null;
        this._header = null;
        this._timeout = 0.0d;
        this._traceId = null;
        this._requestType = RequestType.Normal;
        this._url = str;
        this._header = map;
    }
}
