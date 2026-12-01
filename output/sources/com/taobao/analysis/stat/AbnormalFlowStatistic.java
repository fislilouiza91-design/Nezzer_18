package com.taobao.analysis.stat;

import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;
import aq0.a0;
import com.taobao.analysis.flow.AbnormalReferFlow;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Monitor(module = "networkPrefer", monitorPoint = "AbnormalFlowMonitor")
public class AbnormalFlowStatistic extends StatObject {

    @Dimension
    public String abnormalFlag = "abnormalUser";

    @Dimension
    public volatile String activityName;

    @Measure
    public double bgDataSize;

    @Dimension
    public String bgUrl;

    @Dimension
    public volatile long currentTime;

    @Measure
    public double fgDataSize;

    @Dimension
    public String fgUrl;

    @Dimension
    public int flowType;

    @Dimension
    public volatile String refer;

    @Measure
    public double useTime;

    public AbnormalFlowStatistic(String str, String str2, AbnormalReferFlow.AbnormalFlow abnormalFlow, long j12, int i12, double d12) {
        this.flowType = i12;
        this.currentTime = j12;
        this.useTime = d12;
        this.refer = str;
        this.activityName = str2;
        this.bgDataSize = abnormalFlow.bgDataSize;
        this.fgDataSize = abnormalFlow.fgDataSize;
        this.bgUrl = "";
        this.fgUrl = "";
        for (Map.Entry<String, Integer> entry : abnormalFlow.fgUrlList.entrySet()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.fgUrl);
            sb2.append("[(reqCount:");
            sb2.append(entry.getValue());
            sb2.append(")");
            this.fgUrl = a0.b(sb2, entry.getKey(), "]");
        }
        for (Map.Entry<String, Integer> entry2 : abnormalFlow.bgUrlList.entrySet()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.bgUrl);
            sb3.append("[(reqCount:");
            sb3.append(entry2.getValue());
            sb3.append(")");
            this.bgUrl = a0.b(sb3, entry2.getKey(), "]");
        }
    }
}
