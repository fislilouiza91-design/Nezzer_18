package com.taobao.orange.impl;

import android.os.RemoteException;
import anet.channel.request.ByteArrayEntry;
import anetwork.channel.aidl.Connection;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.entity.j;
import anetwork.channel.k;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.inner.INetConnection;
import com.taobao.orange.util.OrangeUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import y3.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TBNetConnection implements INetConnection {
    private Connection connection;
    private a network;
    private Map<String, String> params;
    private k request;

    @Override // com.taobao.orange.inner.INetConnection
    public void addHeader(String str, String str2) {
        k kVar = this.request;
        if (kVar != null) {
            kVar.addHeader(str, str2);
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void connect() throws IOException {
        this.connection = this.network.b(this.request);
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void disconnect() {
        try {
            Connection connection = this.connection;
            if (connection != null) {
                connection.cancel();
            }
        } catch (RemoteException unused) {
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public Map<String, List<String>> getHeadFields() {
        Connection connection = this.connection;
        if (connection == null) {
            return null;
        }
        try {
            return connection.getConnHeadFields();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public String getResponse() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        ParcelableInputStream inputStream;
        RemoteException e;
        Connection connection = this.connection;
        if (connection == null) {
            return null;
        }
        try {
            inputStream = connection.getInputStream();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                            th = th;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (RemoteException unused) {
                                }
                            }
                            OrangeUtils.close(byteArrayOutputStream);
                            throw th;
                        }
                        String str = new String(byteArrayOutputStream.toByteArray(), OConstant.UTF_8);
                        try {
                            inputStream.close();
                        } catch (RemoteException unused2) {
                        }
                        OrangeUtils.close(byteArrayOutputStream);
                        return str;
                    } catch (RemoteException e2) {
                        e = e2;
                        throw new IOException(e);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (RemoteException e3) {
                byteArrayOutputStream = null;
                e = e3;
            } catch (Throwable th3) {
                byteArrayOutputStream = null;
                th = th3;
            }
        } catch (RemoteException e4) {
            byteArrayOutputStream = null;
            e = e4;
            inputStream = null;
        } catch (Throwable th4) {
            byteArrayOutputStream = null;
            th = th4;
            inputStream = null;
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public int getResponseCode() throws IOException {
        Connection connection = this.connection;
        if (connection == null) {
            return 0;
        }
        try {
            return connection.getStatusCode();
        } catch (RemoteException e) {
            throw new IOException(e);
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void openConnection(String str) throws IOException {
        this.network = new a(GlobalOrange.context, 1);
        j jVar = new j(str);
        this.request = jVar;
        jVar.g = OConstant.UTF_8;
        jVar.i();
        this.request.b();
        Map<String, String> map = this.params;
        if (map == null || map.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : this.params.entrySet()) {
            arrayList.add(new anetwork.channel.entity.k(entry.getKey(), entry.getValue()));
        }
        this.request.d(arrayList);
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setBody(byte[] bArr) throws IOException {
        k kVar = this.request;
        if (kVar != null) {
            kVar.h(new ByteArrayEntry(bArr));
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setMethod(String str) throws ProtocolException {
        k kVar = this.request;
        if (kVar != null) {
            kVar.setMethod(str);
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setParams(Map<String, String> map) {
        this.params = map;
    }
}
