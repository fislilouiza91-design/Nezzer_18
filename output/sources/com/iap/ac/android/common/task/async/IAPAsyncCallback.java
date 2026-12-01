package com.iap.ac.android.common.task.async;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IAPAsyncCallback<T> {
    void onFailure(Exception exc);

    void onSuccess(@Nullable T t7);
}
