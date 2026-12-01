package com.taobao.android.job.core.task;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface TaskFactory<T, R> {
    Task<T, R> newRunner(Task<T, R> task);
}
