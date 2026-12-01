package com.alibaba.sdk.android.media.utils;

import com.aliexpress.common.io.net.akita.net.NetType;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HttpRequest {
    public final Method a;
    public final String b;
    public final HashMap<String, String> c;
    public final ol.a d;
    public final String e;
    public int f = 2;

    public enum Method {
        GET(NetType.GET),
        POST(NetType.POST);

        public final String format;

        Method(String str) {
            this.format = str;
        }
    }

    public HttpRequest(Method method, String str, HashMap map, ol.a aVar, String str2) {
        this.a = method;
        this.b = str;
        this.c = map;
        this.d = aVar;
        this.e = str2;
    }
}
