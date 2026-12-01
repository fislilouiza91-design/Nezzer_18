package com.taobao.weaver.prefetch;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface PrefetchHandler {
    WMLPrefetchDecision isSupported(String str, Map<String, Object> map);

    String prefetchData(String str, Map<String, Object> map, PrefetchDataCallback prefetchDataCallback);
}
