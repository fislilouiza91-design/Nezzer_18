package com.taobao.downloader.adpater;

import com.taobao.downloader.download.IDownloader;
import com.taobao.downloader.request.Param;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface DownloadFactory {
    IDownloader getDownloader(Param param);
}
