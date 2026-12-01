package com.aliexpress.module.navigation.ahe;

import android.app.Application;
import android.content.ComponentCallbacks;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacks f32996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32997c;

    public /* synthetic */ d(ComponentCallbacks componentCallbacks, Object obj, int i12) {
        this.f32995a = i12;
        this.f32996b = componentCallbacks;
        this.f32997c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f32995a) {
            case 0:
                ANCTeslaFragment.H2((ANCTeslaFragment) this.f32996b, (lt.c) this.f32997c);
                break;
            default:
                t90.l.a((Application) this.f32996b, (String) this.f32997c);
                break;
        }
    }
}
