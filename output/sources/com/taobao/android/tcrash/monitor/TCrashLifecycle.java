package com.taobao.android.tcrash.monitor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface TCrashLifecycle {
    void onAppDeleted(String str, String str2);

    void onAppExit(String str, String str2);

    void onAppSend(String str, String str2);

    void onAppStarted();
}
