package com.taobao.tao.log.statistics;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultTLogStatistics implements ITLogStatistics {
    private static final String TAG = "DefaultTLogStatistics";

    @Override // com.taobao.tao.log.statistics.ITLogStatistics
    public void event(String str, Map<String, String> map) {
        String string = map != null ? map.toString() : "";
        StringBuilder sb = new StringBuilder("TLog UT: eventName=");
        sb.append(str);
        sb.append(", data=");
        sb.append(string);
    }
}
