package com.twitter.sdk.android.core;

import android.app.Application;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final /* synthetic */ class m implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Application application;
        n nVar = n.h;
        nVar.a.b();
        nVar.b.b();
        nVar.a();
        ts1.f<p> fVar = nVar.c;
        i.a();
        ts1.b bVar = i.g.d;
        fVar.getClass();
        ts1.e eVar = new ts1.e(fVar);
        ts1.b.a aVar = bVar.a;
        if (aVar == null || (application = aVar.b) == null) {
            return;
        }
        ts1.a aVar2 = new ts1.a(eVar);
        application.registerActivityLifecycleCallbacks(aVar2);
        aVar.a.add(aVar2);
    }
}
