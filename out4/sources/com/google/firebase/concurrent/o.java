package com.google.firebase.concurrent;

import android.os.Build;
import android.os.StrictMode;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class o implements wk1.a {
    @Override // wk1.a
    public final Object get() {
        com.google.firebase.components.l<ScheduledExecutorService> lVar = ExecutorsRegistrar.a;
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            builderDetectNetwork.detectResourceMismatches();
            if (i >= 26) {
                builderDetectNetwork.detectUnbufferedIo();
            }
        }
        return new k(Executors.newFixedThreadPool(4, new b("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), ExecutorsRegistrar.d.get());
    }
}
