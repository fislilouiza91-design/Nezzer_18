package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    @GuardedBy("MapsInitializer.class")
    public static boolean a = false;

    public static synchronized void a(Context context) {
        com.google.android.gms.common.internal.g.j(context, "Context is null");
        if (a) {
            return;
        }
        try {
            com.google.android.gms.maps.internal.zze zzeVarA = si1.b.a(context);
            try {
                ICameraUpdateFactoryDelegate iCameraUpdateFactoryDelegateZze = zzeVarA.zze();
                com.google.android.gms.common.internal.g.i(iCameraUpdateFactoryDelegateZze);
                a.a = iCameraUpdateFactoryDelegateZze;
                BitmapDescriptorFactory.zza(zzeVarA.zzf());
                a = true;
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        } catch (GooglePlayServicesNotAvailableException unused) {
        }
    }
}
