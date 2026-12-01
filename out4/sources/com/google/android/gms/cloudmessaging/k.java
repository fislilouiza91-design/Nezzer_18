package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.g3;
import com.google.android.gms.measurement.internal.x4;
import com.google.android.gms.measurement.internal.z6;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k(m mVar, IBinder iBinder) {
        this.b = mVar;
        this.c = iBinder;
    }

    private final void a() {
        m mVar = (m) this.b;
        IBinder iBinder = (IBinder) this.c;
        synchronized (mVar) {
            if (iBinder == null) {
                mVar.a(0, "Null service connection");
                return;
            }
            try {
                mVar.c = new n(iBinder);
                mVar.a = 2;
                mVar.f.b.execute(new i(mVar, 0));
            } catch (RemoteException e) {
                mVar.a(0, e.getMessage());
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                synchronized (((AtomicReference) this.b)) {
                    try {
                        try {
                            AtomicReference atomicReference = (AtomicReference) this.b;
                            x4 x4Var = ((z6) this.c).a;
                            atomicReference.set(Double.valueOf(x4Var.g.i(x4Var.o().k(), g3.P)));
                            ((AtomicReference) this.b).notify();
                        } catch (Throwable th) {
                            ((AtomicReference) this.b).notify();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }

    public k(z6 z6Var, AtomicReference atomicReference) {
        this.c = z6Var;
        this.b = atomicReference;
    }
}
