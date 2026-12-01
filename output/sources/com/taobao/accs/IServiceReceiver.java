package com.taobao.accs;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IServiceReceiver {
    void onBind(String str, int i12);

    void onData(String str, String str2, String str3, byte[] bArr);

    void onResponse(String str, String str2, int i12, byte[] bArr);

    void onSendData(String str, String str2, int i12);

    void onUnbind(String str, int i12);
}
