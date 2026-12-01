package com.taobao.message.sync;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ReInitHandler {

    public interface Callback {
        void onCompleted();

        void onError(String str, String str2, String str3);
    }

    void reInit(int i12, int i13, String str, String str2, Callback callback);
}
