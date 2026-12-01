package com.taobao.message.msgboxtree.engine;

import androidx.annotation.NonNull;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.monitor.trace.interf.IMSpan;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ExecuteContext {
    @NonNull
    IMSpan getSpan();

    ExecuteStore getStore();

    <T> void invoke(Task task, TaskObserver<T> taskObserver, CallContext callContext);

    <T> void next(TaskObserver<T> taskObserver);
}
