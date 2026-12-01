package com.google.android.gms.internal.maps;

import android.graphics.Bitmap;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface zze extends IInterface {
    IObjectWrapper zza(float f12) throws RemoteException;

    IObjectWrapper zza(int i12) throws RemoteException;

    IObjectWrapper zza(Bitmap bitmap) throws RemoteException;

    IObjectWrapper zza(String str) throws RemoteException;

    IObjectWrapper zzb(String str) throws RemoteException;

    IObjectWrapper zzc(String str) throws RemoteException;

    IObjectWrapper zzi() throws RemoteException;
}
