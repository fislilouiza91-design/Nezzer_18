package com.taobao.downloader.request;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface DownloadListener {

    public interface NetworkLimitCallback {
        void hasChangeParams(boolean z12);
    }

    void onDownloadError(String str, int i12, String str2);

    void onDownloadFinish(String str, String str2);

    void onDownloadProgress(int i12);

    void onDownloadStateChange(String str, boolean z12);

    void onFinish(boolean z12);

    void onNetworkLimit(int i12, Param param, NetworkLimitCallback networkLimitCallback);
}
