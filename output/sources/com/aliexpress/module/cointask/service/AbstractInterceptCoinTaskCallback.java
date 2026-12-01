package com.aliexpress.module.cointask.service;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public abstract class AbstractInterceptCoinTaskCallback implements ICoinTaskInterceptCallback {
    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback
    public final boolean handleResponse() {
        return true;
    }

    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback, jg.a
    public final boolean needShowErrorToast() {
        return false;
    }

    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback, jg.a
    public abstract /* synthetic */ void onFailed(int i12, String str, @Nullable Object obj);

    @Override // com.aliexpress.module.cointask.service.ICoinTaskInterceptCallback, jg.a
    public final void onSuccess(Object obj) {
    }
}
