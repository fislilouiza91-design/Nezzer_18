package com.aliexpress.turtle.perf.pojo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class OnceTime {
    public static long DEFAULT_TIME = -1;
    protected String component;
    protected String componentName;
    protected boolean hasSet;
    protected long time;
    protected String timeFrame;

    public static class Component {
        public static String Activity = "Activity";
        public static String Application = "Application";
    }

    public OnceTime(String str, String str2, boolean z12, long j12) {
        this.component = str;
        this.timeFrame = str2;
        this.hasSet = z12;
        this.time = j12;
    }

    public String getComponentName() {
        return this.componentName;
    }

    public long getTime() {
        return this.time;
    }

    public String getTimeFrame() {
        return this.timeFrame;
    }

    public boolean isHasSet() {
        return this.hasSet;
    }

    public void setComponentName(String str) {
        this.componentName = str;
    }

    public void setHasSet(boolean z12) {
        this.hasSet = z12;
    }

    public void setTime(long j12) {
        this.time = j12;
    }

    public void setTimeFrame(String str) {
        this.timeFrame = str;
    }
}
