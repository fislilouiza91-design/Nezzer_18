package com.taobao.phenix.request;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ImageFlowMonitor {
    int getMinimumScheduleTime2StatWaitSize();

    void onCancel(ImageStatistics imageStatistics);

    void onFail(ImageStatistics imageStatistics, Throwable th2);

    void onStart(ImageStatistics imageStatistics);

    void onSuccess(ImageStatistics imageStatistics);
}
