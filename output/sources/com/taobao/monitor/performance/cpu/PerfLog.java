package com.taobao.monitor.performance.cpu;

import com.taobao.monitor.storage.ProcedureStorage;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PerfLog {
    public static void log(String str, String str2) {
        try {
            TLog.loge(ProcedureStorage.DEFAULT_SAVE_DIR, str, str2);
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
