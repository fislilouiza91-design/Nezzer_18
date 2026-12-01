package com.taobao.tao.messagekit.base.monitor.monitorthread.tasks;

import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.base.monitor.BaseMonitorDAO;
import com.taobao.tao.messagekit.core.utils.MsgLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class MonitorTask {
    public static final String NORMAL_REQ = "NORMAL";
    public static final String SHUTDOWN_REQ = "SHUTDOWN";
    private String TAG = "MonitorTask";
    protected String taskFlag = "NORMAL";

    public abstract void execute();

    public BaseMonitorDAO getDao(int i12) {
        return MsgRouter.getInstance().getMonitorManager().getDao(i12);
    }

    public String getTaskFlag() {
        return this.taskFlag;
    }

    public void mergeExecute() {
    }

    public void run() {
        try {
            execute();
        } catch (Exception e12) {
            MsgLog.e(this.TAG, "MonitorTask run error");
            e12.printStackTrace();
        }
    }

    public abstract int type();
}
