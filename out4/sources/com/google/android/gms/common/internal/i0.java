package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i0 extends b0 {

    @Nullable
    public final IBinder g;
    public final /* synthetic */ b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    public i0(b bVar, @Nullable int i, @Nullable IBinder iBinder, Bundle bundle) {
        super(bVar, i, bundle);
        this.h = bVar;
        this.g = iBinder;
    }

    @Override // com.google.android.gms.common.internal.b0
    public final void d(ConnectionResult connectionResult) {
        b.InterfaceC0025b interfaceC0025b = this.h.p;
        if (interfaceC0025b != null) {
            interfaceC0025b.onConnectionFailed(connectionResult);
        }
        connectionResult.getErrorCode();
        System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.internal.b0
    public final boolean e() {
        IInterface iInterfaceN;
        IBinder iBinder = this.g;
        try {
            g.i(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            b bVar = this.h;
            if (!bVar.t().equals(interfaceDescriptor) || (iInterfaceN = bVar.n(iBinder)) == null) {
                return false;
            }
            if (!b.z(bVar, 2, 4, iInterfaceN) && !b.z(bVar, 3, 4, iInterfaceN)) {
                return false;
            }
            bVar.t = null;
            b.a aVar = bVar.o;
            if (aVar == null) {
                return true;
            }
            aVar.onConnected();
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }
}
