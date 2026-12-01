package com.taobao.android.tcrash;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface UncaughtCrashManager {
    void addAnrUncaughtListener(AnrUncaughtListener anrUncaughtListener);

    void addJvmUncaughtCrashListener(JvmUncaughtCrashListener jvmUncaughtCrashListener);

    void addOnFileCreatedListener(UncaughtCrashType uncaughtCrashType, OnFileCreatedListener onFileCreatedListener);

    UncaughtCrashHeader getUncaughtCrashHeader();

    UncaughtCrashHeader getUncaughtCrashHeaderByType(UncaughtCrashType uncaughtCrashType);

    void removeAnrUncaughtListener(AnrUncaughtListener anrUncaughtListener);

    void removeJvmUncaughtCrashListener(JvmUncaughtCrashListener jvmUncaughtCrashListener);
}
