package com.taobao.weaver.prefetch;

import com.taobao.orange.OConstant;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PerformanceData {
    String url = "";
    PFResult status = PFResult.SUCCESS;
    String handler = "";
    long requestTime = 0;
    long readTime = 0;

    public enum PFResult {
        EXCEPT("-1", "exception"),
        SUCCESS("0", "success"),
        INVAILD_URL(OConstant.CODE_POINT_EXP_BIND_SERVICE, "Invalid URL"),
        NO_PREFETCH_DATA(OConstant.CODE_POINT_EXP_LOAD_CACHE, "No prefetch data"),
        DATA_EXPIRED("201", "Data expired");

        String code;
        String msg;

        PFResult(String str, String str2) {
            this.code = str;
            this.msg = str2;
        }

        public String getCode() {
            return this.code;
        }

        public String getMsg() {
            return this.msg;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public void setMsg(String str) {
            this.msg = str;
        }
    }

    public String getHandler() {
        return this.handler;
    }

    public long getReadTime() {
        return this.readTime;
    }

    public long getRequestTime() {
        return this.requestTime;
    }

    public PFResult getStatus() {
        return this.status;
    }

    public String getUrl() {
        return this.url;
    }

    public void setHandler(String str) {
        this.handler = str;
    }

    public void setStatus(PFResult pFResult) {
        this.status = pFResult;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
