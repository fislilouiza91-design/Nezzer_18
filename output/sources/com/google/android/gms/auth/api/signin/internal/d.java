package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d extends k2.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Semaphore f43141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Set f43142m;

    public d(Context context, Set set) {
        super(context);
        this.f43141l = new Semaphore(0);
        this.f43142m = set;
    }

    @Override // k2.c
    public final void g() {
        this.f43141l.drainPermits();
        e();
    }

    @Override // k2.a
    public final Object k() {
        Iterator it = this.f43142m.iterator();
        if (it.hasNext()) {
            ((com.google.android.gms.common.api.e) it.next()).getClass();
            throw new UnsupportedOperationException();
        }
        try {
            this.f43141l.tryAcquire(0, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return null;
        }
    }
}
