package com.iap.ac.android.common.task.pipeline;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface PipeLine {
    void addTask(Runnable runnable, String str);

    void addTask(Runnable runnable, String str, int i12);

    void setExecutor(Executor executor);

    void start();

    void stop();
}
