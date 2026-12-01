package com.aliexpress.android.globalhouyiadapter.service.dxtool.getcoupon;

import com.aliexpress.service.task.task.BusinessResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public interface ReceiveCouponView {
    void handleResult(BusinessResult businessResult);

    void recoverLoadingStatus();

    void setLoadingStatus();
}
