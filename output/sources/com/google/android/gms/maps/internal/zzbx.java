package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.maps.zza;
import pi1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzbx extends zza implements IUiSettingsDelegate {
    public zzbx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isCompassEnabled() throws RemoteException {
        Parcel parcelZza = zza(10, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isIndoorLevelPickerEnabled() throws RemoteException {
        Parcel parcelZza = zza(17, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isMapToolbarEnabled() throws RemoteException {
        Parcel parcelZza = zza(19, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isMyLocationButtonEnabled() throws RemoteException {
        Parcel parcelZza = zza(11, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isRotateGesturesEnabled() throws RemoteException {
        Parcel parcelZza = zza(15, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isScrollGesturesEnabled() throws RemoteException {
        Parcel parcelZza = zza(12, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isScrollGesturesEnabledDuringRotateOrZoom() throws RemoteException {
        Parcel parcelZza = zza(21, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isTiltGesturesEnabled() throws RemoteException {
        Parcel parcelZza = zza(14, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isZoomControlsEnabled() throws RemoteException {
        Parcel parcelZza = zza(9, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isZoomGesturesEnabled() throws RemoteException {
        Parcel parcelZza = zza(13, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setAllGesturesEnabled(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(8, parcelZza);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setCompassEnabled(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(2, parcelZza);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setIndoorLevelPickerEnabled(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(16, parcelZza);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setMapToolbarEnabled(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(18, parcelZza);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setMyLocationButtonEnabled(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(3, parcelZza);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setRotateGesturesEnabled(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(7, parcelZza);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setScrollGesturesEnabled(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(4, parcelZza);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setScrollGesturesEnabledDuringRotateOrZoom(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(20, parcelZza);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setTiltGesturesEnabled(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(6, parcelZza);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setZoomControlsEnabled(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(1, parcelZza);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setZoomGesturesEnabled(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(5, parcelZza);
    }
}
