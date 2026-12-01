package com.taobao.message.kit.provider.listener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface FileUpdateListener {
    void onError(String str, String str2);

    void onFinish(String str);

    void onProgress(int i12);
}
