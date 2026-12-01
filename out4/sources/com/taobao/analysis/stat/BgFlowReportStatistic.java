package com.taobao.analysis.stat;

import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;
import com.taobao.analysis.scene.SceneIdentifier;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Monitor(module = "networkPrefer", monitorPoint = "BgFlowReportMonitor")
public class BgFlowReportStatistic extends StatObject {

    @Measure
    public int connectCount;

    @Dimension
    public String connectCountList;

    @Dimension
    public int deviceLevel = SceneIdentifier.getDeviceLevel();

    @Dimension
    public String durationList;

    @Measure
    public int flowCount;

    @Measure
    public double flowSize;

    @Measure
    public double flowTime;

    @Dimension
    public String ipList;

    @Dimension
    public int timePeriod;

    public BgFlowReportStatistic(String str, String str2, String str3, double d, double d2, int i, int i2, int i3) {
        this.connectCountList = str;
        this.durationList = str2;
        this.flowSize = d;
        this.flowTime = d2;
        this.flowCount = i;
        this.ipList = str3;
        this.timePeriod = i2;
        this.connectCount = i3;
    }
}
