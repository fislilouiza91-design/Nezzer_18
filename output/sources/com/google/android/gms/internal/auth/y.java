package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f43755a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(null);
        this.f43755a = zVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z12) {
        z zVar = this.f43755a;
        synchronized (zVar.f43762d) {
            zVar.f43763e = null;
            q0.f43696h.incrementAndGet();
        }
        synchronized (zVar) {
            try {
                Iterator it = zVar.f43764f.iterator();
                while (it.hasNext()) {
                    ((a0) it.next()).zza();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
