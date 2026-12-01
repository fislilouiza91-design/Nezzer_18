package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class y extends ContentObserver {
    public final /* synthetic */ z a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(z zVar) {
        super(null);
        this.a = zVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        z zVar = this.a;
        synchronized (zVar.d) {
            zVar.e = null;
            q0.h.incrementAndGet();
        }
        synchronized (zVar) {
            try {
                Iterator it = zVar.f.iterator();
                while (it.hasNext()) {
                    ((a0) it.next()).zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
