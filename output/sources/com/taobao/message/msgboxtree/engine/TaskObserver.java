package com.taobao.message.msgboxtree.engine;

import com.taobao.message.common.inter.service.listener.DataInfo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface TaskObserver<T> {
    void onCompleted();

    void onData(T t7, DataInfo dataInfo);

    void onError(String str, String str2, Object obj);
}
