package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.aliexpress.android.moduleaisku.ui.t;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import pi1.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class zzv extends zza implements zzt {
    public zzv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final float getAlpha() throws RemoteException {
        Parcel parcelZza = zza(26, zza());
        float f12 = parcelZza.readFloat();
        parcelZza.recycle();
        return f12;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final String getId() throws RemoteException {
        Parcel parcelZza = zza(2, zza());
        String string = parcelZza.readString();
        parcelZza.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final LatLng getPosition() throws RemoteException {
        Parcel parcelZza = zza(4, zza());
        LatLng latLng = (LatLng) a.a(parcelZza, LatLng.CREATOR);
        parcelZza.recycle();
        return latLng;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final float getRotation() throws RemoteException {
        Parcel parcelZza = zza(23, zza());
        float f12 = parcelZza.readFloat();
        parcelZza.recycle();
        return f12;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final String getSnippet() throws RemoteException {
        Parcel parcelZza = zza(8, zza());
        String string = parcelZza.readString();
        parcelZza.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final String getTitle() throws RemoteException {
        Parcel parcelZza = zza(6, zza());
        String string = parcelZza.readString();
        parcelZza.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final float getZIndex() throws RemoteException {
        Parcel parcelZza = zza(28, zza());
        float f12 = parcelZza.readFloat();
        parcelZza.recycle();
        return f12;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void hideInfoWindow() throws RemoteException {
        zzb(12, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final boolean isDraggable() throws RemoteException {
        Parcel parcelZza = zza(10, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final boolean isFlat() throws RemoteException {
        Parcel parcelZza = zza(21, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final boolean isInfoWindowShown() throws RemoteException {
        Parcel parcelZza = zza(13, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final boolean isVisible() throws RemoteException {
        Parcel parcelZza = zza(15, zza());
        boolean zD = a.d(parcelZza);
        parcelZza.recycle();
        return zD;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void remove() throws RemoteException {
        zzb(1, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setAlpha(float f12) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f12);
        zzb(25, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setAnchor(float f12, float f13) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f12);
        parcelZza.writeFloat(f13);
        zzb(19, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setDraggable(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setFlat(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(20, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setInfoWindowAnchor(float f12, float f13) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f12);
        parcelZza.writeFloat(f13);
        zzb(24, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setPosition(LatLng latLng) throws RemoteException {
        Parcel parcelZza = zza();
        a.c(parcelZza, latLng);
        zzb(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setRotation(float f12) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f12);
        zzb(22, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setSnippet(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzb(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setTitle(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzb(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setVisible(boolean z12) throws RemoteException {
        Parcel parcelZza = zza();
        ClassLoader classLoader = a.f65769a;
        parcelZza.writeInt(z12 ? 1 : 0);
        zzb(14, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setZIndex(float f12) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeFloat(f12);
        zzb(27, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void showInfoWindow() throws RemoteException {
        zzb(11, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void zze(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        a.b(parcelZza, iObjectWrapper);
        zzb(29, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void zzg(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        a.b(parcelZza, iObjectWrapper);
        zzb(18, parcelZza);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final boolean zzj(zzt zztVar) throws RemoteException {
        Parcel parcelZza = zza();
        a.b(parcelZza, zztVar);
        Parcel parcelZza2 = zza(16, parcelZza);
        boolean zD = a.d(parcelZza2);
        parcelZza2.recycle();
        return zD;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final IObjectWrapper zzk() throws RemoteException {
        return t.a(zza(30, zza()));
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final int zzj() throws RemoteException {
        Parcel parcelZza = zza(17, zza());
        int i12 = parcelZza.readInt();
        parcelZza.recycle();
        return i12;
    }
}
