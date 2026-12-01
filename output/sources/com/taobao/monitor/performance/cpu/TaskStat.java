package com.taobao.monitor.performance.cpu;

import androidx.annotation.NonNull;
import com.taobao.ju.track.param.BaseParamBuilder;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class TaskStat implements Comparable<TaskStat> {
    public int bufferSize;
    public long id;
    public byte[] origin;
    public String name = "";
    public String stat = BaseParamBuilder.DIVIDER;
    public long utime = -1;
    public long stime = -1;
    public long cutime = -1;
    public long cstime = -1;
    public boolean newAddFlag = false;
    public long diffJiffy = -1;

    public long getJiffies() {
        return this.utime + this.stime + this.cutime + this.cstime;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull TaskStat taskStat) {
        long j12 = this.diffJiffy;
        long j13 = taskStat.diffJiffy;
        if (j12 > j13) {
            return -1;
        }
        return j12 == j13 ? 0 : 1;
    }
}
