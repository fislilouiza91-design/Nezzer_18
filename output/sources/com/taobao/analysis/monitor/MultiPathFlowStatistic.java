package com.taobao.analysis.monitor;

import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Monitor(module = "networkPrefer", monitorPoint = "MultiPathFlowMonitor")
public class MultiPathFlowStatistic extends StatObject {

    @Dimension(name = "date")
    public volatile String date;

    @Measure(name = "dayFlow")
    public volatile double dayFlowSize;

    @Dimension
    public volatile int flowType;

    @Dimension
    public volatile String ipList;
}
