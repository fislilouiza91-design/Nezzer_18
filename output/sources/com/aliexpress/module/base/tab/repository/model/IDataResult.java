package com.aliexpress.module.base.tab.repository.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/aliexpress/module/base/tab/repository/model/IDataResult;", "", "getResultError", "Lcom/aliexpress/module/base/tab/repository/model/ResultError;", "getStreamId", "", "isSuccess", "", "module-gop-channel_release"}, k = 1, mv = {1, 4, 2})
public interface IDataResult {
    @NotNull
    ResultError getResultError();

    @Nullable
    String getStreamId();

    boolean isSuccess();
}
