package com.taobao.downloader.request.task;

import com.taobao.downloader.download.IListener;
import com.taobao.downloader.request.DownloadListener;
import com.taobao.downloader.request.Param;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface TaskListener extends IListener {
    void onDownloadStateChange(String str, boolean z);

    void onNetworkLimit(int i, Param param, DownloadListener.NetworkLimitCallback networkLimitCallback);
}
