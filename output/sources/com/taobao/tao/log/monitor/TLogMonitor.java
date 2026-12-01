package com.taobao.tao.log.monitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface TLogMonitor {
    void stageError(String str, String str2, String str3);

    void stageError(String str, String str2, Throwable th2);

    void stageInfo(String str, String str2, String str3);
}
