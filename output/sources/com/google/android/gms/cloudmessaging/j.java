package com.google.android.gms.cloudmessaging;

import com.ali.alihadeviceevaluator.network.RemoteDeviceManager;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f43183b;

    public /* synthetic */ j(Object obj, int i12) {
        this.f43182a = i12;
        this.f43183b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f43182a) {
            case 0:
                m mVar = (m) this.f43183b;
                synchronized (mVar) {
                    if (mVar.f43190a == 1) {
                        mVar.a(1, "Timed out while binding");
                    }
                    break;
                }
                return;
            default:
                g7.b bVar = (g7.b) this.f43183b;
                if (g7.b.c() || bVar.f53530c) {
                    return;
                }
                new RemoteDeviceManager(bVar).fetchData(bVar.b());
                bVar.f53530c = true;
                return;
        }
    }
}
