package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z7 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ zzq d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ g8 f;

    public z7(g8 g8Var, AtomicReference atomicReference, String str, String str2, zzq zzqVar, boolean z) {
        this.f = g8Var;
        this.a = atomicReference;
        this.b = str;
        this.c = str2;
        this.d = zzqVar;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.a) {
            try {
                try {
                    g8 g8Var = this.f;
                    zzej zzejVar = g8Var.d;
                    if (zzejVar == null) {
                        p3 p3Var = g8Var.a.i;
                        x4.k(p3Var);
                        p3Var.f.d("(legacy) Failed to get user properties; not connected to service", null, this.b, this.c);
                        this.a.set(Collections.EMPTY_LIST);
                        this.a.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        this.a.set(zzejVar.zzh(this.b, this.c, this.e, this.d));
                    } else {
                        this.a.set(zzejVar.zzi(null, this.b, this.c, this.e));
                    }
                    this.f.r();
                    atomicReference = this.a;
                    atomicReference.notify();
                } catch (RemoteException e) {
                    p3 p3Var2 = this.f.a.i;
                    x4.k(p3Var2);
                    p3Var2.f.d("(legacy) Failed to get user properties; remote exception", null, this.b, e);
                    this.a.set(Collections.EMPTY_LIST);
                    atomicReference = this.a;
                }
            } catch (Throwable th) {
                this.a.notify();
                throw th;
            }
        }
    }
}
