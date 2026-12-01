package com.taobao.tao.log.interceptor;

import com.taobao.tao.log.LogCategory;
import com.taobao.tao.log.LogLevel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ITLogWriteCallback {
    void onLogWrite(long j12, long j13, long j14, LogLevel logLevel, LogCategory logCategory, String str, String str2, String str3);
}
