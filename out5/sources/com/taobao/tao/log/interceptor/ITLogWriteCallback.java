package com.taobao.tao.log.interceptor;

import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ITLogWriteCallback {
    void onLogWrite(long j, long j2, long j3, LogLevel logLevel, LogCategory logCategory, String str, String str2, String str3);
}
