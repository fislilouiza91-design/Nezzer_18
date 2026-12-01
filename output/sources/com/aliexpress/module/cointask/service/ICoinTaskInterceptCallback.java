package com.aliexpress.module.cointask.service;

import androidx.annotation.Nullable;
import com.aliexpress.module.cointask.service.pojo.CoinTaskBean;
import jg.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface ICoinTaskInterceptCallback extends a {
    boolean handleResponse();

    @Override // jg.a
    /* synthetic */ boolean needShowErrorToast();

    @Override // jg.a
    /* synthetic */ void onFailed(int i12, String str, @Nullable Object obj);

    void onResponse(CoinTaskBean coinTaskBean);

    @Override // jg.a
    /* synthetic */ void onSuccess(@Nullable Object obj);
}
