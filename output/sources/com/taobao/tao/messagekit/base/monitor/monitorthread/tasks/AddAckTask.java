package com.taobao.tao.messagekit.base.monitor.monitorthread.tasks;

import com.taobao.tao.messagekit.base.monitor.IMonitorInfo;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AddAckTask extends MonitorTask {
    private List<IMonitorInfo> idList;

    public AddAckTask(List<IMonitorInfo> list) {
        this.idList = list;
    }

    @Override // com.taobao.tao.messagekit.base.monitor.monitorthread.tasks.MonitorTask
    public void execute() {
        List<IMonitorInfo> list = this.idList;
        if (list == null || list.size() <= 0) {
            return;
        }
        getDao(this.idList.get(0).sysCode()).add(this.idList);
    }

    @Override // com.taobao.tao.messagekit.base.monitor.monitorthread.tasks.MonitorTask
    public int type() {
        return 5;
    }
}
