package com.alibaba.analytics;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class l implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        ph.e.j("AnalyticsMgr", "call Remote init start...");
        try {
            AnalyticsMgr.f10959b.initUT();
        } catch (Throwable th2) {
            ph.e.i("AnalyticsMgr", "initut error", th2);
            AnalyticsMgr.e();
            try {
                AnalyticsMgr.f10959b.initUT();
            } catch (Throwable th3) {
                ph.e.i("AnalyticsMgr", "initut error", th3);
            }
        }
        try {
            fh.a.a().f52808h = true;
        } catch (Exception unused) {
        }
        ph.e.j("AnalyticsMgr", "call Remote init end");
    }
}
