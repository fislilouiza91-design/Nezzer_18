package com.taobao.accs.ut.monitor;

import anet.channel.statist.Dimension;
import anet.channel.statist.Monitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.BaseMonitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Monitor(module = "accs", monitorPoint = "manufacturer")
public class ManuMonitor extends BaseMonitor {
    private static final String TAG = "ManuMonitor";

    @Dimension
    public boolean abort;

    @Dimension
    public boolean result;

    @Dimension
    public String sdk;

    @Dimension
    public boolean isTokenEmpty = true;

    @Dimension
    public boolean isDeviceSupport = true;

    public ManuMonitor() {
    }

    @Override // com.taobao.accs.utl.BaseMonitor, anet.channel.statist.StatObject
    public boolean beforeCommit() {
        ALog.e(TAG, "manufacturer_monitor", "sdk", this.sdk, "isTokenEmpty", Boolean.valueOf(this.isTokenEmpty), "abort", Boolean.valueOf(this.abort), "result", Boolean.valueOf(this.result));
        return super.beforeCommit();
    }

    public ManuMonitor(String str, boolean z12) {
        this.sdk = str;
        this.abort = z12;
    }
}
