package com.taobao.tao.messagekit.base.monitor;

import android.os.Handler;
import android.os.Looper;
import com.taobao.tao.messagekit.base.MsgRouter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MonitorTimerManager {
    public static final int REPORT_IGNORE = 0;
    public static final int REPORT_IMMEDIATELY = -1;
    public long deadLineTime = 0;
    private Handler mHandler = new Handler(Looper.getMainLooper());
    private Runnable mRunnable = new Runnable() { // from class: com.taobao.tao.messagekit.base.monitor.MonitorTimerManager.1
        @Override // java.lang.Runnable
        public void run() {
            MonitorTimerManager.this.reportImmediately();
        }
    };
    private int sysCode;

    public MonitorTimerManager(int i) {
        this.sysCode = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportImmediately() {
        this.mHandler.removeCallbacks(this.mRunnable);
        MsgRouter.getInstance().getMonitorManager().putMonitorReportTask(this.sysCode, false);
        this.deadLineTime = 0L;
    }

    public synchronized boolean decideMonitorTimerPolicy(long j, Runnable runnable) {
        if (0 == j) {
            return false;
        }
        try {
            if (-1 == j) {
                if (runnable != null) {
                    runnable.run();
                }
                reportImmediately();
                return true;
            }
            if (runnable != null) {
                runnable.run();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = jCurrentTimeMillis + j;
            long j3 = this.deadLineTime;
            if (j3 > 0 && jCurrentTimeMillis < j3 && j3 < j2) {
                return false;
            }
            this.mHandler.removeCallbacks(this.mRunnable);
            this.mHandler.postDelayed(this.mRunnable, j);
            this.deadLineTime = j2;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
