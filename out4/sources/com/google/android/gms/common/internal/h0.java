package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@VisibleForTesting
public final class h0 implements ServiceConnection {
    public final int a;
    public final /* synthetic */ b b;

    public h0(b bVar, int i) {
        this.b = bVar;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        b bVar = this.b;
        if (iBinder == null) {
            b.y(bVar);
            return;
        }
        synchronized (bVar.h) {
            try {
                b bVar2 = this.b;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                bVar2.i = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGmsServiceBroker)) ? new zzad(iBinder) : (IGmsServiceBroker) iInterfaceQueryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        b bVar3 = this.b;
        int i = this.a;
        bVar3.getClass();
        j0 j0Var = new j0(bVar3, 0);
        f0 f0Var = bVar3.f;
        f0Var.sendMessage(f0Var.obtainMessage(7, i, -1, j0Var));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        b bVar;
        synchronized (this.b.h) {
            bVar = this.b;
            bVar.i = null;
        }
        int i = this.a;
        f0 f0Var = bVar.f;
        f0Var.sendMessage(f0Var.obtainMessage(6, i, 1));
    }
}
