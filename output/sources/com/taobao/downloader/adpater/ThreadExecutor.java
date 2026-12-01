package com.taobao.downloader.adpater;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface ThreadExecutor {
    void execute(Runnable runnable, boolean z12);

    void postDelayed(Runnable runnable, long j12);
}
