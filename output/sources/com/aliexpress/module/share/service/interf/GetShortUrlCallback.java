package com.aliexpress.module.share.service.interf;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface GetShortUrlCallback {
    public static final int OTHER_ERROR = 99;

    void onFailed(int i12, String str);

    void onGetSuccess(String str);
}
