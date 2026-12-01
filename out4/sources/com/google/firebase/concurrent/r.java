package com.google.firebase.concurrent;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class r implements wk1.a {
    @Override // wk1.a
    public final Object get() {
        com.google.firebase.components.l<ScheduledExecutorService> lVar = ExecutorsRegistrar.a;
        return Executors.newSingleThreadScheduledExecutor(new b("Firebase Scheduler", 0, null));
    }
}
