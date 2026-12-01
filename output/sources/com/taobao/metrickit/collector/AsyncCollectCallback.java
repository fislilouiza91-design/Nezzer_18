package com.taobao.metrickit.collector;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface AsyncCollectCallback<CollectResult> {
    void onFail(String str);

    void onStage(String str, @Nullable Map<String, Object> map);

    void onSuccess(CollectResult collectresult);
}
