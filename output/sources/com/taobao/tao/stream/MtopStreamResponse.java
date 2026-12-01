package com.taobao.tao.stream;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.util.a;
import mtopsdk.mtop.util.f;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopStreamResponse {
    public String api;
    public byte[] bytedata;
    public String currentId;
    public Map<String, List<String>> headerFields;
    public f mtopStat;
    public int netErrorCode;
    public int responseCode;
    public String[] ret;
    public String retCode;
    public String retMsg;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f49017v;

    public byte[] getBytedata() {
        return this.bytedata;
    }

    public int getNetErrorCode() {
        return this.netErrorCode;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public String getRetCode() {
        return this.retCode;
    }

    public boolean isApiSuccess() {
        String retCode = getRetCode();
        HashMap<String, String> map = a.f62264a;
        return "SUCCESS".equals(retCode) && getBytedata() != null;
    }

    public boolean isSessionInvalid() {
        return a.c(getRetCode());
    }
}
