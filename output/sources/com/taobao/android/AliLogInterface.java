package com.taobao.android;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface AliLogInterface {
    String getLogLevel();

    String getLogLevel(String str);

    boolean isValid();

    void logd(String str, String str2);

    void logd(String str, String... strArr);

    void loge(String str, String str2);

    void loge(String str, String str2, Throwable th2);

    void loge(String str, String... strArr);

    void logi(String str, String str2);

    void logi(String str, String... strArr);

    void logv(String str, String str2);

    void logv(String str, String... strArr);

    void logw(String str, String str2);

    void logw(String str, String str2, Throwable th2);

    void logw(String str, String... strArr);

    void traceLog(String str, String str2);
}
