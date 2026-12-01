package com.taobao.tao.log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public enum LogCategory {
    CodeLog("CodeLog", 1),
    TraceEventLog("TraceEventLog", 2),
    SceneLog("SceneLog", 3),
    PageLog("PageLog", 4),
    EventLog("EventLog", 5),
    MetricLog("MetricLog", 6),
    SpanLog("SpanLog", 7);

    private int index;
    private String name;

    LogCategory(String str, int i) {
        this.name = str;
        this.index = i;
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }

    public static String getName(int i) {
        for (LogCategory logCategory : values()) {
            if (logCategory.getIndex() == i) {
                return logCategory.name;
            }
        }
        return null;
    }
}
