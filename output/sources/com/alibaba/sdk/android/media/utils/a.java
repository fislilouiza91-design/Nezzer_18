package com.alibaba.sdk.android.media.utils;

import android.text.TextUtils;
import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import ol.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f14869a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f14870b = "ALIMEDIASDK_Android_TAE/%s (Android %s; Model %s; Net %s)";

    public static j a(HttpURLConnection httpURLConnection, HttpRequest httpRequest) throws Exception {
        ol.a aVar;
        try {
            if (HttpRequest.Method.POST == httpRequest.f14863a && (aVar = httpRequest.f14866d) != null) {
                httpURLConnection.setRequestProperty("Content-Length", String.valueOf(aVar.f64853b));
                httpURLConnection.setRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE, httpRequest.f14866d.f64856e);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                if (outputStream != null) {
                    try {
                        httpRequest.f14866d.a(outputStream);
                    } finally {
                        outputStream.flush();
                        outputStream.close();
                    }
                }
            }
            return new j(httpURLConnection);
        } catch (SocketTimeoutException e12) {
            synchronized (httpRequest) {
                int i12 = httpRequest.f14868f;
                if (i12 <= 0) {
                    throw e12;
                }
                httpRequest.f14868f = i12 - 1;
                return a(httpURLConnection, httpRequest);
            }
        }
    }

    public static j b(HttpRequest httpRequest) throws Exception {
        try {
            HttpRequest.Method method = HttpRequest.Method.GET;
        } catch (Exception e12) {
            e12.toString();
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(httpRequest.f14864b).openConnection();
        httpURLConnection.setDoInput(true);
        HttpRequest.Method method2 = HttpRequest.Method.POST;
        HttpRequest.Method method3 = httpRequest.f14863a;
        if (method2 == method3) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            httpURLConnection.setFixedLengthStreamingMode(httpRequest.f14866d.f64853b);
        }
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod(method3.format);
        httpURLConnection.setConnectTimeout(10000);
        String str = httpRequest.f14867e;
        if (!TextUtils.isEmpty(str)) {
            httpURLConnection.setRequestProperty("User-Agent", str);
        }
        for (Map.Entry<String, String> entry : httpRequest.f14865c.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        return a(httpURLConnection, httpRequest);
    }
}
