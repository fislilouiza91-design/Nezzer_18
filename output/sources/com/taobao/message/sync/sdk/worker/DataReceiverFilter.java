package com.taobao.message.sync.sdk.worker;

import com.taobao.message.sync.sdk.model.BaseSyncModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface DataReceiverFilter {
    BaseSyncModel filter(BaseSyncModel baseSyncModel);
}
