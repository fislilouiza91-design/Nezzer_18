package com.taobao.analysis.flow;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Flow {
    public String activityName;
    public long downstream;
    public long enterPagePoint;
    public boolean isBackground;
    public int netType;
    public long pageStayTimes;
    public String refer;
    public long reqCount;
    public long upstream;
    public String url;

    public Flow() {
    }

    public Flow(String str, String str2, String str3, boolean z12, int i12, long j12, long j13) {
        this.refer = str;
        this.activityName = str2;
        this.url = str3;
        this.isBackground = z12;
        this.netType = i12;
        this.upstream = j12;
        this.downstream = j13;
    }

    public Flow(String str, String str2, String str3, boolean z12, long j12, long j13) {
        this.refer = str;
        this.activityName = str2;
        this.url = str3;
        this.isBackground = z12;
        this.upstream = j12;
        this.downstream = j13;
    }
}
