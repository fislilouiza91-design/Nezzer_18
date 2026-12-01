package com.taobao.downloader.adpater;

import com.taobao.downloader.request.DownloadRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface CloundConfigAdapter {
    String getConfig(String str);

    DownloadRequest make(String str);
}
