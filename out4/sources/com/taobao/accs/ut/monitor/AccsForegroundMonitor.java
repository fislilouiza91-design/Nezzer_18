package com.taobao.accs.ut.monitor;

import anet.channel.statist.Measure;
import anet.channel.statist.Monitor;
import com.taobao.accs.utl.BaseMonitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Monitor(module = "accs", monitorPoint = "foreground")
public class AccsForegroundMonitor extends BaseMonitor {

    @Measure
    public long aliveTime;

    @Measure
    public long onlineTime;
}
