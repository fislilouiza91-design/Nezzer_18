package com.taobao.tao.log.monitor;

import com.taobao.analysis.v3.Constants;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultTLogMonitorImpl implements TLogMonitor {
    private static final String TAG = "TLOG_MONITOR";

    private String buildInfo(String str, String str2, String str3) {
        return str + Constants.Symbol.COLON + str2 + Constants.Symbol.COLON + str3;
    }

    @Override // com.taobao.tao.log.monitor.TLogMonitor
    public void stageError(String str, String str2, String str3) {
        TLog.loge(TAG, str, buildInfo(str, str2, str3));
    }

    @Override // com.taobao.tao.log.monitor.TLogMonitor
    public void stageInfo(String str, String str2, String str3) {
        TLog.loge(TAG, str, buildInfo(str, str2, str3));
    }

    @Override // com.taobao.tao.log.monitor.TLogMonitor
    public void stageError(String str, String str2, Throwable th2) {
        TLog.loge(TAG, "", buildInfo(str, str2, ""), th2);
    }
}
