package com.taobao.monitor.impl.data.battery;

import android.content.Intent;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.data.traffic.TrafficTracker;
import com.taobao.monitor.impl.util.BatteryCanaryUtil;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.performance.cpu.LinuxTaskTracker;
import com.taobao.monitor.performance.cpu.TaskStat;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class BatteryRecorder {
    private static final String TAG = "BatteryRecorder";
    private long mLastChangeStatsUpTime;
    private boolean mNeedUpload;
    private TaskStat mProcStat;
    private final LinuxTaskTracker mProcessCpuTracker = new LinuxTaskTracker(Global.instance().context().getPackageName());
    private long mStartTime = GlobalStats.processStartTime;
    private String mType;
    private long[] traffic;

    public BatteryRecorder(boolean z12, String str) {
        this.mNeedUpload = z12;
        this.mType = str;
    }

    private boolean checkTraffic(long[] jArr, long[] jArr2) {
        return jArr != null && jArr.length == 2 && jArr[0] > 0 && jArr[1] > 0 && jArr2 != null && jArr2.length == 2 && jArr2[0] > 0 && jArr2[1] > 0;
    }

    private void saveTopThread2Procedure(List<TaskStat> list) {
        if (list == null) {
            return;
        }
        Collections.sort(list);
        for (int i12 = 0; i12 < 8; i12++) {
            DataLoggerUtils.log(TAG, Long.valueOf(list.get(i12).diffJiffy));
        }
    }

    public long lastNoteTime() {
        long j12 = this.mLastChangeStatsUpTime;
        return j12 == 0 ? this.mStartTime : j12;
    }

    public void onNote(String str) {
        long[] jArr;
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        TaskStat taskStatOf = this.mProcessCpuTracker.of();
        Intent batteryIntentImmediately = BatteryCanaryUtil.getBatteryIntentImmediately(Global.instance().context());
        long[] flowBean = TrafficTracker.getFlowBean();
        if (taskStatOf != null) {
            BatteryDumper type = BatteryDumper.Builder().setFlag(str).setType(this.mType);
            long j12 = this.mLastChangeStatsUpTime;
            if (j12 == 0) {
                j12 = GlobalStats.processStartTime;
            }
            BatteryDumper batteryTemp = type.setDuration(jCurrentTimeMillis - j12).setProcStat(LinuxTaskTracker.diff(this.mProcStat, taskStatOf)).setBatteryTemp(batteryIntentImmediately == null ? -1.0f : batteryIntentImmediately.getIntExtra("temperature", -1) / 10.0f);
            if (checkTraffic(this.traffic, flowBean)) {
                long j13 = flowBean[0];
                long[] jArr2 = this.traffic;
                jArr = new long[]{j13 - jArr2[0], flowBean[1] - jArr2[1]};
            } else {
                jArr = flowBean;
            }
            batteryTemp.setTraffic(jArr).dump();
        }
        this.mLastChangeStatsUpTime = jCurrentTimeMillis;
        this.mProcStat = taskStatOf;
        this.traffic = flowBean;
    }

    public void onStart() {
        long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
        this.mLastChangeStatsUpTime = jCurrentTimeMillis;
        this.mStartTime = jCurrentTimeMillis;
        this.mProcStat = this.mProcessCpuTracker.of();
        this.traffic = TrafficTracker.getFlowBean();
    }
}
