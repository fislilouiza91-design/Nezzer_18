package com.taobao.accs.ut.monitor;

import anet.channel.statist.Dimension;
import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import com.taobao.accs.utl.BaseMonitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Monitor(module = "accs", monitorPoint = "data_receive")
public class DataReceiveMonitor extends BaseMonitor {

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long ackTime;
    public long endGzipTime;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long gzipTime;

    @Dimension
    public boolean oriGzip;

    @Measure(constantValue = 0.0d, max = 600000.0d, min = 0.0d)
    public long parseTime;
    public long receiveTime;
    public long recordIdTime;

    @Measure(constantValue = 0.0d, max = 60000.0d, min = 0.0d)
    public long recordTime;
    public long reportAckTime;

    @Measure(constantValue = 0.0d, max = 600000.0d, min = 0.0d)
    public long scheduledTime;

    @Dimension
    public String serviceId;
    public long startGzipTime;
    public long startParseTime;

    @Measure(constantValue = 0.0d, max = 600000.0d, min = 0.0d)
    public long totalTime;

    private long computeTime(long j12, long j13) {
        if (j12 <= 0 || j13 <= 0) {
            return 0L;
        }
        return j13 - j12;
    }

    @Override // com.taobao.accs.utl.BaseMonitor, anet.channel.statist.StatObject
    public boolean beforeCommit() {
        this.scheduledTime = computeTime(this.receiveTime, this.startParseTime);
        this.parseTime = computeTime(this.startParseTime, this.startGzipTime);
        this.gzipTime = computeTime(this.startGzipTime, this.endGzipTime);
        this.recordTime = computeTime(this.endGzipTime, this.recordIdTime);
        this.ackTime = computeTime(this.recordIdTime, this.reportAckTime);
        this.totalTime = computeTime(this.receiveTime, this.reportAckTime);
        return super.beforeCommit();
    }
}
