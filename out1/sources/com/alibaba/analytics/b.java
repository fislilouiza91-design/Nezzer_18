package com.alibaba.analytics;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f8887a;

    public b(Map map) {
        this.f8887a = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f8852b.updateSessionProperties(this.f8887a);
        } catch (Throwable unused) {
        }
    }
}
