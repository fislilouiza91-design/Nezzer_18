package com.taobao.message.kit.provider;

import com.taobao.message.kit.provider.listener.FileDownloadListener;
import com.taobao.message.kit.provider.listener.FileUpdateListener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface FileSyncProvider {
    void downloadFile(String str, String str2, FileDownloadListener fileDownloadListener);

    void uploadFile(int i12, String str, FileUpdateListener fileUpdateListener);
}
