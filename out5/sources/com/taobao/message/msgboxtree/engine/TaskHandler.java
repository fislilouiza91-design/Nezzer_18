package com.taobao.message.msgboxtree.engine;

import com.taobao.message.common.inter.service.model.CallContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface TaskHandler<TD, CD> {
    void execute(Task<TD> task, TaskObserver<CD> taskObserver, ExecuteContext executeContext, CallContext callContext);
}
