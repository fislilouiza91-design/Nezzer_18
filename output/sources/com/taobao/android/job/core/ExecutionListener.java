package com.taobao.android.job.core;

import com.taobao.android.job.core.task.ExecutionResult;
import com.taobao.android.job.core.task.Task;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface ExecutionListener<T, R> {
    void onError(Task<T, R> task, ExecutionResult<T, R> executionResult, Throwable th2);

    void onSuccess(Task<T, R> task, ExecutionResult<T, R> executionResult);
}
