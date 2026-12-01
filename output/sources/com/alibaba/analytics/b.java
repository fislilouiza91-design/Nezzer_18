package com.alibaba.analytics;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f10994a;

    public b(Map map) {
        this.f10994a = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AnalyticsMgr.f10959b.updateSessionProperties(this.f10994a);
        } catch (Throwable unused) {
        }
    }
}
