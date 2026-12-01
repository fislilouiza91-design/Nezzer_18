package com.alibaba.sdk.android.media.utils;

import android.text.TextUtils;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import ol.j;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    public static final AtomicBoolean a = new AtomicBoolean(false);
    public static String b = "ALIMEDIASDK_Android_TAE/%s (Android %s; Model %s; Net %s)";

    public static j a(HttpURLConnection httpURLConnection, HttpRequest httpRequest) throws Exception {
        ol.a aVar;
        try {
            if (HttpRequest.Method.POST == httpRequest.a && (aVar = httpRequest.d) != null) {
                httpURLConnection.setRequestProperty("Content-Length", String.valueOf(aVar.b));
                httpURLConnection.setRequestProperty("Content-Type", httpRequest.d.e);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                if (outputStream != null) {
                    try {
                        httpRequest.d.a(outputStream);
                    } finally {
                        outputStream.flush();
                        outputStream.close();
                    }
                }
            }
            return new j(httpURLConnection);
        } catch (SocketTimeoutException e) {
            synchronized (httpRequest) {
                int i = httpRequest.f;
                if (i <= 0) {
                    throw e;
                }
                httpRequest.f = i - 1;
                return a(httpURLConnection, httpRequest);
            }
        }
    }

    public static j b(HttpRequest httpRequest) throws Exception {
        try {
            HttpRequest.Method method = HttpRequest.Method.GET;
        } catch (Exception e) {
            e.toString();
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(httpRequest.b).openConnection();
        httpURLConnection.setDoInput(true);
        HttpRequest.Method method2 = HttpRequest.Method.POST;
        HttpRequest.Method method3 = httpRequest.a;
        if (method2 == method3) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            httpURLConnection.setFixedLengthStreamingMode(httpRequest.d.b);
        }
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod(method3.format);
        httpURLConnection.setConnectTimeout(SnsAuthErrorInfo.GOOGLE_AUTH_FAILED_PARAM_ACTIVITY_IS_NULL);
        String str = httpRequest.e;
        if (!TextUtils.isEmpty(str)) {
            httpURLConnection.setRequestProperty("User-Agent", str);
        }
        for (Map.Entry<String, String> entry : httpRequest.c.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        return a(httpURLConnection, httpRequest);
    }
}
