package com.taobao.accs.net;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import com.taobao.accs.internal.AccsJobService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class JobHeartBeatMgt extends HeartbeatManager {
    public static final int DEAMON_JOB_ID = 2051;
    public static final int HB_JOB_ID = 2050;
    private static final long INTERVAL = 1200000;
    private int result;
    private JobScheduler scheduler;

    public JobHeartBeatMgt(Context context) {
        super(context);
    }

    public static void setPeriodic(Context context) {
        ((JobScheduler) context.getSystemService("jobscheduler")).schedule(new JobInfo.Builder(DEAMON_JOB_ID, new ComponentName(context.getPackageName(), AccsJobService.class.getName())).setPeriodic(INTERVAL).setRequiredNetworkType(1).build());
    }

    @Override // com.taobao.accs.net.HeartbeatManager
    public void setInner(int i12) {
        if (this.scheduler == null) {
            this.scheduler = (JobScheduler) this.mContext.getSystemService("jobscheduler");
        }
        long j12 = i12 * 1000;
        this.result = this.scheduler.schedule(new JobInfo.Builder(HB_JOB_ID, new ComponentName(this.mContext.getPackageName(), AccsJobService.class.getName())).setMinimumLatency(j12).setOverrideDeadline(j12).setRequiredNetworkType(1).build());
    }
}
