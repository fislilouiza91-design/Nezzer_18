package com.taobao.mtop;

import android.taobao.windvane.extra.uc.m;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SsrResponse {
    public final int code;
    public final Map<String, String> extProperties;
    public final Map<String, List<String>> headers;
    public final String message;
    public final int netErrorCode;
    public final String retCode;

    public static class Builder {
        int code = -1;
        Map<String, String> extProperties;
        Map<String, List<String>> headers;
        String message;
        int netErrorCode;
        String retCode;

        public SsrResponse build() {
            return new SsrResponse(this);
        }

        public Builder code(int i) {
            this.code = i;
            return this;
        }

        public Builder extProperties(Map<String, String> map) {
            this.extProperties = map;
            return this;
        }

        public Builder headers(Map<String, List<String>> map) {
            this.headers = map;
            return this;
        }

        public Builder message(String str) {
            this.message = str;
            return this;
        }

        public Builder netErrorCode(int i) {
            this.netErrorCode = i;
            return this;
        }

        public Builder retCode(String str) {
            this.retCode = str;
            return this;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SsrResponse{code=");
        sb.append(this.code);
        sb.append(", retCode='");
        sb.append(this.retCode);
        sb.append("', message='");
        sb.append(this.message);
        sb.append("', headers=");
        sb.append(this.headers);
        sb.append(", extProperties=");
        return m.b(sb, this.extProperties, '}');
    }

    private SsrResponse(Builder builder) {
        this.code = builder.code;
        this.netErrorCode = builder.netErrorCode;
        this.retCode = builder.retCode;
        this.message = builder.message;
        this.headers = builder.headers;
        this.extProperties = builder.extProperties;
    }
}
