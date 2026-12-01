package com.taobao.orange.impl;

import android.text.TextUtils;
import com.taobao.orange.OConstant;
import com.taobao.orange.inner.INetConnection;
import com.taobao.orange.util.OrangeUtils;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class HurlNetConnection implements INetConnection {
    private HttpURLConnection httpURLConnection;
    private Map<String, String> params;

    @Override // com.taobao.orange.inner.INetConnection
    public void addHeader(String str, String str2) {
        this.httpURLConnection.addRequestProperty(str, str2);
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void connect() throws IOException {
        this.httpURLConnection.connect();
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void disconnect() {
        HttpURLConnection httpURLConnection = this.httpURLConnection;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public Map<String, List<String>> getHeadFields() {
        HttpURLConnection httpURLConnection = this.httpURLConnection;
        if (httpURLConnection == null) {
            return null;
        }
        return httpURLConnection.getHeaderFields();
    }

    @Override // com.taobao.orange.inner.INetConnection
    public String getResponse() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th2;
        InputStream inputStream;
        HttpURLConnection httpURLConnection = this.httpURLConnection;
        if (httpURLConnection == null) {
            return null;
        }
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int i12 = inputStream.read(bArr);
                            if (i12 == -1) {
                                String str = new String(byteArrayOutputStream.toByteArray(), OConstant.UTF_8);
                                OrangeUtils.close(inputStream);
                                OrangeUtils.close(byteArrayOutputStream);
                                return str;
                            }
                            byteArrayOutputStream.write(bArr, 0, i12);
                        }
                    } catch (IOException e12) {
                        throw e12;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    OrangeUtils.close(inputStream);
                    OrangeUtils.close(byteArrayOutputStream);
                    throw th2;
                }
            } catch (IOException e13) {
                throw e13;
            } catch (Throwable th4) {
                byteArrayOutputStream = null;
                th2 = th4;
                OrangeUtils.close(inputStream);
                OrangeUtils.close(byteArrayOutputStream);
                throw th2;
            }
        } catch (IOException e14) {
            byteArrayOutputStream = null;
            inputStream = null;
            throw e14;
        } catch (Throwable th5) {
            byteArrayOutputStream = null;
            th2 = th5;
            inputStream = null;
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public int getResponseCode() throws IOException {
        HttpURLConnection httpURLConnection = this.httpURLConnection;
        if (httpURLConnection == null) {
            return 0;
        }
        return httpURLConnection.getResponseCode();
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void openConnection(String str) throws IOException {
        String strEncodeQueryParams = OrangeUtils.encodeQueryParams(this.params, OConstant.UTF_8);
        StringBuilder sb2 = new StringBuilder(str);
        if (!TextUtils.isEmpty(strEncodeQueryParams)) {
            sb2.append('?');
            sb2.append(strEncodeQueryParams);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(sb2.toString()).openConnection();
        this.httpURLConnection = httpURLConnection;
        httpURLConnection.setConnectTimeout(5000);
        this.httpURLConnection.setReadTimeout(5000);
        this.httpURLConnection.setUseCaches(false);
        this.httpURLConnection.setDoInput(true);
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setBody(byte[] bArr) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(this.httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.flush();
        OrangeUtils.close(dataOutputStream);
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setMethod(String str) throws ProtocolException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.httpURLConnection.setRequestMethod(str);
        if ("POST".equalsIgnoreCase(str)) {
            this.httpURLConnection.setDoOutput(true);
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setParams(Map<String, String> map) {
        this.params = map;
    }
}
