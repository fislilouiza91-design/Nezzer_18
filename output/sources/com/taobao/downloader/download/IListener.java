package com.taobao.downloader.download;

import com.taobao.downloader.request.task.SingleTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IListener {
    void onProgress(long j12);

    void onResult(SingleTask singleTask);
}
