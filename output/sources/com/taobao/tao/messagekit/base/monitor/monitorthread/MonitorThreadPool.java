package com.taobao.tao.messagekit.base.monitor.monitorthread;

import com.taobao.tao.messagekit.base.monitor.monitorthread.tasks.MonitorTask;
import com.taobao.tao.messagekit.base.monitor.monitorthread.tasks.ShutdownMonitorTask;
import com.taobao.tao.messagekit.core.utils.MsgLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MonitorThreadPool extends Thread {
    protected static String TAG = "MonitorThreadPool";
    protected MonitorTaskExecutor mMonitorTaskExecutor;
    private volatile boolean monitorTerminated;
    private volatile boolean shuttingDown;

    public static class SingletonHolder {
        private static MonitorThreadPool instance = new MonitorThreadPool(MonitorThreadPool.TAG);

        private SingletonHolder() {
        }
    }

    public static MonitorThreadPool getReportProcessor() {
        return SingletonHolder.instance;
    }

    public boolean isTerminated() {
        return this.monitorTerminated;
    }

    public void putMonitorTask(MonitorTask monitorTask, boolean z12) {
        putMonitorTask(monitorTask, z12, false);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        MsgLog.i(TAG, "run start");
        try {
            this.mMonitorTaskExecutor.run();
            MsgLog.i(TAG, "arriveMonitor is terminated");
        } catch (InterruptedException unused) {
            MsgLog.e(TAG, "tasksToExecute take error");
            MsgLog.i(TAG, "arriveMonitor is terminated");
        } finally {
            MsgLog.i(TAG, "arriveMonitor is terminated");
            this.monitorTerminated = true;
        }
    }

    public void setMessageSyncExecuteMode(MonitorTaskExecutor.MonitorProcessExecuteMode monitorProcessExecuteMode) {
        MonitorTaskExecutor monitorTaskExecutor = this.mMonitorTaskExecutor;
        if (monitorTaskExecutor != null) {
            monitorTaskExecutor.setMonitorExecuteMode(monitorProcessExecuteMode);
        }
    }

    public void shutDown() throws InterruptedException {
        this.shuttingDown = true;
        this.mMonitorTaskExecutor.putTaskLast(new ShutdownMonitorTask(MonitorTask.SHUTDOWN_REQ));
    }

    private MonitorThreadPool(String str) {
        this.mMonitorTaskExecutor = null;
        setName(str);
        this.mMonitorTaskExecutor = new MonitorTaskExecutor();
    }

    public void putMonitorTask(MonitorTask monitorTask, boolean z12, boolean z13) {
        MsgLog.d(TAG, "putMessageTask, type=", monitorTask == null ? null : Integer.valueOf(monitorTask.type()));
        if (monitorTask != null) {
            if (z13 || !(this.shuttingDown || isTerminated())) {
                try {
                    if (z12) {
                        this.mMonitorTaskExecutor.putTaskFirst(monitorTask);
                    } else {
                        this.mMonitorTaskExecutor.putTaskLast(monitorTask);
                    }
                } catch (InterruptedException e12) {
                    MsgLog.e(TAG, e12, "putMessageTask error: ");
                }
            }
        }
    }

    public MonitorThreadPool(Object obj) {
        this.mMonitorTaskExecutor = null;
    }
}
