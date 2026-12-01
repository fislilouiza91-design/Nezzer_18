package com.taobao.mtop;

import android.text.TextUtils;
import aq0.a0;
import gy1.b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SsrRequest {
    public final Map<String, String> extProperties;
    public final Map<String, String> headers;
    public final String method;
    public String seqNo;
    public b ssrStatistics;
    public final int timeout;
    public final String url;

    public String toString() {
        StringBuilder sb = new StringBuilder("SsrRequest{url='");
        sb.append(this.url);
        sb.append("', method='");
        sb.append(this.method);
        sb.append("', headers=");
        sb.append(this.headers);
        sb.append(", extProperties=");
        sb.append(this.extProperties);
        sb.append(", timeoutMills=");
        sb.append(this.timeout);
        sb.append(", seqNo='");
        return a0.b(sb, this.seqNo, "'}");
    }

    private SsrRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = builder.headers;
        this.extProperties = builder.extProperties;
        this.timeout = builder.timeout;
    }

    public static class Builder {
        Map<String, String> extProperties;
        Map<String, String> headers;
        String method;
        int timeout;
        String url;

        public Builder() {
            this.method = "GET";
            this.headers = new HashMap();
            this.extProperties = new HashMap();
            this.timeout = 60000;
        }

        public SsrRequest build() {
            if (this.url != null) {
                return new SsrRequest(this);
            }
            throw new IllegalStateException("url == null");
        }

        public Builder headers(Map<String, String> map) {
            this.headers.clear();
            if (map != null) {
                this.headers.putAll(map);
            }
            return this;
        }

        public Builder method(String str) {
            this.method = str;
            return this;
        }

        public Builder setExtProperty(String str, String str2) {
            if (!TextUtils.isEmpty(str)) {
                this.extProperties.put(str, str2);
            }
            return this;
        }

        public Builder setHeader(String str, String str2) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                this.headers.put(str, str2);
            }
            return this;
        }

        public Builder timeout(int i) {
            if (i > 0) {
                this.timeout = i;
            }
            return this;
        }

        public Builder url(String str) {
            if (str == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.url = str;
            return this;
        }

        private Builder(SsrRequest ssrRequest) {
            this.method = "GET";
            this.headers = new HashMap();
            this.extProperties = new HashMap();
            this.timeout = 60000;
            this.url = ssrRequest.url;
            this.method = ssrRequest.method;
            this.headers = new HashMap(ssrRequest.headers);
            this.extProperties = new HashMap(ssrRequest.extProperties);
        }
    }
}
