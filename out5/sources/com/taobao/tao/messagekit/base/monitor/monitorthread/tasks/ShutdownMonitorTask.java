package com.taobao.tao.messagekit.base.monitor.monitorthread.tasks;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ShutdownMonitorTask extends MonitorTask {
    public ShutdownMonitorTask(String str) {
        this.taskFlag = str;
    }

    @Override // com.taobao.tao.messagekit.base.monitor.monitorthread.tasks.MonitorTask
    public void execute() {
    }

    @Override // com.taobao.tao.messagekit.base.monitor.monitorthread.tasks.MonitorTask
    public int type() {
        return 0;
    }
}
