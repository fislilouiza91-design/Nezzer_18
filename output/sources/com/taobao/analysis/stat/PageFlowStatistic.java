package com.taobao.analysis.stat;

import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Monitor(module = "networkPrefer", monitorPoint = "pageAvgFlow")
public class PageFlowStatistic extends StatObject {

    @Dimension
    public String f_activityname;

    @Measure
    public long f_downstream;

    @Measure
    public long f_pageReqCount;

    @Measure
    public long f_staytime;

    @Measure
    public long f_upstream;

    public PageFlowStatistic(String str, long j12, long j13, long j14, long j15) {
        this.f_activityname = str;
        this.f_upstream = j12;
        this.f_downstream = j13;
        this.f_pageReqCount = j14;
        this.f_staytime = j15;
    }
}
