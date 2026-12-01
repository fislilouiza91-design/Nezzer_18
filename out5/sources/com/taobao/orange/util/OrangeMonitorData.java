package com.taobao.orange.util;

import a50.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class OrangeMonitorData {
    public PerformanceStat performance = new PerformanceStat();

    public class PerformanceStat {
        public boolean bootType;
        public int downgradeType;
        public long ioTime;
        public int monitorType;
        public int persistCount;
        public long persistTime;
        public int requestCount;
        public int restoreCount;
        public long restoreTime;

        public PerformanceStat() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PerformanceStat{bootType='");
            sb.append(this.bootType);
            sb.append("', downgradeType='");
            sb.append(this.downgradeType);
            sb.append("', monitorType='");
            sb.append(this.monitorType);
            sb.append("', requestCount='");
            sb.append(this.requestCount);
            sb.append("', persistCount='");
            sb.append(this.persistCount);
            sb.append("', restoreCount='");
            sb.append(this.restoreCount);
            sb.append("', persistTime='");
            sb.append(this.persistTime);
            sb.append("', restoreTime='");
            sb.append(this.restoreTime);
            sb.append("', ioTime='");
            return a.d(sb, this.ioTime, "'}");
        }
    }
}
