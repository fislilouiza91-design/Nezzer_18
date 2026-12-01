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
    public final g2 a;
    public final g1 b;

    public f2(g2 g2Var, g1 g1Var) {
        this.b = g1Var;
        this.a = g2Var;
    }

    public final String a(e1 e1Var) throws Exception {
        if (e1Var.a == null) {
            throw new IllegalArgumentException("Path cannot be null");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) e1Var.b().openConnection();
        if (httpURLConnection instanceof HttpsURLConnection) {
            g2 g2Var = this.a;
            if (g2Var == null) {
                throw new SSLException("SSLSocketFactory was not set or failed to initialize");
            }
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(g2Var);
        }
        String str = e1Var.d;
        httpURLConnection.setRequestMethod(str);
        httpURLConnection.setReadTimeout(e1Var.e);
        httpURLConnection.setConnectTimeout(e1Var.f);
        if (e1Var.g == null) {
            HashMap map = new HashMap();
            e1Var.g = map;
            map.put("Accept-Encoding", "gzip");
            e1Var.g.put("Accept-Language", Locale.getDefault().getLanguage());
            e1Var.g.putAll(e1Var.h);
        }
        for (Map.Entry entry : Collections.unmodifiableMap(e1Var.g).entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (str != null && str.equals("POST")) {
            httpURLConnection.setRequestProperty(HttpUrlTransport.HEADER_CONTENT_TYPE, "application/json");
            httpURLConnection.setDoOutput(true);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(e1Var.c);
            outputStream.flush();
            outputStream.close();
            byte[] bArr = e1Var.c;
            if (bArr != null) {
                Arrays.fill(bArr, (byte) 0);
            }
        }
        try {
            return this.b.a(httpURLConnection.getResponseCode(), httpURLConnection);
        } finally {
            httpURLConnection.disconnect();
        }
    }
}
