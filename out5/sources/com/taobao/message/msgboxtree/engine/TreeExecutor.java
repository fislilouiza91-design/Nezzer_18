package com.taobao.message.msgboxtree.engine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.message.common.inter.service.model.CallContext;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface TreeExecutor {
    <T> void execute(@NonNull Task task, @Nullable TaskObserver<T> taskObserver, long j, @NonNull CallContext callContext);

    <T> void execute(@NonNull Task task, @Nullable TaskObserver<T> taskObserver, @NonNull CallContext callContext);
}
