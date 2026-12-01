package com.taobao.metrickit.collector;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ICollector<CollectResult> {
    @NonNull
    CollectResult doCollect(int i12, Map<String, ?> map);

    int[] getInputEvents();

    void onForceClosed();

    void onInputEvent(int i12, Map<String, ?> map);
}
