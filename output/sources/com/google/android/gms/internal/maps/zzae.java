package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import pi1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzae extends zza implements zzac {
    public zzae(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ITileOverlayDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void clearTileCache() throws RemoteException {
        zzb(2, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final boolean getFadeIn() throws RemoteException {
        Parcel parcelZza = zza(11, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final String getId() throws RemoteException {
        Parcel parcelZza = zza(3, zza());
        String string = parcelZza.readString();
        parcelZza.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final float getTransparency() throws RemoteException {
        Parcel parcelZza = zza(13, zza());
        float f12 = parcelZza.readFloat();
        parcelZza.recycle();
        return f12;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final float getZIndex() throws RemoteException {
        Parcel parcelZza = zza(5, zza());
        float f12 = parcelZza.readFloat();
        parcelZza.recycle();
        return f12;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final boolean isVisible() throws RemoteException {
        Parcel parcelZza = zza(7, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void remove() throws RemoteException {
        zzb(1, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void setFadeIn(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(10, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void setTransparency(float f12) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f12);
        zzb(12, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void setVisible(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(6, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void setZIndex(float f12) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f12);
        zzb(4, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final boolean zza(zzac zzacVar) throws RemoteException {
        Parcel parcelZza = zza();
        a.b(parcelZza, zzacVar);
        Parcel parcelZza2 = zza(8, parcelZza);
        boolean zD = a.d(parcelZza2);
        parcelZza2.recycle();
        return zD;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final int zzj() throws RemoteException {
        Parcel parcelZza = zza(9, zza());
        int i12 = parcelZza.readInt();
        parcelZza.recycle();
        return i12;
    }
}
