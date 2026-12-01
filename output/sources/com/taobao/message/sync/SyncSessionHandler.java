package com.taobao.message.sync;

import com.taobao.message.sync.common.TaskContext;
import com.taobao.message.sync.util.SyncReqScene;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface SyncSessionHandler {
    boolean syncSession(int i12, int i13, String str, TaskContext taskContext, SyncReqScene syncReqScene);
}
