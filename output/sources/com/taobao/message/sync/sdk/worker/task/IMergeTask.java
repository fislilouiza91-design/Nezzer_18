package com.taobao.message.sync.sdk.worker.task;

import com.taobao.message.sync.sdk.worker.task.IMergeTask;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IMergeTask<T extends IMergeTask> {
    void mergeTask(T t7);
}
