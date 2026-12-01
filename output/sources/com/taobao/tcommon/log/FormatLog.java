package com.taobao.tcommon.log;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface FormatLog {
    void d(String str, String str2, Object... objArr);

    void e(String str, String str2, Object... objArr);

    void i(String str, String str2, Object... objArr);

    boolean isLoggable(int i12);

    void setMinLevel(int i12);

    void v(String str, String str2, Object... objArr);

    void w(String str, String str2, Object... objArr);
}
