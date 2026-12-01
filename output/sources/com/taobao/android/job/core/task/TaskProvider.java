package com.taobao.android.job.core.task;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface TaskProvider<T, R> {
    Task<T, R> provideTask(T t7);
}
