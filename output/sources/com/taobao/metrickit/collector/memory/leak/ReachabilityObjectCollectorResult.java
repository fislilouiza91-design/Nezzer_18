package com.taobao.metrickit.collector.memory.leak;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReachabilityObjectCollectorResult {
    private List<KeyedWeakReference> leakObjList;
    private long statsCollectTime;

    public ReachabilityObjectCollectorResult() {
    }

    public List<KeyedWeakReference> getLeakObjList() {
        return this.leakObjList == null ? new ArrayList() : new ArrayList(this.leakObjList);
    }

    public long getStatsCollectTime() {
        return this.statsCollectTime;
    }

    public ReachabilityObjectCollectorResult(long j12, List<KeyedWeakReference> list) {
        this.statsCollectTime = j12;
        this.leakObjList = list;
    }
}
