package anet.channel.statist;

import y2.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Monitor(module = "networkPrefer", monitorPoint = "standby_session")
public class StandbySessionStat extends StatObject {

    @Measure
    public long duration;

    @Dimension
    public String errorIp;

    @Dimension
    public String errorProtocol;

    @Dimension
    public String host;

    @Dimension
    public int reasonType;

    @Dimension
    public int result;

    @Dimension
    public int retryCount;
    public long standbyCreateTime;

    @Dimension
    public String standbyIp;

    @Dimension
    public int standbyIpSourceType;

    @Dimension
    public String standbyProtocol;

    public StandbySessionStat() {
    }

    public void finishStandby(int i10) {
        this.duration = System.currentTimeMillis() - this.standbyCreateTime;
        this.result = i10;
        a.f17057a.commitStat(this);
    }

    public StandbySessionStat(String str) {
        this.host = str;
    }
}
