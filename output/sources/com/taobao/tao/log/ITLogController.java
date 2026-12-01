package com.taobao.tao.log;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ITLogController {
    boolean checkLogLength(String str);

    String compress(String str);

    void destroyLog(boolean z12);

    byte[] ecrypted(byte[] bArr);

    byte[] ecrypted(byte[] bArr, int i12, int i13);

    LogLevel getLogLevel(String str);

    boolean isFilter(LogLevel logLevel, String str);

    boolean isOpenLog();

    void openLog(boolean z12);

    void setEndTime(long j12);

    void setLogLevel(String str);

    void setModuleFilter(Map<String, LogLevel> map);
}
