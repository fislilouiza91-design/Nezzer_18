package com.taobao.android.riverlogger.inspector;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
interface WebSocketCallback {
    void onSocketClose(int i12, String str);

    void onSocketError(String str);

    void onSocketMessage(String str);

    void onSocketOpen();
}
