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
            StringBuilder sb2 = new StringBuilder("PerformanceStat{bootType='");
            sb2.append(this.bootType);
            sb2.append("', downgradeType='");
            sb2.append(this.downgradeType);
            sb2.append("', monitorType='");
            sb2.append(this.monitorType);
            sb2.append("', requestCount='");
            sb2.append(this.requestCount);
            sb2.append("', persistCount='");
            sb2.append(this.persistCount);
            sb2.append("', restoreCount='");
            sb2.append(this.restoreCount);
            sb2.append("', persistTime='");
            sb2.append(this.persistTime);
            sb2.append("', restoreTime='");
            sb2.append(this.restoreTime);
            sb2.append("', ioTime='");
            return a.d(sb2, this.ioTime, "'}");
        }
    }
}
