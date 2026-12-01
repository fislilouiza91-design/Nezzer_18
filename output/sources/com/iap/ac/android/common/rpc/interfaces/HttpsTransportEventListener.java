package com.iap.ac.android.common.rpc.interfaces;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface HttpsTransportEventListener {
    void onConnect(HttpsURLConnection httpsURLConnection) throws SSLException;
}
