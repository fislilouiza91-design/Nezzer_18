package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IGmsCallbacks extends IInterface {
    void onPostInitComplete(int i12, @NonNull IBinder iBinder, @NonNull Bundle bundle) throws RemoteException;

    void zzb(int i12, @NonNull Bundle bundle) throws RemoteException;

    void zzc(int i12, IBinder iBinder, zzk zzkVar) throws RemoteException;
}
