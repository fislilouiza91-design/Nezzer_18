package com.aliexpress.module.launcher.biz.task;

import com.aliexpress.component.monitor.business.AEPageProcessExtension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32186a;

    public /* synthetic */ q(int i12) {
        this.f32186a = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32186a) {
            case 0:
                InitSky.m107initFirebase$lambda1();
                break;
            case 1:
                AEPageProcessExtension.a();
                break;
            default:
                pp.d.c();
                break;
        }
    }
}
