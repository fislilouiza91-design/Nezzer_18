package com.taobao.accs.connection;

import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.utl.ALog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class ConnectionService {
    private static final String TAG = "ConnectionService";
    protected IConnection conn;
    protected boolean isProxyConnection;

    public abstract IConnection getConnection(String str, AccsClientConfig accsClientConfig);

    public abstract boolean isProxyConnection();

    public void onBackground() {
    }

    public void onChannelConnectionChanged(boolean z12) {
    }

    public void onForeground() {
    }

    public void reset() {
        ALog.e(TAG, "reset", new Object[0]);
        this.conn = null;
    }
}
