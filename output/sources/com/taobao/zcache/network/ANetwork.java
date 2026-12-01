package com.taobao.zcache.network;

import android.os.RemoteException;
import anetwork.channel.aidl.Connection;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.entity.j;
import com.taobao.zcache.Error;
import com.taobao.zcache.NetworkAdaptor;
import com.taobao.zcache.NetworkRequest;
import com.taobao.zcache.ZCache;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import y3.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class ANetwork extends NetworkAdaptor {
    private final Connection connection;

    public ANetwork(NetworkRequest networkRequest) {
        a aVar = new a(ZCache.getContext(), 1);
        j jVar = new j(networkRequest.getUrl());
        if (DownloadTask.useCustomBizId) {
            jVar.f4893f = 2;
            jVar.f4898k = networkRequest.getBizId();
        } else {
            jVar.f4898k = "ZCache";
        }
        if (networkRequest.getTimeout() > 0) {
            jVar.f4896i = networkRequest.getTimeout() * 1000;
        }
        jVar.f4889b = true;
        jVar.f4891d = "GET";
        if (networkRequest.getHeader() != null) {
            for (Map.Entry<String, String> entry : networkRequest.getHeader().entrySet()) {
                jVar.addHeader(entry.getKey(), entry.getValue());
            }
        }
        if (networkRequest.getTraceId() != null) {
            try {
                jVar.c("f-pTraceId", networkRequest.getTraceId());
            } catch (Exception unused) {
            }
        }
        this.connection = aVar.b(jVar);
    }

    @Override // com.taobao.zcache.NetworkAdaptor
    public String getHeaderField(String str) {
        Map<String, List<String>> originHeaderFields;
        if (str == null || (originHeaderFields = getOriginHeaderFields()) == null) {
            return null;
        }
        String lowerCase = str.toLowerCase();
        for (Map.Entry<String, List<String>> entry : originHeaderFields.entrySet()) {
            String key = entry.getKey();
            if (key != null && lowerCase.contentEquals(key.toLowerCase())) {
                List<String> value = entry.getValue();
                if (value == null || value.size() <= 0) {
                    break;
                    break;
                }
                return value.get(0);
            }
        }
        return null;
    }

    @Override // com.taobao.zcache.NetworkAdaptor
    public InputStream getInputStream() {
        try {
            ParcelableInputStream inputStream = this.connection.getInputStream();
            if (inputStream == null) {
                return null;
            }
            return new StreamWrapper(inputStream);
        } catch (RemoteException e12) {
            setExceptionError(-5, e12);
            return null;
        }
    }

    @Override // com.taobao.zcache.NetworkAdaptor
    public Map<String, List<String>> getOriginHeaderFields() {
        try {
            return this.connection.getConnHeadFields();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // com.taobao.zcache.NetworkAdaptor
    public int getStatusCode() {
        try {
            int statusCode = this.connection.getStatusCode();
            if (statusCode < 0) {
                this.error = new Error(statusCode, "NetworkSDK Error");
            }
            return statusCode;
        } catch (RemoteException | NullPointerException e12) {
            setExceptionError(-4, e12);
            return 0;
        }
    }

    public static class StreamWrapper extends InputStream {
        private final ParcelableInputStream stream;

        public StreamWrapper(ParcelableInputStream parcelableInputStream) {
            this.stream = parcelableInputStream;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            try {
                return this.stream.available();
            } catch (RemoteException e12) {
                throw new IOException(e12.getMessage(), e12);
            }
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                this.stream.close();
            } catch (RemoteException e12) {
                throw new IOException(e12.getMessage(), e12);
            }
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            try {
                return this.stream.readByte();
            } catch (RemoteException e12) {
                throw new IOException(e12.getMessage(), e12);
            }
        }

        @Override // java.io.InputStream
        public long skip(long j12) throws IOException {
            try {
                return this.stream.skip((int) j12);
            } catch (RemoteException e12) {
                throw new IOException(e12.getMessage(), e12);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) throws IOException {
            try {
                return this.stream.read(bArr);
            } catch (RemoteException e12) {
                throw new IOException(e12.getMessage(), e12);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i12, int i13) throws IOException {
            try {
                return this.stream.readBytes(bArr, i12, i13);
            } catch (RemoteException e12) {
                throw new IOException(e12.getMessage(), e12);
            }
        }
    }
}
