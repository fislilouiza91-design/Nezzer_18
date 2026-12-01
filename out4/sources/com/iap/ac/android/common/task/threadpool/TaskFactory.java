package com.iap.ac.android.common.task.threadpool;

import a8.a;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class TaskFactory implements ThreadFactory {
    private AtomicInteger mNewThreadCount = new AtomicInteger(1);
    private String mThreadNamePrefix;
    private int mThreadPriority;

    public TaskFactory(String str, int i) {
        this.mThreadNamePrefix = str;
        this.mThreadPriority = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mThreadNamePrefix);
        Thread thread = new Thread(runnable, a.c(this.mNewThreadCount, sb));
        thread.setPriority(this.mThreadPriority);
        return thread;
    }
}
