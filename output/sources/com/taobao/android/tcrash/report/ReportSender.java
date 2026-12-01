package com.taobao.android.tcrash.report;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface ReportSender {

    public interface Lifecycle {
        void afterSend(TCrashReport tCrashReport, boolean z12);

        void beforeSend(TCrashReport tCrashReport);
    }

    void addLifecycle(Lifecycle lifecycle);

    void removeLifecycle(Lifecycle lifecycle);

    void sendReport(TCrashReport tCrashReport);
}
