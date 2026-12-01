package com.alibaba.sdk.android.media.utils;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HttpRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f14863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, String> f14865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ol.a f14866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14868f = 2;

    public enum Method {
        GET("GET"),
        POST("POST");

        public final String format;

        Method(String str) {
            this.format = str;
        }
    }

    public HttpRequest(Method method, String str, HashMap map, ol.a aVar, String str2) {
        this.f14863a = method;
        this.f14864b = str;
        this.f14865c = map;
        this.f14866d = aVar;
        this.f14867e = str2;
    }
}
