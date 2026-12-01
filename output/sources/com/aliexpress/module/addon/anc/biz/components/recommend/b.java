package com.aliexpress.module.addon.anc.biz.components.recommend;

import com.aliexpress.module.launcher.biz.task.InitTechReach;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28067a;

    public /* synthetic */ b(int i12) {
        this.f28067a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28067a) {
            case 0:
                ANCRecommendListPage.b();
                break;
            case 1:
                InitTechReach.m111onExcute$lambda0();
                break;
            default:
                pp.e.b();
                break;
        }
    }
}
