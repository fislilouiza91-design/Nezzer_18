package com.braintreepayments.api;

import com.iap.ac.android.rpc.http.impl.HttpUrlTransport;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g2 f41129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g1 f41130b;

    public f2(g2 g2Var, g1 g1Var) {
        this.f41130b = g1Var;
        this.f41129a = g2Var;
    }

    public final String a(e1 e1Var) throws Exception {
        if (e1Var.f41111a == null) {
            throw new IllegalArgumentException("Path cannot be null");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) e1Var.b().openConnection();
        if (httpURLConnection instanceof HttpsURLConnection) {
            g2 g2Var = this.f41129a;
            if (g2Var == null) {
                throw new SSLException("SSLSocketFactory was not set or failed to initialize");
            }
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(g2Var);
        }
        String str = e1Var.f41114d;
        httpURLConnection.setRequestMethod(str);
        httpURLConnection.setReadTimeout(e1Var.f41115e);
        httpURLConnection.setConnectTimeout(e1Var.f41116f);
        if (e1Var.f41117g == null) {
            HashMap map = new HashMap();
            e1Var.f41117g = map;
            map.put("Accept-Encoding", "gzip");
            e1Var.f41117g.put("Accept-Language", Locale.getDefault().getLanguage());
            e1Var.f41117g.putAll(e1Var.f41118h);
        }
        for (Map.Entry entry : Collections.unmodifiableMap(e1Var.f41117g).entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (str != null && str.equals("POST")) {
            httpURLConnection.setRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE, "application/json");
            httpURLConnection.setDoOutput(true);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(e1Var.f41113c);
            outputStream.flush();
            outputStream.close();
            byte[] bArr = e1Var.f41113c;
            if (bArr != null) {
                Arrays.fill(bArr, (byte) 0);
            }
        }
        try {
            return this.f41130b.a(httpURLConnection.getResponseCode(), httpURLConnection);
        } finally {
            httpURLConnection.disconnect();
        }
    }
}
