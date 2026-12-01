package com.taobao.message.kit.network;

import com.taobao.message.kit.result.Result;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public interface IResponseListener<T> {
    void onResponse(Result<T> result);
}
