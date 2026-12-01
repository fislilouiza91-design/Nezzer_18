package com.taobao.message.sync.sdk.worker.task;

import com.taobao.message.sync.sdk.worker.task.IMergeTaskV2;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface IMergeTaskV2<T extends IMergeTaskV2> extends IMergeTask<T> {
    boolean isTaskSupportMerge();
}
