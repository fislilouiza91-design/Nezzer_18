package com.taobao.analysis.v3;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface FalcoMetrics {
    void onCommit(String str, String str2, Map<String, Double> map, Map<String, String> map2);

    void onRegister(String str, String str2, Set<String> set, Set<String> set2);
}
